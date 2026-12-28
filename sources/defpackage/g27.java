package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import android.util.Log;
import j$.util.Objects;
public abstract class g27 {
    public final Context a;
    public boolean b;
    public boolean c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object h;
    public Object n;

    public g27(Context context, yd3 yd3Var) {
        this.e = new c1(this, (byte) 10);
        if (context != null) {
            this.a = context;
            if (yd3Var == null) {
                this.d = new yd3(new ComponentName(context, getClass()), (byte) 29);
                return;
            } else {
                this.d = yd3Var;
                return;
            }
        }
        ji6.l("context must not be null");
        throw null;
    }

    public e27 c(String str) {
        if (str != null) {
            return null;
        }
        ji6.l("initialMemberRouteId cannot be null.");
        return null;
    }

    public abstract f27 d(String str);

    public f27 e(String str, String str2) {
        if (str != null) {
            if (str2 != null) {
                return d(str);
            }
            ji6.l("routeGroupId cannot be null");
            return null;
        }
        ji6.l("routeId cannot be null");
        return null;
    }

    public abstract void f(l17 l17Var);

    public final void g(ys4 ys4Var) {
        q27.b();
        if (((ys4) this.n) != ys4Var) {
            this.n = ys4Var;
            if (!this.c) {
                this.c = true;
                ((c1) this.e).sendEmptyMessage(1);
            }
        }
    }

    public final void h(l17 l17Var) {
        q27.b();
        if (!Objects.equals((l17) this.h, l17Var)) {
            this.h = l17Var;
            if (!this.b) {
                this.b = true;
                ((c1) this.e).sendEmptyMessage(2);
            }
        }
    }

    public abstract Object i(kw3 kw3Var, Context context);

    public abstract void j();

    public final boolean k() {
        if (m() != null) {
            return true;
        }
        return false;
    }

    public final void l() {
        synchronized (this.d) {
            if (this.n == null) {
                return;
            }
            try {
                j();
            } catch (RemoteException e) {
                Log.e((String) this.e, "Could not finalize native handle", e);
            }
        }
    }

    public final Object m() {
        kw3 kw3Var;
        synchronized (this.d) {
            Object obj = this.n;
            if (obj != null) {
                return obj;
            }
            try {
                kw3Var = kw3.c(this.a, kw3.c, (String) this.f);
            } catch (hw3 unused) {
                String concat = "com.google.android.gms.vision.".concat((String) this.h);
                if (Log.isLoggable("Vision", 3)) {
                    Log.d("Vision", "Cannot load thick client module, fall back to load optional module ".concat(concat));
                }
                try {
                    kw3Var = kw3.c(this.a, kw3.b, concat);
                } catch (hw3 e) {
                    dqh.a(e, "Error loading optional module %s", concat);
                    if (!this.b) {
                        String str = (String) this.h;
                        if (Log.isLoggable("Vision", 3)) {
                            Log.d("Vision", "Broadcasting download intent for dependency ".concat(str));
                        }
                        Intent intent = new Intent();
                        intent.setClassName("com.google.android.gms", "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
                        intent.putExtra("com.google.android.gms.vision.DEPENDENCIES", (String) this.h);
                        intent.setAction("com.google.android.gms.vision.DEPENDENCY");
                        this.a.sendBroadcast(intent);
                        this.b = true;
                    }
                    kw3Var = null;
                }
            }
            if (kw3Var != null) {
                try {
                    this.n = i(kw3Var, this.a);
                } catch (RemoteException | hw3 e2) {
                    Log.e((String) this.e, "Error creating remote native handle", e2);
                }
            }
            boolean z = this.c;
            Object obj2 = this.n;
            if (!z) {
                if (obj2 == null) {
                    Log.w((String) this.e, "Native handle not yet available. Reverting to no-op handle.");
                    this.c = true;
                }
            } else if (obj2 != null) {
                Log.w((String) this.e, "Native handle is now available.");
            }
            return this.n;
        }
    }

    public g27(Context context, String str, String str2) {
        this.d = new Object();
        this.b = false;
        this.c = false;
        this.a = context;
        this.e = str;
        this.f = str2.length() != 0 ? "com.google.android.gms.vision.dynamite.".concat(str2) : new String("com.google.android.gms.vision.dynamite.");
        this.h = str2;
    }
}
