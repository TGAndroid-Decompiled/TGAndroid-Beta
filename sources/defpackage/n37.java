package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import android.util.Log;
import j$.util.Objects;
public abstract class n37 {
    public final Context a;
    public boolean b;
    public boolean c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object h;
    public Object n;

    public n37(Context context, zd3 zd3Var) {
        this.e = new c1(this, (byte) 10);
        if (context != null) {
            this.a = context;
            if (zd3Var == null) {
                this.d = new zd3(new ComponentName(context, getClass()), (byte) 29);
                return;
            } else {
                this.d = zd3Var;
                return;
            }
        }
        ej6.j("context must not be null");
        throw null;
    }

    public l37 c(String str) {
        if (str != null) {
            return null;
        }
        ej6.j("initialMemberRouteId cannot be null.");
        return null;
    }

    public abstract m37 d(String str);

    public m37 e(String str, String str2) {
        if (str != null) {
            if (str2 != null) {
                return d(str);
            }
            ej6.j("routeGroupId cannot be null");
            return null;
        }
        ej6.j("routeId cannot be null");
        return null;
    }

    public abstract void f(s27 s27Var);

    public final void g(zs4 zs4Var) {
        x37.b();
        if (((zs4) this.n) != zs4Var) {
            this.n = zs4Var;
            if (!this.c) {
                this.c = true;
                ((c1) this.e).sendEmptyMessage(1);
            }
        }
    }

    public final void h(s27 s27Var) {
        x37.b();
        if (!Objects.equals((s27) this.h, s27Var)) {
            this.h = s27Var;
            if (!this.b) {
                this.b = true;
                ((c1) this.e).sendEmptyMessage(2);
            }
        }
    }

    public abstract Object i(lw3 lw3Var, Context context);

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
        lw3 lw3Var;
        synchronized (this.d) {
            Object obj = this.n;
            if (obj != null) {
                return obj;
            }
            try {
                lw3Var = lw3.c(this.a, lw3.c, (String) this.f);
            } catch (iw3 unused) {
                String concat = "com.google.android.gms.vision.".concat((String) this.h);
                if (Log.isLoggable("Vision", 3)) {
                    Log.d("Vision", "Cannot load thick client module, fall back to load optional module ".concat(concat));
                }
                try {
                    lw3Var = lw3.c(this.a, lw3.b, concat);
                } catch (iw3 e) {
                    xth.a(e, "Error loading optional module %s", concat);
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
                    lw3Var = null;
                }
            }
            if (lw3Var != null) {
                try {
                    this.n = i(lw3Var, this.a);
                } catch (RemoteException | iw3 e2) {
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

    public n37(Context context, String str, String str2) {
        this.d = new Object();
        this.b = false;
        this.c = false;
        this.a = context;
        this.e = str;
        this.f = str2.length() != 0 ? "com.google.android.gms.vision.dynamite.".concat(str2) : new String("com.google.android.gms.vision.dynamite.");
        this.h = str2;
    }
}
