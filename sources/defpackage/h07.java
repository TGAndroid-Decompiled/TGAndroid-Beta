package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.util.Log;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
public final class h07 {
    public static j35 c;
    public final Context a;
    public final ArrayList b = new ArrayList();

    static {
        Log.isLoggable("AxMediaRouter", 3);
    }

    public h07(Context context) {
        this.a = context;
    }

    public static void b() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        jnb.g("The media router service must only be accessed on the application's main thread.");
    }

    public static j35 c() {
        j35 j35Var = c;
        if (j35Var != null) {
            return j35Var;
        }
        jnb.g("getGlobalRouter cannot be called when sGlobal is null");
        return null;
    }

    public static h07 d(Context context) {
        if (context != null) {
            b();
            j35 j35Var = c;
            if (j35Var == null) {
                j35Var = new j35(context.getApplicationContext());
                c = j35Var;
            }
            ArrayList arrayList = j35Var.i;
            int size = arrayList.size();
            while (true) {
                size--;
                if (size >= 0) {
                    h07 h07Var = (h07) ((WeakReference) arrayList.get(size)).get();
                    if (h07Var == null) {
                        arrayList.remove(size);
                    } else if (h07Var.a == context) {
                        return h07Var;
                    }
                } else {
                    h07 h07Var2 = new h07(context);
                    arrayList.add(new WeakReference(h07Var2));
                    return h07Var2;
                }
            }
        } else {
            nf6.i("context must not be null");
            return null;
        }
    }

    public static MediaSessionCompat$Token e() {
        j35 j35Var = c;
        if (j35Var != null) {
            no3 no3Var = j35Var.C;
            if (no3Var != null) {
                n17 n17Var = (n17) no3Var.b;
                if (n17Var != null) {
                    return ((a17) n17Var.b).c;
                }
                return null;
            }
            n17 n17Var2 = j35Var.D;
            if (n17Var2 != null) {
                return ((a17) n17Var2.b).c;
            }
            return null;
        }
        return null;
    }

    public static f07 f() {
        b();
        return c().e();
    }

    public static boolean g() {
        Bundle bundle;
        if (c == null) {
            return false;
        }
        j07 j07Var = c().u;
        if (j07Var != null && (bundle = j07Var.e) != null && !bundle.getBoolean("androidx.mediarouter.media.MediaRouterParams.ENABLE_GROUP_VOLUME_UX", true)) {
            return false;
        }
        return true;
    }

    public static void i(j07 j07Var) {
        boolean z;
        b();
        j35 c2 = c();
        j07 j07Var2 = c2.u;
        g35 g35Var = c2.a;
        c2.u = j07Var;
        boolean f = c2.f();
        gy6 gy6Var = c2.r;
        if (f) {
            if (gy6Var == null) {
                gy6 gy6Var2 = new gy6(c2.h, new nz3(c2, (byte) 8));
                c2.r = gy6Var2;
                c2.a(gy6Var2, true);
                c2.k();
                wg3 wg3Var = c2.c;
                ((Handler) wg3Var.d).post((y87) wg3Var.h);
            }
            if (j07Var2 != null && j07Var2.d) {
                z = true;
            } else {
                z = false;
            }
            if (z != j07Var.d) {
                gy6 gy6Var3 = c2.r;
                gy6Var3.h = c2.A;
                if (!gy6Var3.b) {
                    gy6Var3.b = true;
                    ((d1) gy6Var3.e).sendEmptyMessage(2);
                }
            }
        } else if (gy6Var != null) {
            e07 d = c2.d(gy6Var);
            if (d != null) {
                b();
                gy6Var.f = null;
                gy6Var.h(null);
                c2.m(d, null);
                g35Var.b(514, d);
                c2.l.remove(d);
            }
            c2.r = null;
            wg3 wg3Var2 = c2.c;
            ((Handler) wg3Var2.d).post((y87) wg3Var2.h);
        }
        g35Var.b(769, j07Var);
    }

    public static void j(int i) {
        if (i >= 0 && i <= 3) {
            b();
            j35 c2 = c();
            f07 c3 = c2.c();
            if (c2.e() != c3) {
                c2.i(c3, i);
                return;
            }
            return;
        }
        nf6.i("Unsupported reason to unselect route");
    }

    public final void a(zz6 zz6Var, a07 a07Var, int i) {
        b07 b07Var;
        if (zz6Var != null) {
            if (a07Var != null) {
                b();
                ArrayList arrayList = this.b;
                int size = arrayList.size();
                boolean z = false;
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        if (((b07) arrayList.get(i2)).b == a07Var) {
                            break;
                        }
                        i2++;
                    } else {
                        i2 = -1;
                        break;
                    }
                }
                if (i2 < 0) {
                    b07Var = new b07(this, a07Var);
                    arrayList.add(b07Var);
                } else {
                    b07Var = (b07) arrayList.get(i2);
                }
                boolean z2 = true;
                if (i != b07Var.d) {
                    b07Var.d = i;
                    z = true;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if ((i & 1) != 0) {
                    z = true;
                }
                b07Var.e = elapsedRealtime;
                zz6 zz6Var2 = b07Var.c;
                zz6Var2.a();
                zz6Var.a();
                if (!zz6Var2.b.containsAll(zz6Var.b)) {
                    zz6 zz6Var3 = b07Var.c;
                    ?? obj = new Object();
                    if (zz6Var3 != null) {
                        zz6Var3.a();
                        if (!zz6Var3.b.isEmpty()) {
                            obj.a = new ArrayList(zz6Var3.b);
                        }
                        obj.a(zz6Var.c());
                        b07Var.c = obj.b();
                    } else {
                        nf6.i("selector must not be null");
                        return;
                    }
                } else {
                    z2 = z;
                }
                if (z2) {
                    c().k();
                    return;
                }
                return;
            }
            nf6.i("callback must not be null");
            return;
        }
        nf6.i("selector must not be null");
    }

    public final void h(a07 a07Var) {
        if (a07Var != null) {
            b();
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    if (((b07) arrayList.get(i)).b == a07Var) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                arrayList.remove(i);
                c().k();
                return;
            }
            return;
        }
        nf6.i("callback must not be null");
    }
}
