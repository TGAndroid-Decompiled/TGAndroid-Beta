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
public final class i07 {
    public static l35 c;
    public final Context a;
    public final ArrayList b = new ArrayList();

    static {
        Log.isLoggable("AxMediaRouter", 3);
    }

    public i07(Context context) {
        this.a = context;
    }

    public static void b() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        knb.g("The media router service must only be accessed on the application's main thread.");
    }

    public static l35 c() {
        l35 l35Var = c;
        if (l35Var != null) {
            return l35Var;
        }
        knb.g("getGlobalRouter cannot be called when sGlobal is null");
        return null;
    }

    public static i07 d(Context context) {
        if (context != null) {
            b();
            l35 l35Var = c;
            if (l35Var == null) {
                l35Var = new l35(context.getApplicationContext());
                c = l35Var;
            }
            ArrayList arrayList = l35Var.i;
            int size = arrayList.size();
            while (true) {
                size--;
                if (size >= 0) {
                    i07 i07Var = (i07) ((WeakReference) arrayList.get(size)).get();
                    if (i07Var == null) {
                        arrayList.remove(size);
                    } else if (i07Var.a == context) {
                        return i07Var;
                    }
                } else {
                    i07 i07Var2 = new i07(context);
                    arrayList.add(new WeakReference(i07Var2));
                    return i07Var2;
                }
            }
        } else {
            pf6.i("context must not be null");
            return null;
        }
    }

    public static MediaSessionCompat$Token e() {
        l35 l35Var = c;
        if (l35Var != null) {
            oo3 oo3Var = l35Var.C;
            if (oo3Var != null) {
                p17 p17Var = (p17) oo3Var.b;
                if (p17Var != null) {
                    return ((c17) p17Var.b).c;
                }
                return null;
            }
            p17 p17Var2 = l35Var.D;
            if (p17Var2 != null) {
                return ((c17) p17Var2.b).c;
            }
            return null;
        }
        return null;
    }

    public static g07 f() {
        b();
        return c().e();
    }

    public static boolean g() {
        Bundle bundle;
        if (c == null) {
            return false;
        }
        k07 k07Var = c().u;
        if (k07Var != null && (bundle = k07Var.e) != null && !bundle.getBoolean("androidx.mediarouter.media.MediaRouterParams.ENABLE_GROUP_VOLUME_UX", true)) {
            return false;
        }
        return true;
    }

    public static void i(k07 k07Var) {
        boolean z;
        b();
        l35 c2 = c();
        k07 k07Var2 = c2.u;
        i35 i35Var = c2.a;
        c2.u = k07Var;
        boolean f = c2.f();
        iy6 iy6Var = c2.r;
        if (f) {
            if (iy6Var == null) {
                iy6 iy6Var2 = new iy6(c2.h, new oz3(c2, (byte) 8));
                c2.r = iy6Var2;
                c2.a(iy6Var2, true);
                c2.k();
                xg3 xg3Var = c2.c;
                ((Handler) xg3Var.d).post((a97) xg3Var.h);
            }
            if (k07Var2 != null && k07Var2.d) {
                z = true;
            } else {
                z = false;
            }
            if (z != k07Var.d) {
                iy6 iy6Var3 = c2.r;
                iy6Var3.h = c2.A;
                if (!iy6Var3.b) {
                    iy6Var3.b = true;
                    ((d1) iy6Var3.e).sendEmptyMessage(2);
                }
            }
        } else if (iy6Var != null) {
            f07 d = c2.d(iy6Var);
            if (d != null) {
                b();
                iy6Var.f = null;
                iy6Var.h(null);
                c2.m(d, null);
                i35Var.b(514, d);
                c2.l.remove(d);
            }
            c2.r = null;
            xg3 xg3Var2 = c2.c;
            ((Handler) xg3Var2.d).post((a97) xg3Var2.h);
        }
        i35Var.b(769, k07Var);
    }

    public static void j(int i) {
        if (i >= 0 && i <= 3) {
            b();
            l35 c2 = c();
            g07 c3 = c2.c();
            if (c2.e() != c3) {
                c2.i(c3, i);
                return;
            }
            return;
        }
        pf6.i("Unsupported reason to unselect route");
    }

    public final void a(a07 a07Var, b07 b07Var, int i) {
        c07 c07Var;
        if (a07Var != null) {
            if (b07Var != null) {
                b();
                ArrayList arrayList = this.b;
                int size = arrayList.size();
                boolean z = false;
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        if (((c07) arrayList.get(i2)).b == b07Var) {
                            break;
                        }
                        i2++;
                    } else {
                        i2 = -1;
                        break;
                    }
                }
                if (i2 < 0) {
                    c07Var = new c07(this, b07Var);
                    arrayList.add(c07Var);
                } else {
                    c07Var = (c07) arrayList.get(i2);
                }
                boolean z2 = true;
                if (i != c07Var.d) {
                    c07Var.d = i;
                    z = true;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if ((i & 1) != 0) {
                    z = true;
                }
                c07Var.e = elapsedRealtime;
                a07 a07Var2 = c07Var.c;
                a07Var2.a();
                a07Var.a();
                if (!a07Var2.b.containsAll(a07Var.b)) {
                    a07 a07Var3 = c07Var.c;
                    ?? obj = new Object();
                    if (a07Var3 != null) {
                        a07Var3.a();
                        if (!a07Var3.b.isEmpty()) {
                            obj.a = new ArrayList(a07Var3.b);
                        }
                        obj.a(a07Var.c());
                        c07Var.c = obj.b();
                    } else {
                        pf6.i("selector must not be null");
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
            pf6.i("callback must not be null");
            return;
        }
        pf6.i("selector must not be null");
    }

    public final void h(b07 b07Var) {
        if (b07Var != null) {
            b();
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    if (((c07) arrayList.get(i)).b == b07Var) {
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
        pf6.i("callback must not be null");
    }
}
