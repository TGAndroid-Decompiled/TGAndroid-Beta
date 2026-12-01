package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import android.util.Log;
import j$.util.Objects;
public abstract class fz6 {
    public final Context a;
    public boolean b;
    public boolean c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object h;
    public Object n;

    public fz6(Context context, mi4 mi4Var) {
        this.e = new d1(this, (byte) 10);
        if (context != null) {
            this.a = context;
            if (mi4Var == null) {
                this.d = new mi4(new ComponentName(context, getClass()), (byte) 17);
                return;
            } else {
                this.d = mi4Var;
                return;
            }
        }
        ue6.j("context must not be null");
        throw null;
    }

    public dz6 c(String str) {
        if (str != null) {
            return null;
        }
        ue6.j("initialMemberRouteId cannot be null.");
        return null;
    }

    public abstract ez6 d(String str);

    public ez6 e(String str, String str2) {
        if (str != null) {
            if (str2 != null) {
                return d(str);
            }
            ue6.j("routeGroupId cannot be null");
            return null;
        }
        ue6.j("routeId cannot be null");
        return null;
    }

    public abstract void f(ky6 ky6Var);

    public final void g(fq4 fq4Var) {
        pz6.b();
        if (((fq4) this.n) != fq4Var) {
            this.n = fq4Var;
            if (!this.c) {
                this.c = true;
                ((d1) this.e).sendEmptyMessage(1);
            }
        }
    }

    public final void h(ky6 ky6Var) {
        pz6.b();
        if (!Objects.equals((ky6) this.h, ky6Var)) {
            this.h = ky6Var;
            if (!this.b) {
                this.b = true;
                ((d1) this.e).sendEmptyMessage(2);
            }
        }
    }

    public abstract Object i(eu3 eu3Var, Context context);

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
        eu3 eu3Var;
        synchronized (this.d) {
            Object obj = this.n;
            if (obj != null) {
                return obj;
            }
            try {
                eu3Var = eu3.c(this.a, eu3.c, (String) this.f);
            } catch (bu3 unused) {
                String concat = "com.google.android.gms.vision.".concat((String) this.h);
                if (Log.isLoggable("Vision", 3)) {
                    Log.d("Vision", "Cannot load thick client module, fall back to load optional module ".concat(concat));
                }
                try {
                    eu3Var = eu3.c(this.a, eu3.b, concat);
                } catch (bu3 e) {
                    wwe.a(e, "Error loading optional module %s", concat);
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
                    eu3Var = null;
                }
            }
            if (eu3Var != null) {
                try {
                    this.n = i(eu3Var, this.a);
                } catch (RemoteException | bu3 e2) {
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

    public fz6(Context context, String str, String str2) {
        this.d = new Object();
        this.b = false;
        this.c = false;
        this.a = context;
        this.e = str;
        this.f = str2.length() != 0 ? "com.google.android.gms.vision.dynamite.".concat(str2) : new String("com.google.android.gms.vision.dynamite.");
        this.h = str2;
    }
}
