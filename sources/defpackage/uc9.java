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
public final class uc9 extends hy6 implements ServiceConnection {
    public static final int H = 0;
    public oc9 E;
    public boolean F;
    public o28 G;
    public final ComponentName r;
    public final qc9 s;
    public final ArrayList w;
    public boolean x;
    public boolean y;

    static {
        Log.isLoggable("MediaRouteProviderProxy", 3);
    }

    public uc9(Context context, ComponentName componentName) {
        super(context, new yj3(componentName, (byte) 20));
        this.w = new ArrayList();
        this.r = componentName;
        this.s = new Handler();
    }

    @Override
    public final fy6 c(String str) {
        if (str != null) {
            ip4 ip4Var = (ip4) this.n;
            if (ip4Var != null) {
                List list = ip4Var.b;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    if (((kx6) list.get(i)).d().equals(str)) {
                        sc9 sc9Var = new sc9(this, str);
                        this.w.add(sc9Var);
                        if (this.F) {
                            sc9Var.b(this.E);
                        }
                        r();
                        return sc9Var;
                    }
                }
            }
            return null;
        }
        wd6.i("initialMemberRouteId cannot be null.");
        return null;
    }

    @Override
    public final gy6 d(String str) {
        if (str != null) {
            return o(str, null);
        }
        wd6.i("routeId cannot be null");
        return null;
    }

    @Override
    public final gy6 e(String str, String str2) {
        if (str != null) {
            if (str2 != null) {
                return o(str, str2);
            }
            wd6.i("routeGroupId cannot be null");
            return null;
        }
        wd6.i("routeId cannot be null");
        return null;
    }

    @Override
    public final void f(mx6 mx6Var) {
        Bundle bundle;
        if (this.F) {
            oc9 oc9Var = this.E;
            int i = oc9Var.d;
            oc9Var.d = i + 1;
            if (mx6Var != null) {
                bundle = mx6Var.a;
            } else {
                bundle = null;
            }
            oc9Var.b(10, i, 0, bundle, null);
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

    public final tc9 o(String str, String str2) {
        ip4 ip4Var = (ip4) this.n;
        if (ip4Var != null) {
            List list = ip4Var.b;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (((kx6) list.get(i)).d().equals(str)) {
                    tc9 tc9Var = new tc9(this, str, str2);
                    this.w.add(tc9Var);
                    if (this.F) {
                        tc9Var.b(this.E);
                    }
                    r();
                    return tc9Var;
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
                        oc9 oc9Var = new oc9(this, messenger);
                        int i = oc9Var.d;
                        oc9Var.d = i + 1;
                        oc9Var.h = i;
                        if (oc9Var.b(1, i, 4, null, null)) {
                            try {
                                oc9Var.a.getBinder().linkToDeath(oc9Var, 0);
                                this.E = oc9Var;
                                return;
                            } catch (RemoteException unused) {
                                oc9Var.binderDied();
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
                ((pc9) arrayList.get(i)).c();
            }
            oc9 oc9Var = this.E;
            oc9Var.b(2, 0, 0, null, null);
            oc9Var.b.b.clear();
            oc9Var.a.getBinder().unlinkToDeath(oc9Var, 0);
            oc9Var.r.s.post(new nc9(oc9Var, (byte) 0));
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
        if (this.x && (((mx6) this.h) != null || !this.w.isEmpty())) {
            n();
        } else {
            q();
        }
    }

    public final String toString() {
        return "Service connection " + this.r.flattenToShortString();
    }
}
