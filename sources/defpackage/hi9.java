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
public final class hi9 extends i27 implements ServiceConnection {
    public static final int H = 0;
    public bi9 E;
    public boolean F;
    public a88 G;
    public final ComponentName r;
    public final di9 s;
    public final ArrayList w;
    public boolean x;
    public boolean y;

    static {
        Log.isLoggable("MediaRouteProviderProxy", 3);
    }

    public hi9(Context context, ComponentName componentName) {
        super(context, new yl4(componentName, (byte) 18));
        this.w = new ArrayList();
        this.r = componentName;
        this.s = new Handler();
    }

    @Override
    public final g27 c(String str) {
        if (str != null) {
            ds4 ds4Var = (ds4) this.n;
            if (ds4Var != null) {
                List list = ds4Var.b;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    if (((l17) list.get(i)).d().equals(str)) {
                        fi9 fi9Var = new fi9(this, str);
                        this.w.add(fi9Var);
                        if (this.F) {
                            fi9Var.b(this.E);
                        }
                        r();
                        return fi9Var;
                    }
                }
            }
            return null;
        }
        ji6.j("initialMemberRouteId cannot be null.");
        return null;
    }

    @Override
    public final h27 d(String str) {
        if (str != null) {
            return o(str, null);
        }
        ji6.j("routeId cannot be null");
        return null;
    }

    @Override
    public final h27 e(String str, String str2) {
        if (str != null) {
            if (str2 != null) {
                return o(str, str2);
            }
            ji6.j("routeGroupId cannot be null");
            return null;
        }
        ji6.j("routeId cannot be null");
        return null;
    }

    @Override
    public final void f(n17 n17Var) {
        Bundle bundle;
        if (this.F) {
            bi9 bi9Var = this.E;
            int i = bi9Var.d;
            bi9Var.d = i + 1;
            if (n17Var != null) {
                bundle = n17Var.a;
            } else {
                bundle = null;
            }
            bi9Var.b(10, i, 0, bundle, null);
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

    public final gi9 o(String str, String str2) {
        ds4 ds4Var = (ds4) this.n;
        if (ds4Var != null) {
            List list = ds4Var.b;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (((l17) list.get(i)).d().equals(str)) {
                    gi9 gi9Var = new gi9(this, str, str2);
                    this.w.add(gi9Var);
                    if (this.F) {
                        gi9Var.b(this.E);
                    }
                    r();
                    return gi9Var;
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
                        bi9 bi9Var = new bi9(this, messenger);
                        int i = bi9Var.d;
                        bi9Var.d = i + 1;
                        bi9Var.h = i;
                        if (bi9Var.b(1, i, 4, null, null)) {
                            try {
                                bi9Var.a.getBinder().linkToDeath(bi9Var, 0);
                                this.E = bi9Var;
                                return;
                            } catch (RemoteException unused) {
                                bi9Var.binderDied();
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
                ((ci9) arrayList.get(i)).c();
            }
            bi9 bi9Var = this.E;
            bi9Var.b(2, 0, 0, null, null);
            bi9Var.b.b.clear();
            bi9Var.a.getBinder().unlinkToDeath(bi9Var, 0);
            bi9Var.r.s.post(new ai9(bi9Var, (byte) 0));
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
        if (this.x && (((n17) this.h) != null || !this.w.isEmpty())) {
            n();
        } else {
            q();
        }
    }

    public final String toString() {
        return "Service connection " + this.r.flattenToShortString();
    }
}
