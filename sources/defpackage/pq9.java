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
public final class pq9 extends e97 implements ServiceConnection {
    public static final int K = 0;
    public jq9 H;
    public boolean I;
    public ui9 J;
    public final ComponentName r;
    public final lq9 s;
    public final ArrayList w;
    public boolean x;
    public boolean y;

    static {
        Log.isLoggable("MediaRouteProviderProxy", 3);
    }

    public pq9(Context context, ComponentName componentName) {
        super(context, new kc5(componentName, (byte) 10));
        this.w = new ArrayList();
        this.r = componentName;
        this.s = new Handler();
    }

    @Override
    public final c97 c(String str) {
        if (str != null) {
            xw4 xw4Var = (xw4) this.n;
            if (xw4Var != null) {
                List list = xw4Var.b;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    if (((h87) list.get(i)).d().equals(str)) {
                        nq9 nq9Var = new nq9(this, str);
                        this.w.add(nq9Var);
                        if (this.I) {
                            nq9Var.b(this.H);
                        }
                        r();
                        return nq9Var;
                    }
                }
            }
            return null;
        }
        po6.j("initialMemberRouteId cannot be null.");
        return null;
    }

    @Override
    public final d97 d(String str) {
        if (str != null) {
            return o(str, null);
        }
        po6.j("routeId cannot be null");
        return null;
    }

    @Override
    public final d97 e(String str, String str2) {
        if (str != null) {
            if (str2 != null) {
                return o(str, str2);
            }
            po6.j("routeGroupId cannot be null");
            return null;
        }
        po6.j("routeId cannot be null");
        return null;
    }

    @Override
    public final void f(j87 j87Var) {
        Bundle bundle;
        if (this.I) {
            jq9 jq9Var = this.H;
            int i = jq9Var.d;
            jq9Var.d = i + 1;
            if (j87Var != null) {
                bundle = j87Var.a;
            } else {
                bundle = null;
            }
            jq9Var.b(10, i, 0, bundle, null);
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

    public final oq9 o(String str, String str2) {
        xw4 xw4Var = (xw4) this.n;
        if (xw4Var != null) {
            List list = xw4Var.b;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (((h87) list.get(i)).d().equals(str)) {
                    oq9 oq9Var = new oq9(this, str, str2);
                    this.w.add(oq9Var);
                    if (this.I) {
                        oq9Var.b(this.H);
                    }
                    r();
                    return oq9Var;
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
                        jq9 jq9Var = new jq9(this, messenger);
                        int i = jq9Var.d;
                        jq9Var.d = i + 1;
                        jq9Var.h = i;
                        if (jq9Var.b(1, i, 4, null, null)) {
                            try {
                                jq9Var.a.getBinder().linkToDeath(jq9Var, 0);
                                this.H = jq9Var;
                                return;
                            } catch (RemoteException unused) {
                                jq9Var.binderDied();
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
                ((kq9) arrayList.get(i)).c();
            }
            jq9 jq9Var = this.H;
            jq9Var.b(2, 0, 0, null, null);
            jq9Var.b.b.clear();
            jq9Var.a.getBinder().unlinkToDeath(jq9Var, 0);
            jq9Var.r.s.post(new iq9(jq9Var, (byte) 0));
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
        if (this.x && (((j87) this.h) != null || !this.w.isEmpty())) {
            n();
        } else {
            q();
        }
    }

    public final String toString() {
        return "Service connection " + this.r.flattenToShortString();
    }
}
