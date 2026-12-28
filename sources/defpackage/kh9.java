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
public final class kh9 extends g27 implements ServiceConnection {
    public static final int K = 0;
    public eh9 H;
    public boolean I;
    public tb9 J;
    public final ComponentName r;
    public final gh9 s;
    public final ArrayList w;
    public boolean x;
    public boolean y;

    static {
        Log.isLoggable("MediaRouteProviderProxy", 3);
    }

    public kh9(Context context, ComponentName componentName) {
        super(context, new yd3(componentName, (byte) 29));
        this.w = new ArrayList();
        this.r = componentName;
        this.s = new Handler();
    }

    @Override
    public final e27 c(String str) {
        if (str != null) {
            ys4 ys4Var = (ys4) this.n;
            if (ys4Var != null) {
                List list = ys4Var.b;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    if (((j17) list.get(i)).d().equals(str)) {
                        ih9 ih9Var = new ih9(this, str);
                        this.w.add(ih9Var);
                        if (this.I) {
                            ih9Var.b(this.H);
                        }
                        r();
                        return ih9Var;
                    }
                }
            }
            return null;
        }
        ji6.l("initialMemberRouteId cannot be null.");
        return null;
    }

    @Override
    public final f27 d(String str) {
        if (str != null) {
            return o(str, null);
        }
        ji6.l("routeId cannot be null");
        return null;
    }

    @Override
    public final f27 e(String str, String str2) {
        if (str != null) {
            if (str2 != null) {
                return o(str, str2);
            }
            ji6.l("routeGroupId cannot be null");
            return null;
        }
        ji6.l("routeId cannot be null");
        return null;
    }

    @Override
    public final void f(l17 l17Var) {
        Bundle bundle;
        if (this.I) {
            eh9 eh9Var = this.H;
            int i = eh9Var.d;
            eh9Var.d = i + 1;
            if (l17Var != null) {
                bundle = l17Var.a;
            } else {
                bundle = null;
            }
            eh9Var.b(10, i, 0, bundle, null);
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

    public final jh9 o(String str, String str2) {
        ys4 ys4Var = (ys4) this.n;
        if (ys4Var != null) {
            List list = ys4Var.b;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (((j17) list.get(i)).d().equals(str)) {
                    jh9 jh9Var = new jh9(this, str, str2);
                    this.w.add(jh9Var);
                    if (this.I) {
                        jh9Var.b(this.H);
                    }
                    r();
                    return jh9Var;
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
                        eh9 eh9Var = new eh9(this, messenger);
                        int i = eh9Var.d;
                        eh9Var.d = i + 1;
                        eh9Var.h = i;
                        if (eh9Var.b(1, i, 4, null, null)) {
                            try {
                                eh9Var.a.getBinder().linkToDeath(eh9Var, 0);
                                this.H = eh9Var;
                                return;
                            } catch (RemoteException unused) {
                                eh9Var.binderDied();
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
                ((fh9) arrayList.get(i)).c();
            }
            eh9 eh9Var = this.H;
            eh9Var.b(2, 0, 0, null, null);
            eh9Var.b.b.clear();
            eh9Var.a.getBinder().unlinkToDeath(eh9Var, 0);
            eh9Var.r.s.post(new dh9(eh9Var, (byte) 0));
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
