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
public final class vd9 extends ez6 implements ServiceConnection {
    public static final int H = 0;
    public pd9 E;
    public boolean F;
    public a38 G;
    public final ComponentName r;
    public final rd9 s;
    public final ArrayList w;
    public boolean x;
    public boolean y;

    static {
        Log.isLoggable("MediaRouteProviderProxy", 3);
    }

    public vd9(Context context, ComponentName componentName) {
        super(context, new li4(componentName, (byte) 17));
        this.w = new ArrayList();
        this.r = componentName;
        this.s = new Handler();
    }

    @Override
    public final cz6 c(String str) {
        if (str != null) {
            eq4 eq4Var = (eq4) this.n;
            if (eq4Var != null) {
                List list = eq4Var.b;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    if (((hy6) list.get(i)).d().equals(str)) {
                        td9 td9Var = new td9(this, str);
                        this.w.add(td9Var);
                        if (this.F) {
                            td9Var.b(this.E);
                        }
                        r();
                        return td9Var;
                    }
                }
            }
            return null;
        }
        te6.j("initialMemberRouteId cannot be null.");
        return null;
    }

    @Override
    public final dz6 d(String str) {
        if (str != null) {
            return o(str, null);
        }
        te6.j("routeId cannot be null");
        return null;
    }

    @Override
    public final dz6 e(String str, String str2) {
        if (str != null) {
            if (str2 != null) {
                return o(str, str2);
            }
            te6.j("routeGroupId cannot be null");
            return null;
        }
        te6.j("routeId cannot be null");
        return null;
    }

    @Override
    public final void f(jy6 jy6Var) {
        Bundle bundle;
        if (this.F) {
            pd9 pd9Var = this.E;
            int i = pd9Var.d;
            pd9Var.d = i + 1;
            if (jy6Var != null) {
                bundle = jy6Var.a;
            } else {
                bundle = null;
            }
            pd9Var.b(10, i, 0, bundle, null);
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

    public final ud9 o(String str, String str2) {
        eq4 eq4Var = (eq4) this.n;
        if (eq4Var != null) {
            List list = eq4Var.b;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (((hy6) list.get(i)).d().equals(str)) {
                    ud9 ud9Var = new ud9(this, str, str2);
                    this.w.add(ud9Var);
                    if (this.F) {
                        ud9Var.b(this.E);
                    }
                    r();
                    return ud9Var;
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
                        pd9 pd9Var = new pd9(this, messenger);
                        int i = pd9Var.d;
                        pd9Var.d = i + 1;
                        pd9Var.h = i;
                        if (pd9Var.b(1, i, 4, null, null)) {
                            try {
                                pd9Var.a.getBinder().linkToDeath(pd9Var, 0);
                                this.E = pd9Var;
                                return;
                            } catch (RemoteException unused) {
                                pd9Var.binderDied();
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
                ((qd9) arrayList.get(i)).c();
            }
            pd9 pd9Var = this.E;
            pd9Var.b(2, 0, 0, null, null);
            pd9Var.b.b.clear();
            pd9Var.a.getBinder().unlinkToDeath(pd9Var, 0);
            pd9Var.r.s.post(new od9(pd9Var, (byte) 0));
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
        if (this.x && (((jy6) this.h) != null || !this.w.isEmpty())) {
            n();
        } else {
            q();
        }
    }

    public final String toString() {
        return "Service connection " + this.r.flattenToShortString();
    }
}
