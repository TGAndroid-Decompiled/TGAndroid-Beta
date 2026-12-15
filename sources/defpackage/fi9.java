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
public final class fi9 extends g27 implements ServiceConnection {
    public static final int H = 0;
    public zh9 E;
    public boolean F;
    public y78 G;
    public final ComponentName r;
    public final bi9 s;
    public final ArrayList w;
    public boolean x;
    public boolean y;

    static {
        Log.isLoggable("MediaRouteProviderProxy", 3);
    }

    public fi9(Context context, ComponentName componentName) {
        super(context, new yl4(componentName, (byte) 18));
        this.w = new ArrayList();
        this.r = componentName;
        this.s = new Handler();
    }

    @Override
    public final e27 c(String str) {
        if (str != null) {
            ds4 ds4Var = (ds4) this.n;
            if (ds4Var != null) {
                List list = ds4Var.b;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    if (((j17) list.get(i)).d().equals(str)) {
                        di9 di9Var = new di9(this, str);
                        this.w.add(di9Var);
                        if (this.F) {
                            di9Var.b(this.E);
                        }
                        r();
                        return di9Var;
                    }
                }
            }
            return null;
        }
        hi6.j("initialMemberRouteId cannot be null.");
        return null;
    }

    @Override
    public final f27 d(String str) {
        if (str != null) {
            return o(str, null);
        }
        hi6.j("routeId cannot be null");
        return null;
    }

    @Override
    public final f27 e(String str, String str2) {
        if (str != null) {
            if (str2 != null) {
                return o(str, str2);
            }
            hi6.j("routeGroupId cannot be null");
            return null;
        }
        hi6.j("routeId cannot be null");
        return null;
    }

    @Override
    public final void f(l17 l17Var) {
        Bundle bundle;
        if (this.F) {
            zh9 zh9Var = this.E;
            int i = zh9Var.d;
            zh9Var.d = i + 1;
            if (l17Var != null) {
                bundle = l17Var.a;
            } else {
                bundle = null;
            }
            zh9Var.b(10, i, 0, bundle, null);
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

    public final ei9 o(String str, String str2) {
        ds4 ds4Var = (ds4) this.n;
        if (ds4Var != null) {
            List list = ds4Var.b;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (((j17) list.get(i)).d().equals(str)) {
                    ei9 ei9Var = new ei9(this, str, str2);
                    this.w.add(ei9Var);
                    if (this.F) {
                        ei9Var.b(this.E);
                    }
                    r();
                    return ei9Var;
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
                        zh9 zh9Var = new zh9(this, messenger);
                        int i = zh9Var.d;
                        zh9Var.d = i + 1;
                        zh9Var.h = i;
                        if (zh9Var.b(1, i, 4, null, null)) {
                            try {
                                zh9Var.a.getBinder().linkToDeath(zh9Var, 0);
                                this.E = zh9Var;
                                return;
                            } catch (RemoteException unused) {
                                zh9Var.binderDied();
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
        if (this.E != null) {
            g(null);
            this.F = false;
            ArrayList arrayList = this.w;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((ai9) arrayList.get(i)).c();
            }
            zh9 zh9Var = this.E;
            zh9Var.b(2, 0, 0, null, null);
            zh9Var.b.b.clear();
            zh9Var.a.getBinder().unlinkToDeath(zh9Var, 0);
            zh9Var.r.s.post(new yh9(zh9Var, (byte) 0));
            this.E = null;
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
        if (this.x && (((l17) this.h) != null || !this.w.isEmpty())) {
            n();
        } else {
            q();
        }
    }

    public final String toString() {
        return "Service connection " + this.r.flattenToShortString();
    }
}
