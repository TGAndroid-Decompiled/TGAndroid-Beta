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
public final class q27 {
    public static m75 c;
    public final Context a;
    public final ArrayList b = new ArrayList();

    static {
        Log.isLoggable("AxMediaRouter", 3);
    }

    public q27(Context context) {
        this.a = context;
    }

    public static void b() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        vce.b("The media router service must only be accessed on the application's main thread.");
    }

    public static m75 c() {
        m75 m75Var = c;
        if (m75Var != null) {
            return m75Var;
        }
        vce.b("getGlobalRouter cannot be called when sGlobal is null");
        return null;
    }

    public static q27 d(Context context) {
        if (context != null) {
            b();
            m75 m75Var = c;
            if (m75Var == null) {
                m75Var = new m75(context.getApplicationContext());
                c = m75Var;
            }
            ArrayList arrayList = m75Var.i;
            int size = arrayList.size();
            while (true) {
                size--;
                if (size >= 0) {
                    q27 q27Var = (q27) ((WeakReference) arrayList.get(size)).get();
                    if (q27Var == null) {
                        arrayList.remove(size);
                    } else if (q27Var.a == context) {
                        return q27Var;
                    }
                } else {
                    q27 q27Var2 = new q27(context);
                    arrayList.add(new WeakReference(q27Var2));
                    return q27Var2;
                }
            }
        } else {
            ji6.l("context must not be null");
            return null;
        }
    }

    public static MediaSessionCompat$Token e() {
        m75 m75Var = c;
        if (m75Var != null) {
            bl2 bl2Var = m75Var.C;
            if (bl2Var != null) {
                w37 w37Var = (w37) bl2Var.b;
                if (w37Var != null) {
                    return ((j37) w37Var.b).c;
                }
                return null;
            }
            w37 w37Var2 = m75Var.D;
            if (w37Var2 != null) {
                return ((j37) w37Var2.b).c;
            }
            return null;
        }
        return null;
    }

    public static o27 f() {
        b();
        return c().e();
    }

    public static boolean g() {
        Bundle bundle;
        if (c == null) {
            return false;
        }
        s27 s27Var = c().u;
        if (s27Var != null && (bundle = s27Var.e) != null && !bundle.getBoolean("androidx.mediarouter.media.MediaRouterParams.ENABLE_GROUP_VOLUME_UX", true)) {
            return false;
        }
        return true;
    }

    public static void i(s27 s27Var) {
        boolean z;
        b();
        m75 c2 = c();
        s27 s27Var2 = c2.u;
        j75 j75Var = c2.a;
        c2.u = s27Var;
        boolean f = c2.f();
        r07 r07Var = c2.r;
        if (f) {
            if (r07Var == null) {
                r07 r07Var2 = new r07(c2.h, new ae3(c2, (byte) 10));
                c2.r = r07Var2;
                c2.a(r07Var2, true);
                c2.k();
                ii3 ii3Var = c2.c;
                ((Handler) ii3Var.d).post((bv6) ii3Var.h);
            }
            if (s27Var2 != null && s27Var2.d) {
                z = true;
            } else {
                z = false;
            }
            if (z != s27Var.d) {
                r07 r07Var3 = c2.r;
                r07Var3.h = c2.A;
                if (!r07Var3.b) {
                    r07Var3.b = true;
                    ((c1) r07Var3.e).sendEmptyMessage(2);
                }
            }
        } else if (r07Var != null) {
            n27 d = c2.d(r07Var);
            if (d != null) {
                b();
                r07Var.f = null;
                r07Var.h(null);
                c2.m(d, null);
                j75Var.b(514, d);
                c2.l.remove(d);
            }
            c2.r = null;
            ii3 ii3Var2 = c2.c;
            ((Handler) ii3Var2.d).post((bv6) ii3Var2.h);
        }
        j75Var.b(769, s27Var);
    }

    public static void j(int i) {
        if (i >= 0 && i <= 3) {
            b();
            m75 c2 = c();
            o27 c3 = c2.c();
            if (c2.e() != c3) {
                c2.i(c3, i);
                return;
            }
            return;
        }
        ji6.l("Unsupported reason to unselect route");
    }

    public final void a(i27 i27Var, j27 j27Var, int i) {
        k27 k27Var;
        if (i27Var != null) {
            if (j27Var != null) {
                b();
                ArrayList arrayList = this.b;
                int size = arrayList.size();
                boolean z = false;
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        if (((k27) arrayList.get(i2)).b == j27Var) {
                            break;
                        }
                        i2++;
                    } else {
                        i2 = -1;
                        break;
                    }
                }
                if (i2 < 0) {
                    k27Var = new k27(this, j27Var);
                    arrayList.add(k27Var);
                } else {
                    k27Var = (k27) arrayList.get(i2);
                }
                boolean z2 = true;
                if (i != k27Var.d) {
                    k27Var.d = i;
                    z = true;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if ((i & 1) != 0) {
                    z = true;
                }
                k27Var.e = elapsedRealtime;
                i27 i27Var2 = k27Var.c;
                i27Var2.a();
                i27Var.a();
                if (!i27Var2.b.containsAll(i27Var.b)) {
                    i27 i27Var3 = k27Var.c;
                    ?? obj = new Object();
                    if (i27Var3 != null) {
                        i27Var3.a();
                        if (!i27Var3.b.isEmpty()) {
                            obj.a = new ArrayList(i27Var3.b);
                        }
                        obj.a(i27Var.c());
                        k27Var.c = obj.b();
                    } else {
                        ji6.l("selector must not be null");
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
            ji6.l("callback must not be null");
            return;
        }
        ji6.l("selector must not be null");
    }

    public final void h(j27 j27Var) {
        if (j27Var != null) {
            b();
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    if (((k27) arrayList.get(i)).b == j27Var) {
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
        ji6.l("callback must not be null");
    }
}
