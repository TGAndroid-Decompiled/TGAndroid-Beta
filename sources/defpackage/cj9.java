package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
public final class cj9 extends n37 implements ServiceConnection {
    public static final int K = 0;
    public wi9 H;
    public boolean I;
    public o79 J;
    public final ComponentName r;
    public final yi9 s;
    public final ArrayList w;
    public boolean x;
    public boolean y;

    static {
        Log.isLoggable("MediaRouteProviderProxy", 3);
    }

    public cj9(Context context, ComponentName componentName) {
        super(context, new zd3(componentName, (byte) 29));
        this.w = new ArrayList();
        this.r = componentName;
        this.s = new Handler();
    }

    @Override
    public final l37 c(String str) {
        if (str != null) {
            zs4 zs4Var = (zs4) this.n;
            if (zs4Var != null) {
                List list = zs4Var.b;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    if (((q27) list.get(i)).d().equals(str)) {
                        aj9 aj9Var = new aj9(this, str);
                        this.w.add(aj9Var);
                        if (this.I) {
                            aj9Var.b(this.H);
                        }
                        r();
                        return aj9Var;
                    }
                }
            }
            return null;
        }
        ej6.j("initialMemberRouteId cannot be null.");
        return null;
    }

    @Override
    public final m37 d(String str) {
        if (str != null) {
            return o(str, null);
        }
        ej6.j("routeId cannot be null");
        return null;
    }

    @Override
    public final m37 e(String str, String str2) {
        if (str != null) {
            if (str2 != null) {
                return o(str, str2);
            }
            ej6.j("routeGroupId cannot be null");
            return null;
        }
        ej6.j("routeId cannot be null");
        return null;
    }

    @Override
    public final void f(s27 s27Var) {
        Bundle bundle;
        if (this.I) {
            wi9 wi9Var = this.H;
            int i = wi9Var.d;
            wi9Var.d = i + 1;
            if (s27Var != null) {
                bundle = s27Var.a;
            } else {
                bundle = null;
            }
            wi9Var.b(10, i, 0, bundle, null);
        }
        r();
    }

    public final void n() {
        int i;
        if (!this.y) {
            Intent intent = new Intent("android.media.MediaRouteProviderService");
            intent.setComponent(this.r);
            try {
                if (Build.VERSION.SDK_INT >= 29) {
                    i = 4097;
                } else {
                    i = 1;
                }
                this.y = this.a.bindService(intent, this, i);
            } catch (SecurityException unused) {
            }
        }
    }

    public final bj9 o(String str, String str2) {
        zs4 zs4Var = (zs4) this.n;
        if (zs4Var != null) {
            List list = zs4Var.b;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (((q27) list.get(i)).d().equals(str)) {
                    bj9 bj9Var = new bj9(this, str, str2);
                    this.w.add(bj9Var);
                    if (this.I) {
                        bj9Var.b(this.H);
                    }
                    r();
                    return bj9Var;
                }
            }
            return null;
        }
        return null;
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Messenger messenger;
        if (this.y) {
            p();
            if (iBinder != null) {
                messenger = new Messenger(iBinder);
            } else {
                messenger = null;
            }
            if (messenger != null) {
                try {
                    if (messenger.getBinder() != null) {
                        wi9 wi9Var = new wi9(this, messenger);
                        int i = wi9Var.d;
                        wi9Var.d = i + 1;
                        wi9Var.h = i;
                        if (wi9Var.b(1, i, 4, null, null)) {
                            try {
                                wi9Var.a.getBinder().linkToDeath(wi9Var, 0);
                                this.H = wi9Var;
                                return;
                            } catch (RemoteException unused) {
                                wi9Var.binderDied();
                                return;
                            }
                        }
                        return;
                    }
                } catch (NullPointerException unused2) {
                }
            }
            Log.e("MediaRouteProviderProxy", this + ": Service returned invalid messenger binder");
        }
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        p();
    }

    public final void p() {
        if (this.H != null) {
            g(null);
            this.I = false;
            ArrayList arrayList = this.w;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((xi9) arrayList.get(i)).c();
            }
            wi9 wi9Var = this.H;
            wi9Var.b(2, 0, 0, null, null);
            wi9Var.b.b.clear();
            wi9Var.a.getBinder().unlinkToDeath(wi9Var, 0);
            wi9Var.r.s.post(new vi9(wi9Var, (byte) 0));
            this.H = null;
        }
    }

    public final void q() {
        if (this.y) {
            this.y = false;
            p();
            try {
                this.a.unbindService(this);
            } catch (IllegalArgumentException e) {
                Log.e("MediaRouteProviderProxy", this + ": unbindService failed", e);
            }
        }
    }

    public final void r() {
        if (this.x && (((s27) this.h) != null || !this.w.isEmpty())) {
            n();
        } else {
            q();
        }
    }

    public final String toString() {
        return "Service connection " + this.r.flattenToShortString();
    }
}
