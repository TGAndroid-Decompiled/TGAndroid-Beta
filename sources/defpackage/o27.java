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
public final class o27 {
    public static v55 c;
    public final Context a;
    public final ArrayList b = new ArrayList();

    static {
        Log.isLoggable("AxMediaRouter", 3);
    }

    public o27(Context context) {
        this.a = context;
    }

    public static void b() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        prb.b("The media router service must only be accessed on the application's main thread.");
    }

    public static v55 c() {
        v55 v55Var = c;
        if (v55Var != null) {
            return v55Var;
        }
        prb.b("getGlobalRouter cannot be called when sGlobal is null");
        return null;
    }

    public static o27 d(Context context) {
        if (context != null) {
            b();
            v55 v55Var = c;
            if (v55Var == null) {
                v55Var = new v55(context.getApplicationContext());
                c = v55Var;
            }
            ArrayList arrayList = v55Var.i;
            int size = arrayList.size();
            while (true) {
                size--;
                if (size >= 0) {
                    o27 o27Var = (o27) ((WeakReference) arrayList.get(size)).get();
                    if (o27Var == null) {
                        arrayList.remove(size);
                    } else if (o27Var.a == context) {
                        return o27Var;
                    }
                } else {
                    o27 o27Var2 = new o27(context);
                    arrayList.add(new WeakReference(o27Var2));
                    return o27Var2;
                }
            }
        } else {
            gi6.j("context must not be null");
            return null;
        }
    }

    public static MediaSessionCompat$Token e() {
        v55 v55Var = c;
        if (v55Var != null) {
            lp3 lp3Var = v55Var.C;
            if (lp3Var != null) {
                v37 v37Var = (v37) lp3Var.b;
                if (v37Var != null) {
                    return ((i37) v37Var.b).c;
                }
                return null;
            }
            v37 v37Var2 = v55Var.D;
            if (v37Var2 != null) {
                return ((i37) v37Var2.b).c;
            }
            return null;
        }
        return null;
    }

    public static m27 f() {
        b();
        return c().e();
    }

    public static boolean g() {
        Bundle bundle;
        if (c == null) {
            return false;
        }
        q27 q27Var = c().u;
        if (q27Var != null && (bundle = q27Var.e) != null && !bundle.getBoolean("androidx.mediarouter.media.MediaRouterParams.ENABLE_GROUP_VOLUME_UX", true)) {
            return false;
        }
        return true;
    }

    public static void i(q27 q27Var) {
        boolean z;
        b();
        v55 c2 = c();
        q27 q27Var2 = c2.u;
        s55 s55Var = c2.a;
        c2.u = q27Var;
        boolean f = c2.f();
        p07 p07Var = c2.r;
        if (f) {
            if (p07Var == null) {
                p07 p07Var2 = new p07(c2.h, new pd3(c2, (byte) 11));
                c2.r = p07Var2;
                c2.a(p07Var2, true);
                c2.k();
                sh3 sh3Var = c2.c;
                ((Handler) sh3Var.d).post((gd7) sh3Var.h);
            }
            if (q27Var2 != null && q27Var2.d) {
                z = true;
            } else {
                z = false;
            }
            if (z != q27Var.d) {
                p07 p07Var3 = c2.r;
                p07Var3.h = c2.A;
                if (!p07Var3.b) {
                    p07Var3.b = true;
                    ((d1) p07Var3.e).sendEmptyMessage(2);
                }
            }
        } else if (p07Var != null) {
            l27 d = c2.d(p07Var);
            if (d != null) {
                b();
                p07Var.f = null;
                p07Var.h(null);
                c2.m(d, null);
                s55Var.b(514, d);
                c2.l.remove(d);
            }
            c2.r = null;
            sh3 sh3Var2 = c2.c;
            ((Handler) sh3Var2.d).post((gd7) sh3Var2.h);
        }
        s55Var.b(769, q27Var);
    }

    public static void j(int i) {
        if (i >= 0 && i <= 3) {
            b();
            v55 c2 = c();
            m27 c3 = c2.c();
            if (c2.e() != c3) {
                c2.i(c3, i);
                return;
            }
            return;
        }
        gi6.j("Unsupported reason to unselect route");
    }

    public final void a(g27 g27Var, h27 h27Var, int i) {
        i27 i27Var;
        if (g27Var != null) {
            if (h27Var != null) {
                b();
                ArrayList arrayList = this.b;
                int size = arrayList.size();
                boolean z = false;
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        if (((i27) arrayList.get(i2)).b == h27Var) {
                            break;
                        }
                        i2++;
                    } else {
                        i2 = -1;
                        break;
                    }
                }
                if (i2 < 0) {
                    i27Var = new i27(this, h27Var);
                    arrayList.add(i27Var);
                } else {
                    i27Var = (i27) arrayList.get(i2);
                }
                boolean z2 = true;
                if (i != i27Var.d) {
                    i27Var.d = i;
                    z = true;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if ((i & 1) != 0) {
                    z = true;
                }
                i27Var.e = elapsedRealtime;
                g27 g27Var2 = i27Var.c;
                g27Var2.a();
                g27Var.a();
                if (!g27Var2.b.containsAll(g27Var.b)) {
                    g27 g27Var3 = i27Var.c;
                    ?? obj = new Object();
                    if (g27Var3 != null) {
                        g27Var3.a();
                        if (!g27Var3.b.isEmpty()) {
                            obj.a = new ArrayList(g27Var3.b);
                        }
                        obj.a(g27Var.c());
                        i27Var.c = obj.b();
                    } else {
                        gi6.j("selector must not be null");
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
            gi6.j("callback must not be null");
            return;
        }
        gi6.j("selector must not be null");
    }

    public final void h(h27 h27Var) {
        if (h27Var != null) {
            b();
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    if (((i27) arrayList.get(i)).b == h27Var) {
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
        gi6.j("callback must not be null");
    }
}
