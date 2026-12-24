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
public final class v97 {
    public static vb5 c;
    public final Context a;
    public final ArrayList b = new ArrayList();

    static {
        Log.isLoggable("AxMediaRouter", 3);
    }

    public v97(Context context) {
        this.a = context;
    }

    public static void b() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        w5c.h("The media router service must only be accessed on the application's main thread.");
    }

    public static vb5 c() {
        vb5 vb5Var = c;
        if (vb5Var != null) {
            return vb5Var;
        }
        w5c.h("getGlobalRouter cannot be called when sGlobal is null");
        return null;
    }

    public static v97 d(Context context) {
        if (context != null) {
            b();
            vb5 vb5Var = c;
            if (vb5Var == null) {
                vb5Var = new vb5(context.getApplicationContext());
                c = vb5Var;
            }
            ArrayList arrayList = vb5Var.i;
            int size = arrayList.size();
            while (true) {
                size--;
                if (size >= 0) {
                    v97 v97Var = (v97) ((WeakReference) arrayList.get(size)).get();
                    if (v97Var == null) {
                        arrayList.remove(size);
                    } else if (v97Var.a == context) {
                        return v97Var;
                    }
                } else {
                    v97 v97Var2 = new v97(context);
                    arrayList.add(new WeakReference(v97Var2));
                    return v97Var2;
                }
            }
        } else {
            wo6.j("context must not be null");
            return null;
        }
    }

    public static MediaSessionCompat$Token e() {
        vb5 vb5Var = c;
        if (vb5Var != null) {
            b73 b73Var = vb5Var.C;
            if (b73Var != null) {
                bb7 bb7Var = (bb7) b73Var.b;
                if (bb7Var != null) {
                    return ((oa7) bb7Var.b).c;
                }
                return null;
            }
            bb7 bb7Var2 = vb5Var.D;
            if (bb7Var2 != null) {
                return ((oa7) bb7Var2.b).c;
            }
            return null;
        }
        return null;
    }

    public static t97 f() {
        b();
        return c().e();
    }

    public static boolean g() {
        Bundle bundle;
        if (c == null) {
            return false;
        }
        x97 x97Var = c().u;
        if (x97Var != null && (bundle = x97Var.e) != null && !bundle.getBoolean("androidx.mediarouter.media.MediaRouterParams.ENABLE_GROUP_VOLUME_UX", true)) {
            return false;
        }
        return true;
    }

    public static void i(x97 x97Var) {
        boolean z;
        b();
        vb5 c2 = c();
        x97 x97Var2 = c2.u;
        sb5 sb5Var = c2.a;
        c2.u = x97Var;
        boolean f = c2.f();
        v77 v77Var = c2.r;
        if (f) {
            if (v77Var == null) {
                v77 v77Var2 = new v77(c2.h, new up4(c2, (byte) 6));
                c2.r = v77Var2;
                c2.a(v77Var2, true);
                c2.k();
                ml3 ml3Var = c2.c;
                ((Handler) ml3Var.d).post((kk7) ml3Var.h);
            }
            if (x97Var2 != null && x97Var2.d) {
                z = true;
            } else {
                z = false;
            }
            if (z != x97Var.d) {
                v77 v77Var3 = c2.r;
                v77Var3.h = c2.A;
                if (!v77Var3.b) {
                    v77Var3.b = true;
                    ((c1) v77Var3.e).sendEmptyMessage(2);
                }
            }
        } else if (v77Var != null) {
            s97 d = c2.d(v77Var);
            if (d != null) {
                b();
                v77Var.f = null;
                v77Var.h(null);
                c2.m(d, null);
                sb5Var.b(514, d);
                c2.l.remove(d);
            }
            c2.r = null;
            ml3 ml3Var2 = c2.c;
            ((Handler) ml3Var2.d).post((kk7) ml3Var2.h);
        }
        sb5Var.b(769, x97Var);
    }

    public static void j(int i) {
        if (i >= 0 && i <= 3) {
            b();
            vb5 c2 = c();
            t97 c3 = c2.c();
            if (c2.e() != c3) {
                c2.i(c3, i);
                return;
            }
            return;
        }
        wo6.j("Unsupported reason to unselect route");
    }

    public final void a(n97 n97Var, o97 o97Var, int i) {
        p97 p97Var;
        if (n97Var != null) {
            if (o97Var != null) {
                b();
                ArrayList arrayList = this.b;
                int size = arrayList.size();
                boolean z = false;
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        if (((p97) arrayList.get(i2)).b == o97Var) {
                            break;
                        }
                        i2++;
                    } else {
                        i2 = -1;
                        break;
                    }
                }
                if (i2 < 0) {
                    p97Var = new p97(this, o97Var);
                    arrayList.add(p97Var);
                } else {
                    p97Var = (p97) arrayList.get(i2);
                }
                boolean z2 = true;
                if (i != p97Var.d) {
                    p97Var.d = i;
                    z = true;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if ((i & 1) != 0) {
                    z = true;
                }
                p97Var.e = elapsedRealtime;
                n97 n97Var2 = p97Var.c;
                n97Var2.a();
                n97Var.a();
                if (!n97Var2.b.containsAll(n97Var.b)) {
                    n97 n97Var3 = p97Var.c;
                    ?? obj = new Object();
                    if (n97Var3 != null) {
                        n97Var3.a();
                        if (!n97Var3.b.isEmpty()) {
                            obj.a = new ArrayList(n97Var3.b);
                        }
                        obj.f(n97Var.c());
                        p97Var.c = obj.g();
                    } else {
                        wo6.j("selector must not be null");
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
            wo6.j("callback must not be null");
            return;
        }
        wo6.j("selector must not be null");
    }

    public final void h(o97 o97Var) {
        if (o97Var != null) {
            b();
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    if (((p97) arrayList.get(i)).b == o97Var) {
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
        wo6.j("callback must not be null");
    }
}
