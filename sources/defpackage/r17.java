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
public final class r17 {
    public static e55 c;
    public final Context a;
    public final ArrayList b = new ArrayList();

    static {
        Log.isLoggable("AxMediaRouter", 3);
    }

    public r17(Context context) {
        this.a = context;
    }

    public static void b() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        xpb.d("The media router service must only be accessed on the application's main thread.");
    }

    public static e55 c() {
        e55 e55Var = c;
        if (e55Var != null) {
            return e55Var;
        }
        xpb.d("getGlobalRouter cannot be called when sGlobal is null");
        return null;
    }

    public static r17 d(Context context) {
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
                    r17 r17Var = (r17) ((WeakReference) arrayList.get(size)).get();
                    if (r17Var == null) {
                        arrayList.remove(size);
                    } else if (r17Var.a == context) {
                        return r17Var;
                    }
                } else {
                    r17 r17Var2 = new r17(context);
                    arrayList.add(new WeakReference(r17Var2));
                    return r17Var2;
                }
            }
        } else {
            ih6.i("context must not be null");
            return null;
        }
    }

    public static MediaSessionCompat$Token e() {
        e55 e55Var = c;
        if (e55Var != null) {
            wo3 wo3Var = e55Var.C;
            if (wo3Var != null) {
                x27 x27Var = (x27) wo3Var.b;
                if (x27Var != null) {
                    return ((k27) x27Var.b).c;
                }
                return null;
            }
            x27 x27Var2 = e55Var.D;
            if (x27Var2 != null) {
                return ((k27) x27Var2.b).c;
            }
            return null;
        }
        return null;
    }

    public static p17 f() {
        b();
        return c().e();
    }

    public static boolean g() {
        Bundle bundle;
        if (c == null) {
            return false;
        }
        t17 t17Var = c().u;
        if (t17Var != null && (bundle = t17Var.e) != null && !bundle.getBoolean("androidx.mediarouter.media.MediaRouterParams.ENABLE_GROUP_VOLUME_UX", true)) {
            return false;
        }
        return true;
    }

    public static void i(t17 t17Var) {
        boolean z;
        b();
        e55 c2 = c();
        t17 t17Var2 = c2.u;
        b55 b55Var = c2.a;
        c2.u = t17Var;
        boolean f = c2.f();
        rz6 rz6Var = c2.r;
        if (f) {
            if (rz6Var == null) {
                rz6 rz6Var2 = new rz6(c2.h, new w64(c2, (byte) 8));
                c2.r = rz6Var2;
                c2.a(rz6Var2, true);
                c2.k();
                gh3 gh3Var = c2.c;
                ((Handler) gh3Var.d).post((ic7) gh3Var.h);
            }
            if (t17Var2 != null && t17Var2.d) {
                z = true;
            } else {
                z = false;
            }
            if (z != t17Var.d) {
                rz6 rz6Var3 = c2.r;
                rz6Var3.h = c2.A;
                if (!rz6Var3.b) {
                    rz6Var3.b = true;
                    ((d1) rz6Var3.e).sendEmptyMessage(2);
                }
            }
        } else if (rz6Var != null) {
            o17 d = c2.d(rz6Var);
            if (d != null) {
                b();
                rz6Var.f = null;
                rz6Var.h(null);
                c2.m(d, null);
                b55Var.b(514, d);
                c2.l.remove(d);
            }
            c2.r = null;
            gh3 gh3Var2 = c2.c;
            ((Handler) gh3Var2.d).post((ic7) gh3Var2.h);
        }
        b55Var.b(769, t17Var);
    }

    public static void j(int i) {
        if (i >= 0 && i <= 3) {
            b();
            e55 c2 = c();
            p17 c3 = c2.c();
            if (c2.e() != c3) {
                c2.i(c3, i);
                return;
            }
            return;
        }
        ih6.i("Unsupported reason to unselect route");
    }

    public final void a(j17 j17Var, k17 k17Var, int i) {
        l17 l17Var;
        if (j17Var != null) {
            if (k17Var != null) {
                b();
                ArrayList arrayList = this.b;
                int size = arrayList.size();
                boolean z = false;
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        if (((l17) arrayList.get(i2)).b == k17Var) {
                            break;
                        }
                        i2++;
                    } else {
                        i2 = -1;
                        break;
                    }
                }
                if (i2 < 0) {
                    l17Var = new l17(this, k17Var);
                    arrayList.add(l17Var);
                } else {
                    l17Var = (l17) arrayList.get(i2);
                }
                boolean z2 = true;
                if (i != l17Var.d) {
                    l17Var.d = i;
                    z = true;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if ((i & 1) != 0) {
                    z = true;
                }
                l17Var.e = elapsedRealtime;
                j17 j17Var2 = l17Var.c;
                j17Var2.a();
                j17Var.a();
                if (!j17Var2.b.containsAll(j17Var.b)) {
                    j17 j17Var3 = l17Var.c;
                    ?? obj = new Object();
                    if (j17Var3 != null) {
                        j17Var3.a();
                        if (!j17Var3.b.isEmpty()) {
                            obj.a = new ArrayList(j17Var3.b);
                        }
                        obj.a(j17Var.c());
                        l17Var.c = obj.b();
                    } else {
                        ih6.i("selector must not be null");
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
            ih6.i("callback must not be null");
            return;
        }
        ih6.i("selector must not be null");
    }

    public final void h(k17 k17Var) {
        if (k17Var != null) {
            b();
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    if (((l17) arrayList.get(i)).b == k17Var) {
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
        ih6.i("callback must not be null");
    }
}
