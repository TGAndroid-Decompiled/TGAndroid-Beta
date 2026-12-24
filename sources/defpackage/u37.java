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
public final class u37 {
    public static h65 c;
    public final Context a;
    public final ArrayList b = new ArrayList();

    static {
        Log.isLoggable("AxMediaRouter", 3);
    }

    public u37(Context context) {
        this.a = context;
    }

    public static void b() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        cub.b("The media router service must only be accessed on the application's main thread.");
    }

    public static h65 c() {
        h65 h65Var = c;
        if (h65Var != null) {
            return h65Var;
        }
        cub.b("getGlobalRouter cannot be called when sGlobal is null");
        return null;
    }

    public static u37 d(Context context) {
        if (context != null) {
            b();
            h65 h65Var = c;
            if (h65Var == null) {
                h65Var = new h65(context.getApplicationContext());
                c = h65Var;
            }
            ArrayList arrayList = h65Var.i;
            int size = arrayList.size();
            while (true) {
                size--;
                if (size >= 0) {
                    u37 u37Var = (u37) ((WeakReference) arrayList.get(size)).get();
                    if (u37Var == null) {
                        arrayList.remove(size);
                    } else if (u37Var.a == context) {
                        return u37Var;
                    }
                } else {
                    u37 u37Var2 = new u37(context);
                    arrayList.add(new WeakReference(u37Var2));
                    return u37Var2;
                }
            }
        } else {
            vi6.i("context must not be null");
            return null;
        }
    }

    public static MediaSessionCompat$Token e() {
        h65 h65Var = c;
        if (h65Var != null) {
            ue3 ue3Var = h65Var.C;
            if (ue3Var != null) {
                b57 b57Var = (b57) ue3Var.b;
                if (b57Var != null) {
                    return ((o47) b57Var.b).c;
                }
                return null;
            }
            b57 b57Var2 = h65Var.D;
            if (b57Var2 != null) {
                return ((o47) b57Var2.b).c;
            }
            return null;
        }
        return null;
    }

    public static s37 f() {
        b();
        return c().e();
    }

    public static boolean g() {
        Bundle bundle;
        if (c == null) {
            return false;
        }
        w37 w37Var = c().u;
        if (w37Var != null && (bundle = w37Var.e) != null && !bundle.getBoolean("androidx.mediarouter.media.MediaRouterParams.ENABLE_GROUP_VOLUME_UX", true)) {
            return false;
        }
        return true;
    }

    public static void i(w37 w37Var) {
        boolean z;
        b();
        h65 c2 = c();
        w37 w37Var2 = c2.u;
        e65 e65Var = c2.a;
        c2.u = w37Var;
        boolean f = c2.f();
        u17 u17Var = c2.r;
        if (f) {
            if (u17Var == null) {
                u17 u17Var2 = new u17(c2.h, new en4(c2, (byte) 4));
                c2.r = u17Var2;
                c2.a(u17Var2, true);
                c2.k();
                qh3 qh3Var = c2.c;
                ((Handler) qh3Var.d).post((ke7) qh3Var.h);
            }
            if (w37Var2 != null && w37Var2.d) {
                z = true;
            } else {
                z = false;
            }
            if (z != w37Var.d) {
                u17 u17Var3 = c2.r;
                u17Var3.h = c2.A;
                if (!u17Var3.b) {
                    u17Var3.b = true;
                    ((d1) u17Var3.e).sendEmptyMessage(2);
                }
            }
        } else if (u17Var != null) {
            r37 d = c2.d(u17Var);
            if (d != null) {
                b();
                u17Var.f = null;
                u17Var.h(null);
                c2.m(d, null);
                e65Var.b(514, d);
                c2.l.remove(d);
            }
            c2.r = null;
            qh3 qh3Var2 = c2.c;
            ((Handler) qh3Var2.d).post((ke7) qh3Var2.h);
        }
        e65Var.b(769, w37Var);
    }

    public static void j(int i) {
        if (i >= 0 && i <= 3) {
            b();
            h65 c2 = c();
            s37 c3 = c2.c();
            if (c2.e() != c3) {
                c2.i(c3, i);
                return;
            }
            return;
        }
        vi6.i("Unsupported reason to unselect route");
    }

    public final void a(m37 m37Var, n37 n37Var, int i) {
        o37 o37Var;
        if (m37Var != null) {
            if (n37Var != null) {
                b();
                ArrayList arrayList = this.b;
                int size = arrayList.size();
                boolean z = false;
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        if (((o37) arrayList.get(i2)).b == n37Var) {
                            break;
                        }
                        i2++;
                    } else {
                        i2 = -1;
                        break;
                    }
                }
                if (i2 < 0) {
                    o37Var = new o37(this, n37Var);
                    arrayList.add(o37Var);
                } else {
                    o37Var = (o37) arrayList.get(i2);
                }
                boolean z2 = true;
                if (i != o37Var.d) {
                    o37Var.d = i;
                    z = true;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if ((i & 1) != 0) {
                    z = true;
                }
                o37Var.e = elapsedRealtime;
                m37 m37Var2 = o37Var.c;
                m37Var2.a();
                m37Var.a();
                if (!m37Var2.b.containsAll(m37Var.b)) {
                    m37 m37Var3 = o37Var.c;
                    ?? obj = new Object();
                    if (m37Var3 != null) {
                        m37Var3.a();
                        if (!m37Var3.b.isEmpty()) {
                            obj.a = new ArrayList(m37Var3.b);
                        }
                        obj.a(m37Var.c());
                        o37Var.c = obj.b();
                    } else {
                        vi6.i("selector must not be null");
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
            vi6.i("callback must not be null");
            return;
        }
        vi6.i("selector must not be null");
    }

    public final void h(n37 n37Var) {
        if (n37Var != null) {
            b();
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    if (((o37) arrayList.get(i)).b == n37Var) {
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
        vi6.i("callback must not be null");
    }
}
