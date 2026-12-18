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
public final class cp9 extends a87 implements ServiceConnection {
    public static final int K = 0;
    public wo9 H;
    public boolean I;
    public dp9 J;
    public final ComponentName r;
    public final yo9 s;
    public final ArrayList w;
    public boolean x;
    public boolean y;

    static {
        Log.isLoggable("MediaRouteProviderProxy", 3);
    }

    public cp9(Context context, ComponentName componentName) {
        super(context, new hn4(componentName, (byte) 18));
        this.w = new ArrayList();
        this.r = componentName;
        this.s = new Handler();
    }

    @Override
    public final y77 c(String str) {
        if (str != null) {
            zv4 zv4Var = (zv4) this.n;
            if (zv4Var != null) {
                List list = zv4Var.b;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    if (((d77) list.get(i)).d().equals(str)) {
                        ap9 ap9Var = new ap9(this, str);
                        this.w.add(ap9Var);
                        if (this.I) {
                            ap9Var.b(this.H);
                        }
                        r();
                        return ap9Var;
                    }
                }
            }
            return null;
        }
        nn6.k("initialMemberRouteId cannot be null.");
        return null;
    }

    @Override
    public final z77 d(String str) {
        if (str != null) {
            return o(str, null);
        }
        nn6.k("routeId cannot be null");
        return null;
    }

    @Override
    public final z77 e(String str, String str2) {
        if (str != null) {
            if (str2 != null) {
                return o(str, str2);
            }
            nn6.k("routeGroupId cannot be null");
            return null;
        }
        nn6.k("routeId cannot be null");
        return null;
    }

    @Override
    public final void f(f77 f77Var) {
        Bundle bundle;
        if (this.I) {
            wo9 wo9Var = this.H;
            int i = wo9Var.d;
            wo9Var.d = i + 1;
            if (f77Var != null) {
                bundle = f77Var.a;
            } else {
                bundle = null;
            }
            wo9Var.b(10, i, 0, bundle, null);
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

    public final bp9 o(String str, String str2) {
        zv4 zv4Var = (zv4) this.n;
        if (zv4Var != null) {
            List list = zv4Var.b;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (((d77) list.get(i)).d().equals(str)) {
                    bp9 bp9Var = new bp9(this, str, str2);
                    this.w.add(bp9Var);
                    if (this.I) {
                        bp9Var.b(this.H);
                    }
                    r();
                    return bp9Var;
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
                        wo9 wo9Var = new wo9(this, messenger);
                        int i = wo9Var.d;
                        wo9Var.d = i + 1;
                        wo9Var.h = i;
                        if (wo9Var.b(1, i, 4, null, null)) {
                            try {
                                wo9Var.a.getBinder().linkToDeath(wo9Var, 0);
                                this.H = wo9Var;
                                return;
                            } catch (RemoteException unused) {
                                wo9Var.binderDied();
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
                ((xo9) arrayList.get(i)).c();
            }
            wo9 wo9Var = this.H;
            wo9Var.b(2, 0, 0, null, null);
            wo9Var.b.b.clear();
            wo9Var.a.getBinder().unlinkToDeath(wo9Var, 0);
            wo9Var.r.s.post(new vo9(wo9Var, (byte) 0));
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
        if (this.x && (((f77) this.h) != null || !this.w.isEmpty())) {
            n();
        } else {
            q();
        }
    }

    public final String toString() {
        return "Service connection " + this.r.flattenToShortString();
    }
}
