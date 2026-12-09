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
public final class d27 {
    public static e55 c;
    public final Context a;
    public final ArrayList b = new ArrayList();

    static {
        Log.isLoggable("AxMediaRouter", 3);
    }

    public d27(Context context) {
        this.a = context;
    }

    public static void b() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        bqb.d("The media router service must only be accessed on the application's main thread.");
    }

    public static e55 c() {
        e55 e55Var = c;
        if (e55Var != null) {
            return e55Var;
        }
        bqb.d("getGlobalRouter cannot be called when sGlobal is null");
        return null;
    }

    public static d27 d(Context context) {
        if (context != null) {
            b();
            e55 e55Var = c;
            if (e55Var == null) {
                e55Var = new e55(context.getApplicationContext());
                c = e55Var;
            }
            ArrayList arrayList = e55Var.i;
            int size = arrayList.size();
            while (true) {
                size--;
                if (size >= 0) {
                    d27 d27Var = (d27) ((WeakReference) arrayList.get(size)).get();
                    if (d27Var == null) {
                        arrayList.remove(size);
                    } else if (d27Var.a == context) {
                        return d27Var;
                    }
                } else {
                    d27 d27Var2 = new d27(context);
                    arrayList.add(new WeakReference(d27Var2));
                    return d27Var2;
                }
            }
        } else {
            jh6.j("context must not be null");
            return null;
        }
    }

    public static MediaSessionCompat$Token e() {
        e55 e55Var = c;
        if (e55Var != null) {
            xo3 xo3Var = e55Var.C;
            if (xo3Var != null) {
                j37 j37Var = (j37) xo3Var.b;
                if (j37Var != null) {
                    return ((w27) j37Var.b).c;
                }
                return null;
            }
            j37 j37Var2 = e55Var.D;
            if (j37Var2 != null) {
                return ((w27) j37Var2.b).c;
            }
            return null;
        }
        return null;
    }

    public static b27 f() {
        b();
        return c().e();
    }

    public static boolean g() {
        Bundle bundle;
        if (c == null) {
            return false;
        }
        f27 f27Var = c().u;
        if (f27Var != null && (bundle = f27Var.e) != null && !bundle.getBoolean("androidx.mediarouter.media.MediaRouterParams.ENABLE_GROUP_VOLUME_UX", true)) {
            return false;
        }
        return true;
    }

    public static void i(f27 f27Var) {
        boolean z;
        b();
        e55 c2 = c();
        f27 f27Var2 = c2.u;
        b55 b55Var = c2.a;
        c2.u = f27Var;
        boolean f = c2.f();
        d07 d07Var = c2.r;
        if (f) {
            if (d07Var == null) {
                d07 d07Var2 = new d07(c2.h, new tm4(c2, (byte) 5));
                c2.r = d07Var2;
                c2.a(d07Var2, true);
                c2.k();
                hh3 hh3Var = c2.c;
                ((Handler) hh3Var.d).post((va7) hh3Var.h);
            }
            if (f27Var2 != null && f27Var2.d) {
                z = true;
            } else {
                z = false;
            }
            if (z != f27Var.d) {
                d07 d07Var3 = c2.r;
                d07Var3.h = c2.A;
                if (!d07Var3.b) {
                    d07Var3.b = true;
                    ((d1) d07Var3.e).sendEmptyMessage(2);
                }
            }
        } else if (d07Var != null) {
            a27 d = c2.d(d07Var);
            if (d != null) {
                b();
                d07Var.f = null;
                d07Var.h(null);
                c2.m(d, null);
                b55Var.b(514, d);
                c2.l.remove(d);
            }
            c2.r = null;
            hh3 hh3Var2 = c2.c;
            ((Handler) hh3Var2.d).post((va7) hh3Var2.h);
        }
        b55Var.b(769, f27Var);
    }

    public static void j(int i) {
        if (i >= 0 && i <= 3) {
            b();
            e55 c2 = c();
            b27 c3 = c2.c();
            if (c2.e() != c3) {
                c2.i(c3, i);
                return;
            }
            return;
        }
        jh6.j("Unsupported reason to unselect route");
    }

    public final void a(v17 v17Var, w17 w17Var, int i) {
        x17 x17Var;
        if (v17Var != null) {
            if (w17Var != null) {
                b();
                ArrayList arrayList = this.b;
                int size = arrayList.size();
                boolean z = false;
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        if (((x17) arrayList.get(i2)).b == w17Var) {
                            break;
                        }
                        i2++;
                    } else {
                        i2 = -1;
                        break;
                    }
                }
                if (i2 < 0) {
                    x17Var = new x17(this, w17Var);
                    arrayList.add(x17Var);
                } else {
                    x17Var = (x17) arrayList.get(i2);
                }
                boolean z2 = true;
                if (i != x17Var.d) {
                    x17Var.d = i;
                    z = true;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if ((i & 1) != 0) {
                    z = true;
                }
                x17Var.e = elapsedRealtime;
                v17 v17Var2 = x17Var.c;
                v17Var2.a();
                v17Var.a();
                if (!v17Var2.b.containsAll(v17Var.b)) {
                    v17 v17Var3 = x17Var.c;
                    ?? obj = new Object();
                    if (v17Var3 != null) {
                        v17Var3.a();
                        if (!v17Var3.b.isEmpty()) {
                            obj.a = new ArrayList(v17Var3.b);
                        }
                        obj.a(v17Var.c());
                        x17Var.c = obj.b();
                    } else {
                        jh6.j("selector must not be null");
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
            jh6.j("callback must not be null");
            return;
        }
        jh6.j("selector must not be null");
    }

    public final void h(w17 w17Var) {
        if (w17Var != null) {
            b();
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    if (((x17) arrayList.get(i)).b == w17Var) {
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
        jh6.j("callback must not be null");
    }
}
