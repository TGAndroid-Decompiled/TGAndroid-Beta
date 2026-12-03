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
public final class oe9 extends xz6 implements ServiceConnection {
    public static final int H = 0;
    public ie9 E;
    public boolean F;
    public h48 G;
    public final ComponentName r;
    public final ke9 s;
    public final ArrayList w;
    public boolean x;
    public boolean y;

    static {
        Log.isLoggable("MediaRouteProviderProxy", 3);
    }

    public oe9(Context context, ComponentName componentName) {
        super(context, new fj4(componentName, (byte) 17));
        this.w = new ArrayList();
        this.r = componentName;
        this.s = new Handler();
    }

    @Override
    public final vz6 c(String str) {
        if (str != null) {
            xq4 xq4Var = (xq4) this.n;
            if (xq4Var != null) {
                List list = xq4Var.b;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    if (((az6) list.get(i)).d().equals(str)) {
                        me9 me9Var = new me9(this, str);
                        this.w.add(me9Var);
                        if (this.F) {
                            me9Var.b(this.E);
                        }
                        r();
                        return me9Var;
                    }
                }
            }
            return null;
        }
        nf6.i("initialMemberRouteId cannot be null.");
        return null;
    }

    @Override
    public final wz6 d(String str) {
        if (str != null) {
            return o(str, null);
        }
        nf6.i("routeId cannot be null");
        return null;
    }

    @Override
    public final wz6 e(String str, String str2) {
        if (str != null) {
            if (str2 != null) {
                return o(str, str2);
            }
            nf6.i("routeGroupId cannot be null");
            return null;
        }
        nf6.i("routeId cannot be null");
        return null;
    }

    @Override
    public final void f(cz6 cz6Var) {
        Bundle bundle;
        if (this.F) {
            ie9 ie9Var = this.E;
            int i = ie9Var.d;
            ie9Var.d = i + 1;
            if (cz6Var != null) {
                bundle = cz6Var.a;
            } else {
                bundle = null;
            }
            ie9Var.b(10, i, 0, bundle, null);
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

    public final ne9 o(String str, String str2) {
        xq4 xq4Var = (xq4) this.n;
        if (xq4Var != null) {
            List list = xq4Var.b;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (((az6) list.get(i)).d().equals(str)) {
                    ne9 ne9Var = new ne9(this, str, str2);
                    this.w.add(ne9Var);
                    if (this.F) {
                        ne9Var.b(this.E);
                    }
                    r();
                    return ne9Var;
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
                        ie9 ie9Var = new ie9(this, messenger);
                        int i = ie9Var.d;
                        ie9Var.d = i + 1;
                        ie9Var.h = i;
                        if (ie9Var.b(1, i, 4, null, null)) {
                            try {
                                ie9Var.a.getBinder().linkToDeath(ie9Var, 0);
                                this.E = ie9Var;
                                return;
                            } catch (RemoteException unused) {
                                ie9Var.binderDied();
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
                ((je9) arrayList.get(i)).c();
            }
            ie9 ie9Var = this.E;
            ie9Var.b(2, 0, 0, null, null);
            ie9Var.b.b.clear();
            ie9Var.a.getBinder().unlinkToDeath(ie9Var, 0);
            ie9Var.r.s.post(new he9(ie9Var, (byte) 0));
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
        if (this.x && (((cz6) this.h) != null || !this.w.isEmpty())) {
            n();
        } else {
            q();
        }
    }

    public final String toString() {
        return "Service connection " + this.r.flattenToShortString();
    }
}
