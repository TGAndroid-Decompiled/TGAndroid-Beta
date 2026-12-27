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
public final class n97 {
    public static pb5 c;
    public final Context a;
    public final ArrayList b = new ArrayList();

    static {
        Log.isLoggable("AxMediaRouter", 3);
    }

    public n97(Context context) {
        this.a = context;
    }

    public static void b() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        dld.b("The media router service must only be accessed on the application's main thread.");
    }

    public static pb5 c() {
        pb5 pb5Var = c;
        if (pb5Var != null) {
            return pb5Var;
        }
        dld.b("getGlobalRouter cannot be called when sGlobal is null");
        return null;
    }

    public static n97 d(Context context) {
        if (context != null) {
            b();
            pb5 pb5Var = c;
            if (pb5Var == null) {
                pb5Var = new pb5(context.getApplicationContext());
                c = pb5Var;
            }
            ArrayList arrayList = pb5Var.i;
            int size = arrayList.size();
            while (true) {
                size--;
                if (size >= 0) {
                    n97 n97Var = (n97) ((WeakReference) arrayList.get(size)).get();
                    if (n97Var == null) {
                        arrayList.remove(size);
                    } else if (n97Var.a == context) {
                        return n97Var;
                    }
                } else {
                    n97 n97Var2 = new n97(context);
                    arrayList.add(new WeakReference(n97Var2));
                    return n97Var2;
                }
            }
        } else {
            po6.j("context must not be null");
            return null;
        }
    }

    public static MediaSessionCompat$Token e() {
        pb5 pb5Var = c;
        if (pb5Var != null) {
            t63 t63Var = pb5Var.C;
            if (t63Var != null) {
                ta7 ta7Var = (ta7) t63Var.b;
                if (ta7Var != null) {
                    return ((ga7) ta7Var.b).c;
                }
                return null;
            }
            ta7 ta7Var2 = pb5Var.D;
            if (ta7Var2 != null) {
                return ((ga7) ta7Var2.b).c;
            }
            return null;
        }
        return null;
    }

    public static l97 f() {
        b();
        return c().e();
    }

    public static boolean g() {
        Bundle bundle;
        if (c == null) {
            return false;
        }
        p97 p97Var = c().u;
        if (p97Var != null && (bundle = p97Var.e) != null && !bundle.getBoolean("androidx.mediarouter.media.MediaRouterParams.ENABLE_GROUP_VOLUME_UX", true)) {
            return false;
        }
        return true;
    }

    public static void i(p97 p97Var) {
        boolean z;
        b();
        pb5 c2 = c();
        p97 p97Var2 = c2.u;
        mb5 mb5Var = c2.a;
        c2.u = p97Var;
        boolean f = c2.f();
        o77 o77Var = c2.r;
        if (f) {
            if (o77Var == null) {
                o77 o77Var2 = new o77(c2.h, new zo4(c2, (byte) 5));
                c2.r = o77Var2;
                c2.a(o77Var2, true);
                c2.k();
                fl3 fl3Var = c2.c;
                ((Handler) fl3Var.d).post((ak7) fl3Var.h);
            }
            if (p97Var2 != null && p97Var2.d) {
                z = true;
            } else {
                z = false;
            }
            if (z != p97Var.d) {
                o77 o77Var3 = c2.r;
                o77Var3.h = c2.A;
                if (!o77Var3.b) {
                    o77Var3.b = true;
                    ((c1) o77Var3.e).sendEmptyMessage(2);
                }
            }
        } else if (o77Var != null) {
            k97 d = c2.d(o77Var);
            if (d != null) {
                b();
                o77Var.f = null;
                o77Var.h(null);
                c2.m(d, null);
                mb5Var.b(514, d);
                c2.l.remove(d);
            }
            c2.r = null;
            fl3 fl3Var2 = c2.c;
            ((Handler) fl3Var2.d).post((ak7) fl3Var2.h);
        }
        mb5Var.b(769, p97Var);
    }

    public static void j(int i) {
        if (i >= 0 && i <= 3) {
            b();
            pb5 c2 = c();
            l97 c3 = c2.c();
            if (c2.e() != c3) {
                c2.i(c3, i);
                return;
            }
            return;
        }
        po6.j("Unsupported reason to unselect route");
    }

    public final void a(f97 f97Var, g97 g97Var, int i) {
        h97 h97Var;
        if (f97Var != null) {
            if (g97Var != null) {
                b();
                ArrayList arrayList = this.b;
                int size = arrayList.size();
                boolean z = false;
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        if (((h97) arrayList.get(i2)).b == g97Var) {
                            break;
                        }
                        i2++;
                    } else {
                        i2 = -1;
                        break;
                    }
                }
                if (i2 < 0) {
                    h97Var = new h97(this, g97Var);
                    arrayList.add(h97Var);
                } else {
                    h97Var = (h97) arrayList.get(i2);
                }
                boolean z2 = true;
                if (i != h97Var.d) {
                    h97Var.d = i;
                    z = true;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if ((i & 1) != 0) {
                    z = true;
                }
                h97Var.e = elapsedRealtime;
                f97 f97Var2 = h97Var.c;
                f97Var2.a();
                f97Var.a();
                if (!f97Var2.b.containsAll(f97Var.b)) {
                    f97 f97Var3 = h97Var.c;
                    ?? obj = new Object();
                    if (f97Var3 != null) {
                        f97Var3.a();
                        if (!f97Var3.b.isEmpty()) {
                            obj.a = new ArrayList(f97Var3.b);
                        }
                        obj.f(f97Var.c());
                        h97Var.c = obj.g();
                    } else {
                        po6.j("selector must not be null");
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
            po6.j("callback must not be null");
            return;
        }
        po6.j("selector must not be null");
    }

    public final void h(g97 g97Var) {
        if (g97Var != null) {
            b();
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    if (((h97) arrayList.get(i)).b == g97Var) {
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
        po6.j("callback must not be null");
    }
}
