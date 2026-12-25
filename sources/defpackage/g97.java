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
public final class g97 {
    public static sb5 c;
    public final Context a;
    public final ArrayList b = new ArrayList();

    static {
        Log.isLoggable("AxMediaRouter", 3);
    }

    public g97(Context context) {
        this.a = context;
    }

    public static void b() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        qac.g("The media router service must only be accessed on the application's main thread.");
    }

    public static sb5 c() {
        sb5 sb5Var = c;
        if (sb5Var != null) {
            return sb5Var;
        }
        qac.g("getGlobalRouter cannot be called when sGlobal is null");
        return null;
    }

    public static g97 d(Context context) {
        if (context != null) {
            b();
            sb5 sb5Var = c;
            if (sb5Var == null) {
                sb5Var = new sb5(context.getApplicationContext());
                c = sb5Var;
            }
            ArrayList arrayList = sb5Var.i;
            int size = arrayList.size();
            while (true) {
                size--;
                if (size >= 0) {
                    g97 g97Var = (g97) ((WeakReference) arrayList.get(size)).get();
                    if (g97Var == null) {
                        arrayList.remove(size);
                    } else if (g97Var.a == context) {
                        return g97Var;
                    }
                } else {
                    g97 g97Var2 = new g97(context);
                    arrayList.add(new WeakReference(g97Var2));
                    return g97Var2;
                }
            }
        } else {
            to6.k("context must not be null");
            return null;
        }
    }

    public static MediaSessionCompat$Token e() {
        sb5 sb5Var = c;
        if (sb5Var != null) {
            z63 z63Var = sb5Var.C;
            if (z63Var != null) {
                ma7 ma7Var = (ma7) z63Var.b;
                if (ma7Var != null) {
                    return ((z97) ma7Var.b).c;
                }
                return null;
            }
            ma7 ma7Var2 = sb5Var.D;
            if (ma7Var2 != null) {
                return ((z97) ma7Var2.b).c;
            }
            return null;
        }
        return null;
    }

    public static e97 f() {
        b();
        return c().e();
    }

    public static boolean g() {
        Bundle bundle;
        if (c == null) {
            return false;
        }
        i97 i97Var = c().u;
        if (i97Var != null && (bundle = i97Var.e) != null && !bundle.getBoolean("androidx.mediarouter.media.MediaRouterParams.ENABLE_GROUP_VOLUME_UX", true)) {
            return false;
        }
        return true;
    }

    public static void i(i97 i97Var) {
        boolean z;
        b();
        sb5 c2 = c();
        i97 i97Var2 = c2.u;
        pb5 pb5Var = c2.a;
        c2.u = i97Var;
        boolean f = c2.f();
        g77 g77Var = c2.r;
        if (f) {
            if (g77Var == null) {
                g77 g77Var2 = new g77(c2.h, new sp4(c2, (byte) 6));
                c2.r = g77Var2;
                c2.a(g77Var2, true);
                c2.k();
                kl3 kl3Var = c2.c;
                ((Handler) kl3Var.d).post((vj7) kl3Var.h);
            }
            if (i97Var2 != null && i97Var2.d) {
                z = true;
            } else {
                z = false;
            }
            if (z != i97Var.d) {
                g77 g77Var3 = c2.r;
                g77Var3.h = c2.A;
                if (!g77Var3.b) {
                    g77Var3.b = true;
                    ((c1) g77Var3.e).sendEmptyMessage(2);
                }
            }
        } else if (g77Var != null) {
            d97 d = c2.d(g77Var);
            if (d != null) {
                b();
                g77Var.f = null;
                g77Var.h(null);
                c2.m(d, null);
                pb5Var.b(514, d);
                c2.l.remove(d);
            }
            c2.r = null;
            kl3 kl3Var2 = c2.c;
            ((Handler) kl3Var2.d).post((vj7) kl3Var2.h);
        }
        pb5Var.b(769, i97Var);
    }

    public static void j(int i) {
        if (i >= 0 && i <= 3) {
            b();
            sb5 c2 = c();
            e97 c3 = c2.c();
            if (c2.e() != c3) {
                c2.i(c3, i);
                return;
            }
            return;
        }
        to6.k("Unsupported reason to unselect route");
    }

    public final void a(y87 y87Var, z87 z87Var, int i) {
        a97 a97Var;
        if (y87Var != null) {
            if (z87Var != null) {
                b();
                ArrayList arrayList = this.b;
                int size = arrayList.size();
                boolean z = false;
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        if (((a97) arrayList.get(i2)).b == z87Var) {
                            break;
                        }
                        i2++;
                    } else {
                        i2 = -1;
                        break;
                    }
                }
                if (i2 < 0) {
                    a97Var = new a97(this, z87Var);
                    arrayList.add(a97Var);
                } else {
                    a97Var = (a97) arrayList.get(i2);
                }
                boolean z2 = true;
                if (i != a97Var.d) {
                    a97Var.d = i;
                    z = true;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if ((i & 1) != 0) {
                    z = true;
                }
                a97Var.e = elapsedRealtime;
                y87 y87Var2 = a97Var.c;
                y87Var2.a();
                y87Var.a();
                if (!y87Var2.b.containsAll(y87Var.b)) {
                    y87 y87Var3 = a97Var.c;
                    ?? obj = new Object();
                    if (y87Var3 != null) {
                        y87Var3.a();
                        if (!y87Var3.b.isEmpty()) {
                            obj.a = new ArrayList(y87Var3.b);
                        }
                        obj.f(y87Var.c());
                        a97Var.c = obj.g();
                    } else {
                        to6.k("selector must not be null");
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
            to6.k("callback must not be null");
            return;
        }
        to6.k("selector must not be null");
    }

    public final void h(z87 z87Var) {
        if (z87Var != null) {
            b();
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    if (((a97) arrayList.get(i)).b == z87Var) {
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
        to6.k("callback must not be null");
    }
}
