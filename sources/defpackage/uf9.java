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
public final class uf9 extends j07 implements ServiceConnection {
    public static final int H = 0;
    public of9 E;
    public boolean F;
    public r58 G;
    public final ComponentName r;
    public final qf9 s;
    public final ArrayList w;
    public boolean x;
    public boolean y;

    static {
        Log.isLoggable("MediaRouteProviderProxy", 3);
    }

    public uf9(Context context, ComponentName componentName) {
        super(context, new qj4(componentName, (byte) 17));
        this.w = new ArrayList();
        this.r = componentName;
        this.s = new Handler();
    }

    @Override
    public final h07 c(String str) {
        if (str != null) {
            hr4 hr4Var = (hr4) this.n;
            if (hr4Var != null) {
                List list = hr4Var.b;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    if (((mz6) list.get(i)).d().equals(str)) {
                        sf9 sf9Var = new sf9(this, str);
                        this.w.add(sf9Var);
                        if (this.F) {
                            sf9Var.b(this.E);
                        }
                        r();
                        return sf9Var;
                    }
                }
            }
            return null;
        }
        zf6.i("initialMemberRouteId cannot be null.");
        return null;
    }

    @Override
    public final i07 d(String str) {
        if (str != null) {
            return o(str, null);
        }
        zf6.i("routeId cannot be null");
        return null;
    }

    @Override
    public final i07 e(String str, String str2) {
        if (str != null) {
            if (str2 != null) {
                return o(str, str2);
            }
            zf6.i("routeGroupId cannot be null");
            return null;
        }
        zf6.i("routeId cannot be null");
        return null;
    }

    @Override
    public final void f(oz6 oz6Var) {
        Bundle bundle;
        if (this.F) {
            of9 of9Var = this.E;
            int i = of9Var.d;
            of9Var.d = i + 1;
            if (oz6Var != null) {
                bundle = oz6Var.a;
            } else {
                bundle = null;
            }
            of9Var.b(10, i, 0, bundle, null);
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

    public final tf9 o(String str, String str2) {
        hr4 hr4Var = (hr4) this.n;
        if (hr4Var != null) {
            List list = hr4Var.b;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (((mz6) list.get(i)).d().equals(str)) {
                    tf9 tf9Var = new tf9(this, str, str2);
                    this.w.add(tf9Var);
                    if (this.F) {
                        tf9Var.b(this.E);
                    }
                    r();
                    return tf9Var;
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
                        of9 of9Var = new of9(this, messenger);
                        int i = of9Var.d;
                        of9Var.d = i + 1;
                        of9Var.h = i;
                        if (of9Var.b(1, i, 4, null, null)) {
                            try {
                                of9Var.a.getBinder().linkToDeath(of9Var, 0);
                                this.E = of9Var;
                                return;
                            } catch (RemoteException unused) {
                                of9Var.binderDied();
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
                ((pf9) arrayList.get(i)).c();
            }
            of9 of9Var = this.E;
            of9Var.b(2, 0, 0, null, null);
            of9Var.b.b.clear();
            of9Var.a.getBinder().unlinkToDeath(of9Var, 0);
            of9Var.r.s.post(new nf9(of9Var, (byte) 0));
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
        if (this.x && (((oz6) this.h) != null || !this.w.isEmpty())) {
            n();
        } else {
            q();
        }
    }

    public final String toString() {
        return "Service connection " + this.r.flattenToShortString();
    }
}
