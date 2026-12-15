package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import android.util.Log;
import j$.util.Objects;
public abstract class c27 {
    public final Context a;
    public boolean b;
    public boolean c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object h;
    public Object n;

    public c27(Context context, vl4 vl4Var) {
        this.e = new d1(this, (byte) 10);
        if (context != null) {
            this.a = context;
            if (vl4Var == null) {
                this.d = new vl4(new ComponentName(context, getClass()), (byte) 18);
                return;
            } else {
                this.d = vl4Var;
                return;
            }
        }
        ei6.j("context must not be null");
        throw null;
    }

    public a27 c(String str) {
        if (str != null) {
            return null;
        }
        ei6.j("initialMemberRouteId cannot be null.");
        return null;
    }

    public abstract b27 d(String str);

    public b27 e(String str, String str2) {
        if (str != null) {
            if (str2 != null) {
                return d(str);
            }
            ei6.j("routeGroupId cannot be null");
            return null;
        }
        ei6.j("routeId cannot be null");
        return null;
    }

    public abstract void f(h17 h17Var);

    public final void g(as4 as4Var) {
        l27.b();
        if (((as4) this.n) != as4Var) {
            this.n = as4Var;
            if (!this.c) {
                this.c = true;
                ((d1) this.e).sendEmptyMessage(1);
            }
        }
    }

    public final void h(h17 h17Var) {
        l27.b();
        if (!Objects.equals((h17) this.h, h17Var)) {
            this.h = h17Var;
            if (!this.b) {
                this.b = true;
                ((d1) this.e).sendEmptyMessage(2);
            }
        }
    }

    public abstract Object i(tv3 tv3Var, Context context);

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
        tv3 tv3Var;
        synchronized (this.d) {
            Object obj = this.n;
            if (obj != null) {
                return obj;
            }
            try {
                tv3Var = tv3.c(this.a, tv3.c, (String) this.f);
            } catch (qv3 unused) {
                String concat = "com.google.android.gms.vision.".concat((String) this.h);
                if (Log.isLoggable("Vision", 3)) {
                    Log.d("Vision", "Cannot load thick client module, fall back to load optional module ".concat(concat));
                }
                try {
                    tv3Var = tv3.c(this.a, tv3.b, concat);
                } catch (qv3 e) {
                    j2f.a(e, "Error loading optional module %s", concat);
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
                    tv3Var = null;
                }
            }
            if (tv3Var != null) {
                try {
                    this.n = i(tv3Var, this.a);
                } catch (RemoteException | qv3 e2) {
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

    public c27(Context context, String str, String str2) {
        this.d = new Object();
        this.b = false;
        this.c = false;
        this.a = context;
        this.e = str;
        this.f = str2.length() != 0 ? "com.google.android.gms.vision.dynamite.".concat(str2) : new String("com.google.android.gms.vision.dynamite.");
        this.h = str2;
    }
}
