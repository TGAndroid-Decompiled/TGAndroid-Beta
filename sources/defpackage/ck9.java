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
public final class ck9 extends l37 implements ServiceConnection {
    public static final int H = 0;
    public wj9 E;
    public boolean F;
    public gh9 G;
    public final ComponentName r;
    public final yj9 s;
    public final ArrayList w;
    public boolean x;
    public boolean y;

    static {
        Log.isLoggable("MediaRouteProviderProxy", 3);
    }

    public ck9(Context context, ComponentName componentName) {
        super(context, new gm3(componentName, (byte) 21));
        this.w = new ArrayList();
        this.r = componentName;
        this.s = new Handler();
    }

    @Override
    public final j37 c(String str) {
        if (str != null) {
            ds4 ds4Var = (ds4) this.n;
            if (ds4Var != null) {
                List list = ds4Var.b;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    if (((o27) list.get(i)).d().equals(str)) {
                        ak9 ak9Var = new ak9(this, str);
                        this.w.add(ak9Var);
                        if (this.F) {
                            ak9Var.b(this.E);
                        }
                        r();
                        return ak9Var;
                    }
                }
            }
            return null;
        }
        vi6.i("initialMemberRouteId cannot be null.");
        return null;
    }

    @Override
    public final k37 d(String str) {
        if (str != null) {
            return o(str, null);
        }
        vi6.i("routeId cannot be null");
        return null;
    }

    @Override
    public final k37 e(String str, String str2) {
        if (str != null) {
            if (str2 != null) {
                return o(str, str2);
            }
            vi6.i("routeGroupId cannot be null");
            return null;
        }
        vi6.i("routeId cannot be null");
        return null;
    }

    @Override
    public final void f(q27 q27Var) {
        Bundle bundle;
        if (this.F) {
            wj9 wj9Var = this.E;
            int i = wj9Var.d;
            wj9Var.d = i + 1;
            if (q27Var != null) {
                bundle = q27Var.a;
            } else {
                bundle = null;
            }
            wj9Var.b(10, i, 0, bundle, null);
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

    public final bk9 o(String str, String str2) {
        ds4 ds4Var = (ds4) this.n;
        if (ds4Var != null) {
            List list = ds4Var.b;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (((o27) list.get(i)).d().equals(str)) {
                    bk9 bk9Var = new bk9(this, str, str2);
                    this.w.add(bk9Var);
                    if (this.F) {
                        bk9Var.b(this.E);
                    }
                    r();
                    return bk9Var;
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
                        wj9 wj9Var = new wj9(this, messenger);
                        int i = wj9Var.d;
                        wj9Var.d = i + 1;
                        wj9Var.h = i;
                        if (wj9Var.b(1, i, 4, null, null)) {
                            try {
                                wj9Var.a.getBinder().linkToDeath(wj9Var, 0);
                                this.E = wj9Var;
                                return;
                            } catch (RemoteException unused) {
                                wj9Var.binderDied();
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
                ((xj9) arrayList.get(i)).c();
            }
            wj9 wj9Var = this.E;
            wj9Var.b(2, 0, 0, null, null);
            wj9Var.b.b.clear();
            wj9Var.a.getBinder().unlinkToDeath(wj9Var, 0);
            wj9Var.r.s.post(new vj9(wj9Var, (byte) 0));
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
        if (this.x && (((q27) this.h) != null || !this.w.isEmpty())) {
            n();
        } else {
            q();
        }
    }

    public final String toString() {
        return "Service connection " + this.r.flattenToShortString();
    }
}
