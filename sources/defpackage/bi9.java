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
public final class bi9 extends c27 implements ServiceConnection {
    public static final int H = 0;
    public vh9 E;
    public boolean F;
    public u78 G;
    public final ComponentName r;
    public final xh9 s;
    public final ArrayList w;
    public boolean x;
    public boolean y;

    static {
        Log.isLoggable("MediaRouteProviderProxy", 3);
    }

    public bi9(Context context, ComponentName componentName) {
        super(context, new vl4(componentName, (byte) 18));
        this.w = new ArrayList();
        this.r = componentName;
        this.s = new Handler();
    }

    @Override
    public final a27 c(String str) {
        if (str != null) {
            as4 as4Var = (as4) this.n;
            if (as4Var != null) {
                List list = as4Var.b;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    if (((f17) list.get(i)).d().equals(str)) {
                        zh9 zh9Var = new zh9(this, str);
                        this.w.add(zh9Var);
                        if (this.F) {
                            zh9Var.b(this.E);
                        }
                        r();
                        return zh9Var;
                    }
                }
            }
            return null;
        }
        ei6.j("initialMemberRouteId cannot be null.");
        return null;
    }

    @Override
    public final b27 d(String str) {
        if (str != null) {
            return o(str, null);
        }
        ei6.j("routeId cannot be null");
        return null;
    }

    @Override
    public final b27 e(String str, String str2) {
        if (str != null) {
            if (str2 != null) {
                return o(str, str2);
            }
            ei6.j("routeGroupId cannot be null");
            return null;
        }
        ei6.j("routeId cannot be null");
        return null;
    }

    @Override
    public final void f(h17 h17Var) {
        Bundle bundle;
        if (this.F) {
            vh9 vh9Var = this.E;
            int i = vh9Var.d;
            vh9Var.d = i + 1;
            if (h17Var != null) {
                bundle = h17Var.a;
            } else {
                bundle = null;
            }
            vh9Var.b(10, i, 0, bundle, null);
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

    public final ai9 o(String str, String str2) {
        as4 as4Var = (as4) this.n;
        if (as4Var != null) {
            List list = as4Var.b;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (((f17) list.get(i)).d().equals(str)) {
                    ai9 ai9Var = new ai9(this, str, str2);
                    this.w.add(ai9Var);
                    if (this.F) {
                        ai9Var.b(this.E);
                    }
                    r();
                    return ai9Var;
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
                        vh9 vh9Var = new vh9(this, messenger);
                        int i = vh9Var.d;
                        vh9Var.d = i + 1;
                        vh9Var.h = i;
                        if (vh9Var.b(1, i, 4, null, null)) {
                            try {
                                vh9Var.a.getBinder().linkToDeath(vh9Var, 0);
                                this.E = vh9Var;
                                return;
                            } catch (RemoteException unused) {
                                vh9Var.binderDied();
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
                ((wh9) arrayList.get(i)).c();
            }
            vh9 vh9Var = this.E;
            vh9Var.b(2, 0, 0, null, null);
            vh9Var.b.b.clear();
            vh9Var.a.getBinder().unlinkToDeath(vh9Var, 0);
            vh9Var.r.s.post(new uh9(vh9Var, (byte) 0));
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
        if (this.x && (((h17) this.h) != null || !this.w.isEmpty())) {
            n();
        } else {
            q();
        }
    }

    public final String toString() {
        return "Service connection " + this.r.flattenToShortString();
    }
}
