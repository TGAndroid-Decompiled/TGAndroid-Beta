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
public final class p27 {
    public static w55 c;
    public final Context a;
    public final ArrayList b = new ArrayList();

    static {
        Log.isLoggable("AxMediaRouter", 3);
    }

    public p27(Context context) {
        this.a = context;
    }

    public static void b() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        trb.b("The media router service must only be accessed on the application's main thread.");
    }

    public static w55 c() {
        w55 w55Var = c;
        if (w55Var != null) {
            return w55Var;
        }
        trb.b("getGlobalRouter cannot be called when sGlobal is null");
        return null;
    }

    public static p27 d(Context context) {
        if (context != null) {
            b();
            w55 w55Var = c;
            if (w55Var == null) {
                w55Var = new w55(context.getApplicationContext());
                c = w55Var;
            }
            ArrayList arrayList = w55Var.i;
            int size = arrayList.size();
            while (true) {
                size--;
                if (size >= 0) {
                    p27 p27Var = (p27) ((WeakReference) arrayList.get(size)).get();
                    if (p27Var == null) {
                        arrayList.remove(size);
                    } else if (p27Var.a == context) {
                        return p27Var;
                    }
                } else {
                    p27 p27Var2 = new p27(context);
                    arrayList.add(new WeakReference(p27Var2));
                    return p27Var2;
                }
            }
        } else {
            hi6.j("context must not be null");
            return null;
        }
    }

    public static MediaSessionCompat$Token e() {
        w55 w55Var = c;
        if (w55Var != null) {
            lp3 lp3Var = w55Var.C;
            if (lp3Var != null) {
                w37 w37Var = (w37) lp3Var.b;
                if (w37Var != null) {
                    return ((j37) w37Var.b).c;
                }
                return null;
            }
            w37 w37Var2 = w55Var.D;
            if (w37Var2 != null) {
                return ((j37) w37Var2.b).c;
            }
            return null;
        }
        return null;
    }

    public static n27 f() {
        b();
        return c().e();
    }

    public static boolean g() {
        Bundle bundle;
        if (c == null) {
            return false;
        }
        r27 r27Var = c().u;
        if (r27Var != null && (bundle = r27Var.e) != null && !bundle.getBoolean("androidx.mediarouter.media.MediaRouterParams.ENABLE_GROUP_VOLUME_UX", true)) {
            return false;
        }
        return true;
    }

    public static void i(r27 r27Var) {
        boolean z;
        b();
        w55 c2 = c();
        r27 r27Var2 = c2.u;
        t55 t55Var = c2.a;
        c2.u = r27Var;
        boolean f = c2.f();
        q07 q07Var = c2.r;
        if (f) {
            if (q07Var == null) {
                q07 q07Var2 = new q07(c2.h, new pd3(c2, (byte) 11));
                c2.r = q07Var2;
                c2.a(q07Var2, true);
                c2.k();
                sh3 sh3Var = c2.c;
                ((Handler) sh3Var.d).post((hd7) sh3Var.h);
            }
            if (r27Var2 != null && r27Var2.d) {
                z = true;
            } else {
                z = false;
            }
            if (z != r27Var.d) {
                q07 q07Var3 = c2.r;
                q07Var3.h = c2.A;
                if (!q07Var3.b) {
                    q07Var3.b = true;
                    ((d1) q07Var3.e).sendEmptyMessage(2);
                }
            }
        } else if (q07Var != null) {
            m27 d = c2.d(q07Var);
            if (d != null) {
                b();
                q07Var.f = null;
                q07Var.h(null);
                c2.m(d, null);
                t55Var.b(514, d);
                c2.l.remove(d);
            }
            c2.r = null;
            sh3 sh3Var2 = c2.c;
            ((Handler) sh3Var2.d).post((hd7) sh3Var2.h);
        }
        t55Var.b(769, r27Var);
    }

    public static void j(int i) {
        if (i >= 0 && i <= 3) {
            b();
            w55 c2 = c();
            n27 c3 = c2.c();
            if (c2.e() != c3) {
                c2.i(c3, i);
                return;
            }
            return;
        }
        hi6.j("Unsupported reason to unselect route");
    }

    public final void a(h27 h27Var, i27 i27Var, int i) {
        j27 j27Var;
        if (h27Var != null) {
            if (i27Var != null) {
                b();
                ArrayList arrayList = this.b;
                int size = arrayList.size();
                boolean z = false;
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        if (((j27) arrayList.get(i2)).b == i27Var) {
                            break;
                        }
                        i2++;
                    } else {
                        i2 = -1;
                        break;
                    }
                }
                if (i2 < 0) {
                    j27Var = new j27(this, i27Var);
                    arrayList.add(j27Var);
                } else {
                    j27Var = (j27) arrayList.get(i2);
                }
                boolean z2 = true;
                if (i != j27Var.d) {
                    j27Var.d = i;
                    z = true;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if ((i & 1) != 0) {
                    z = true;
                }
                j27Var.e = elapsedRealtime;
                h27 h27Var2 = j27Var.c;
                h27Var2.a();
                h27Var.a();
                if (!h27Var2.b.containsAll(h27Var.b)) {
                    h27 h27Var3 = j27Var.c;
                    ?? obj = new Object();
                    if (h27Var3 != null) {
                        h27Var3.a();
                        if (!h27Var3.b.isEmpty()) {
                            obj.a = new ArrayList(h27Var3.b);
                        }
                        obj.a(h27Var.c());
                        j27Var.c = obj.b();
                    } else {
                        hi6.j("selector must not be null");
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
            hi6.j("callback must not be null");
            return;
        }
        hi6.j("selector must not be null");
    }

    public final void h(i27 i27Var) {
        if (i27Var != null) {
            b();
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    if (((j27) arrayList.get(i)).b == i27Var) {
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
        hi6.j("callback must not be null");
    }
}
