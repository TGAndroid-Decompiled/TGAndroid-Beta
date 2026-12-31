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
public final class sd9 extends qz6 implements ServiceConnection {
    public static final int K = 0;
    public md9 H;
    public boolean I;
    public s09 J;
    public final ComponentName r;
    public final od9 s;
    public final ArrayList w;
    public boolean x;
    public boolean y;

    static {
        Log.isLoggable("MediaRouteProviderProxy", 3);
    }

    public sd9(Context context, ComponentName componentName) {
        super(context, new lh3(componentName, (byte) 24));
        this.w = new ArrayList();
        this.r = componentName;
        this.s = new Handler();
    }

    @Override
    public final oz6 c(String str) {
        if (str != null) {
            lq4 lq4Var = (lq4) this.n;
            if (lq4Var != null) {
                List list = lq4Var.b;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    if (((ty6) list.get(i)).d().equals(str)) {
                        qd9 qd9Var = new qd9(this, str);
                        this.w.add(qd9Var);
                        if (this.I) {
                            qd9Var.b(this.H);
                        }
                        r();
                        return qd9Var;
                    }
                }
            }
            return null;
        }
        qf6.j("initialMemberRouteId cannot be null.");
        return null;
    }

    @Override
    public final pz6 d(String str) {
        if (str != null) {
            return o(str, null);
        }
        qf6.j("routeId cannot be null");
        return null;
    }

    @Override
    public final pz6 e(String str, String str2) {
        if (str != null) {
            if (str2 != null) {
                return o(str, str2);
            }
            qf6.j("routeGroupId cannot be null");
            return null;
        }
        qf6.j("routeId cannot be null");
        return null;
    }

    @Override
    public final void f(vy6 vy6Var) {
        Bundle bundle;
        if (this.I) {
            md9 md9Var = this.H;
            int i = md9Var.d;
            md9Var.d = i + 1;
            if (vy6Var != null) {
                bundle = vy6Var.a;
            } else {
                bundle = null;
            }
            md9Var.b(10, i, 0, bundle, null);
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

    public final rd9 o(String str, String str2) {
        lq4 lq4Var = (lq4) this.n;
        if (lq4Var != null) {
            List list = lq4Var.b;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (((ty6) list.get(i)).d().equals(str)) {
                    rd9 rd9Var = new rd9(this, str, str2);
                    this.w.add(rd9Var);
                    if (this.I) {
                        rd9Var.b(this.H);
                    }
                    r();
                    return rd9Var;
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
                        md9 md9Var = new md9(this, messenger);
                        int i = md9Var.d;
                        md9Var.d = i + 1;
                        md9Var.h = i;
                        if (md9Var.b(1, i, 4, null, null)) {
                            try {
                                md9Var.a.getBinder().linkToDeath(md9Var, 0);
                                this.H = md9Var;
                                return;
                            } catch (RemoteException unused) {
                                md9Var.binderDied();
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
                ((nd9) arrayList.get(i)).c();
            }
            md9 md9Var = this.H;
            md9Var.b(2, 0, 0, null, null);
            md9Var.b.b.clear();
            md9Var.a.getBinder().unlinkToDeath(md9Var, 0);
            md9Var.r.s.post(new ld9(md9Var, (byte) 0));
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
        if (this.x && (((vy6) this.h) != null || !this.w.isEmpty())) {
            n();
        } else {
            q();
        }
    }

    public final String toString() {
        return "Service connection " + this.r.flattenToShortString();
    }
}
