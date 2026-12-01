package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import android.util.Log;
import j$.util.Objects;
public abstract class ez6 {
    public final Context a;
    public boolean b;
    public boolean c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object h;
    public Object n;

    public ez6(Context context, li4 li4Var) {
        this.e = new d1(this, (byte) 10);
        if (context != null) {
            this.a = context;
            if (li4Var == null) {
                this.d = new li4(new ComponentName(context, getClass()), (byte) 17);
                return;
            } else {
                this.d = li4Var;
                return;
            }
        }
        te6.i("context must not be null");
        throw null;
    }

    public cz6 c(String str) {
        if (str != null) {
            return null;
        }
        te6.i("initialMemberRouteId cannot be null.");
        return null;
    }

    public abstract dz6 d(String str);

    public dz6 e(String str, String str2) {
        if (str != null) {
            if (str2 != null) {
                return d(str);
            }
            te6.i("routeGroupId cannot be null");
            return null;
        }
        te6.i("routeId cannot be null");
        return null;
    }

    public abstract void f(jy6 jy6Var);

    public final void g(eq4 eq4Var) {
        oz6.b();
        if (((eq4) this.n) != eq4Var) {
            this.n = eq4Var;
            if (!this.c) {
                this.c = true;
                ((d1) this.e).sendEmptyMessage(1);
            }
        }
    }

    public final void h(jy6 jy6Var) {
        oz6.b();
        if (!Objects.equals((jy6) this.h, jy6Var)) {
            this.h = jy6Var;
            if (!this.b) {
                this.b = true;
                ((d1) this.e).sendEmptyMessage(2);
            }
        }
    }

    public abstract Object i(du3 du3Var, Context context);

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
        du3 du3Var;
        synchronized (this.d) {
            Object obj = this.n;
            if (obj != null) {
                return obj;
            }
            try {
                du3Var = du3.c(this.a, du3.c, (String) this.f);
            } catch (au3 unused) {
                String concat = "com.google.android.gms.vision.".concat((String) this.h);
                if (Log.isLoggable("Vision", 3)) {
                    Log.d("Vision", "Cannot load thick client module, fall back to load optional module ".concat(concat));
                }
                try {
                    du3Var = du3.c(this.a, du3.b, concat);
                } catch (au3 e) {
                    xwe.a(e, "Error loading optional module %s", concat);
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
                    du3Var = null;
                }
            }
            if (du3Var != null) {
                try {
                    this.n = i(du3Var, this.a);
                } catch (RemoteException | au3 e2) {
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

    public ez6(Context context, String str, String str2) {
        this.d = new Object();
        this.b = false;
        this.c = false;
        this.a = context;
        this.e = str;
        this.f = str2.length() != 0 ? "com.google.android.gms.vision.dynamite.".concat(str2) : new String("com.google.android.gms.vision.dynamite.");
        this.h = str2;
    }
}
