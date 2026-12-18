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
public final class j87 {
    public static la5 c;
    public final Context a;
    public final ArrayList b = new ArrayList();

    static {
        Log.isLoggable("AxMediaRouter", 3);
    }

    public j87(Context context) {
        this.a = context;
    }

    public static void b() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        wzb.b("The media router service must only be accessed on the application's main thread.");
    }

    public static la5 c() {
        la5 la5Var = c;
        if (la5Var != null) {
            return la5Var;
        }
        wzb.b("getGlobalRouter cannot be called when sGlobal is null");
        return null;
    }

    public static j87 d(Context context) {
        if (context != null) {
            b();
            la5 la5Var = c;
            if (la5Var == null) {
                la5Var = new la5(context.getApplicationContext());
                c = la5Var;
            }
            ArrayList arrayList = la5Var.i;
            int size = arrayList.size();
            while (true) {
                size--;
                if (size >= 0) {
                    j87 j87Var = (j87) ((WeakReference) arrayList.get(size)).get();
                    if (j87Var == null) {
                        arrayList.remove(size);
                    } else if (j87Var.a == context) {
                        return j87Var;
                    }
                } else {
                    j87 j87Var2 = new j87(context);
                    arrayList.add(new WeakReference(j87Var2));
                    return j87Var2;
                }
            }
        } else {
            nn6.k("context must not be null");
            return null;
        }
    }

    public static MediaSessionCompat$Token e() {
        la5 la5Var = c;
        if (la5Var != null) {
            re3 re3Var = la5Var.C;
            if (re3Var != null) {
                p97 p97Var = (p97) re3Var.b;
                if (p97Var != null) {
                    return ((c97) p97Var.b).c;
                }
                return null;
            }
            p97 p97Var2 = la5Var.D;
            if (p97Var2 != null) {
                return ((c97) p97Var2.b).c;
            }
            return null;
        }
        return null;
    }

    public static h87 f() {
        b();
        return c().e();
    }

    public static boolean g() {
        Bundle bundle;
        if (c == null) {
            return false;
        }
        l87 l87Var = c().u;
        if (l87Var != null && (bundle = l87Var.e) != null && !bundle.getBoolean("androidx.mediarouter.media.MediaRouterParams.ENABLE_GROUP_VOLUME_UX", true)) {
            return false;
        }
        return true;
    }

    public static void i(l87 l87Var) {
        boolean z;
        b();
        la5 c2 = c();
        l87 l87Var2 = c2.u;
        ia5 ia5Var = c2.a;
        c2.u = l87Var;
        boolean f = c2.f();
        j67 j67Var = c2.r;
        if (f) {
            if (j67Var == null) {
                j67 j67Var2 = new j67(c2.h, new br4(c2, (byte) 4));
                c2.r = j67Var2;
                c2.a(j67Var2, true);
                c2.k();
                hk3 hk3Var = c2.c;
                ((Handler) hk3Var.d).post((zi7) hk3Var.h);
            }
            if (l87Var2 != null && l87Var2.d) {
                z = true;
            } else {
                z = false;
            }
            if (z != l87Var.d) {
                j67 j67Var3 = c2.r;
                j67Var3.h = c2.A;
                if (!j67Var3.b) {
                    j67Var3.b = true;
                    ((c1) j67Var3.e).sendEmptyMessage(2);
                }
            }
        } else if (j67Var != null) {
            g87 d = c2.d(j67Var);
            if (d != null) {
                b();
                j67Var.f = null;
                j67Var.h(null);
                c2.m(d, null);
                ia5Var.b(514, d);
                c2.l.remove(d);
            }
            c2.r = null;
            hk3 hk3Var2 = c2.c;
            ((Handler) hk3Var2.d).post((zi7) hk3Var2.h);
        }
        ia5Var.b(769, l87Var);
    }

    public static void j(int i) {
        if (i >= 0 && i <= 3) {
            b();
            la5 c2 = c();
            h87 c3 = c2.c();
            if (c2.e() != c3) {
                c2.i(c3, i);
                return;
            }
            return;
        }
        nn6.k("Unsupported reason to unselect route");
    }

    public final void a(b87 b87Var, c87 c87Var, int i) {
        d87 d87Var;
        if (b87Var != null) {
            if (c87Var != null) {
                b();
                ArrayList arrayList = this.b;
                int size = arrayList.size();
                boolean z = false;
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        if (((d87) arrayList.get(i2)).b == c87Var) {
                            break;
                        }
                        i2++;
                    } else {
                        i2 = -1;
                        break;
                    }
                }
                if (i2 < 0) {
                    d87Var = new d87(this, c87Var);
                    arrayList.add(d87Var);
                } else {
                    d87Var = (d87) arrayList.get(i2);
                }
                boolean z2 = true;
                if (i != d87Var.d) {
                    d87Var.d = i;
                    z = true;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if ((i & 1) != 0) {
                    z = true;
                }
                d87Var.e = elapsedRealtime;
                b87 b87Var2 = d87Var.c;
                b87Var2.a();
                b87Var.a();
                if (!b87Var2.b.containsAll(b87Var.b)) {
                    b87 b87Var3 = d87Var.c;
                    ?? obj = new Object();
                    if (b87Var3 != null) {
                        b87Var3.a();
                        if (!b87Var3.b.isEmpty()) {
                            obj.a = new ArrayList(b87Var3.b);
                        }
                        obj.k(b87Var.c());
                        d87Var.c = obj.m();
                    } else {
                        nn6.k("selector must not be null");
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
            nn6.k("callback must not be null");
            return;
        }
        nn6.k("selector must not be null");
    }

    public final void h(c87 c87Var) {
        if (c87Var != null) {
            b();
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    if (((d87) arrayList.get(i)).b == c87Var) {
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
        nn6.k("callback must not be null");
    }
}
