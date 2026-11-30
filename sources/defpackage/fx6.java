package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import android.util.Log;
import j$.util.Objects;
public abstract class fx6 {
    public final Context a;
    public boolean b;
    public boolean c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object h;
    public Object n;

    public fx6(Context context, ui4 ui4Var) {
        this.e = new d1(this, (byte) 10);
        if (context != null) {
            this.a = context;
            if (ui4Var == null) {
                this.d = new ui4(new ComponentName(context, getClass()), (byte) 15);
                return;
            } else {
                this.d = ui4Var;
                return;
            }
        }
        kr5.i("context must not be null");
        throw null;
    }

    public dx6 c(String str) {
        if (str != null) {
            return null;
        }
        kr5.i("initialMemberRouteId cannot be null.");
        return null;
    }

    public abstract ex6 d(String str);

    public ex6 e(String str, String str2) {
        if (str != null) {
            if (str2 != null) {
                return d(str);
            }
            kr5.i("routeGroupId cannot be null");
            return null;
        }
        kr5.i("routeId cannot be null");
        return null;
    }

    public abstract void f(kw6 kw6Var);

    public final void g(dp4 dp4Var) {
        px6.b();
        if (((dp4) this.n) != dp4Var) {
            this.n = dp4Var;
            if (!this.c) {
                this.c = true;
                ((d1) this.e).sendEmptyMessage(1);
            }
        }
    }

    public final void h(kw6 kw6Var) {
        px6.b();
        if (!Objects.equals((kw6) this.h, kw6Var)) {
            this.h = kw6Var;
            if (!this.b) {
                this.b = true;
                ((d1) this.e).sendEmptyMessage(2);
            }
        }
    }

    public abstract Object i(ft3 ft3Var, Context context);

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
        ft3 ft3Var;
        synchronized (this.d) {
            Object obj = this.n;
            if (obj != null) {
                return obj;
            }
            try {
                ft3Var = ft3.c(this.a, ft3.c, (String) this.f);
            } catch (ct3 unused) {
                String concat = "com.google.android.gms.vision.".concat((String) this.h);
                if (Log.isLoggable("Vision", 3)) {
                    Log.d("Vision", "Cannot load thick client module, fall back to load optional module ".concat(concat));
                }
                try {
                    ft3Var = ft3.c(this.a, ft3.b, concat);
                } catch (ct3 e) {
                    qte.a(e, "Error loading optional module %s", concat);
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
                    ft3Var = null;
                }
            }
            if (ft3Var != null) {
                try {
                    this.n = i(ft3Var, this.a);
                } catch (RemoteException | ct3 e2) {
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

    public fx6(Context context, String str, String str2) {
        this.d = new Object();
        this.b = false;
        this.c = false;
        this.a = context;
        this.e = str;
        this.f = str2.length() != 0 ? "com.google.android.gms.vision.dynamite.".concat(str2) : new String("com.google.android.gms.vision.dynamite.");
        this.h = str2;
    }
}
