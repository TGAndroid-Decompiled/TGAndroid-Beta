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
public final class nb9 extends fx6 implements ServiceConnection {
    public static final int H = 0;
    public hb9 E;
    public boolean F;
    public t08 G;
    public final ComponentName r;
    public final jb9 s;
    public final ArrayList w;
    public boolean x;
    public boolean y;

    static {
        Log.isLoggable("MediaRouteProviderProxy", 3);
    }

    public nb9(Context context, ComponentName componentName) {
        super(context, new ui4(componentName, (byte) 15));
        this.w = new ArrayList();
        this.r = componentName;
        this.s = new Handler();
    }

    @Override
    public final dx6 c(String str) {
        if (str != null) {
            dp4 dp4Var = (dp4) this.n;
            if (dp4Var != null) {
                List list = dp4Var.b;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    if (((iw6) list.get(i)).d().equals(str)) {
                        lb9 lb9Var = new lb9(this, str);
                        this.w.add(lb9Var);
                        if (this.F) {
                            lb9Var.b(this.E);
                        }
                        r();
                        return lb9Var;
                    }
                }
            }
            return null;
        }
        kr5.i("initialMemberRouteId cannot be null.");
        return null;
    }

    @Override
    public final ex6 d(String str) {
        if (str != null) {
            return o(str, null);
        }
        kr5.i("routeId cannot be null");
        return null;
    }

    @Override
    public final ex6 e(String str, String str2) {
        if (str != null) {
            if (str2 != null) {
                return o(str, str2);
            }
            kr5.i("routeGroupId cannot be null");
            return null;
        }
        kr5.i("routeId cannot be null");
        return null;
    }

    @Override
    public final void f(kw6 kw6Var) {
        Bundle bundle;
        if (this.F) {
            hb9 hb9Var = this.E;
            int i = hb9Var.d;
            hb9Var.d = i + 1;
            if (kw6Var != null) {
                bundle = kw6Var.a;
            } else {
                bundle = null;
            }
            hb9Var.b(10, i, 0, bundle, null);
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

    public final mb9 o(String str, String str2) {
        dp4 dp4Var = (dp4) this.n;
        if (dp4Var != null) {
            List list = dp4Var.b;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (((iw6) list.get(i)).d().equals(str)) {
                    mb9 mb9Var = new mb9(this, str, str2);
                    this.w.add(mb9Var);
                    if (this.F) {
                        mb9Var.b(this.E);
                    }
                    r();
                    return mb9Var;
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
                        hb9 hb9Var = new hb9(this, messenger);
                        int i = hb9Var.d;
                        hb9Var.d = i + 1;
                        hb9Var.h = i;
                        if (hb9Var.b(1, i, 4, null, null)) {
                            try {
                                hb9Var.a.getBinder().linkToDeath(hb9Var, 0);
                                this.E = hb9Var;
                                return;
                            } catch (RemoteException unused) {
                                hb9Var.binderDied();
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
                ((ib9) arrayList.get(i)).c();
            }
            hb9 hb9Var = this.E;
            hb9Var.b(2, 0, 0, null, null);
            hb9Var.b.b.clear();
            hb9Var.a.getBinder().unlinkToDeath(hb9Var, 0);
            hb9Var.r.s.post(new gb9(hb9Var, (byte) 0));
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
        if (this.x && (((kw6) this.h) != null || !this.w.isEmpty())) {
            n();
        } else {
            q();
        }
    }

    public final String toString() {
        return "Service connection " + this.r.flattenToShortString();
    }
}
