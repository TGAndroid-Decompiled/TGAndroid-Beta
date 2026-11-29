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
public final class iy6 {
    public static t15 c;
    public final Context a;
    public final ArrayList b = new ArrayList();

    static {
        Log.isLoggable("AxMediaRouter", 3);
    }

    public iy6(Context context) {
        this.a = context;
    }

    public static void b() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        okb.g("The media router service must only be accessed on the application's main thread.");
    }

    public static t15 c() {
        t15 t15Var = c;
        if (t15Var != null) {
            return t15Var;
        }
        okb.g("getGlobalRouter cannot be called when sGlobal is null");
        return null;
    }

    public static iy6 d(Context context) {
        if (context != null) {
            b();
            t15 t15Var = c;
            if (t15Var == null) {
                t15Var = new t15(context.getApplicationContext());
                c = t15Var;
            }
            ArrayList arrayList = t15Var.i;
            int size = arrayList.size();
            while (true) {
                size--;
                if (size >= 0) {
                    iy6 iy6Var = (iy6) ((WeakReference) arrayList.get(size)).get();
                    if (iy6Var == null) {
                        arrayList.remove(size);
                    } else if (iy6Var.a == context) {
                        return iy6Var;
                    }
                } else {
                    iy6 iy6Var2 = new iy6(context);
                    arrayList.add(new WeakReference(iy6Var2));
                    return iy6Var2;
                }
            }
        } else {
            no5.i("context must not be null");
            return null;
        }
    }

    public static MediaSessionCompat$Token e() {
        t15 t15Var = c;
        if (t15Var != null) {
            wn3 wn3Var = t15Var.C;
            if (wn3Var != null) {
                oz6 oz6Var = (oz6) wn3Var.b;
                if (oz6Var != null) {
                    return ((bz6) oz6Var.b).c;
                }
                return null;
            }
            oz6 oz6Var2 = t15Var.D;
            if (oz6Var2 != null) {
                return ((bz6) oz6Var2.b).c;
            }
            return null;
        }
        return null;
    }

    public static gy6 f() {
        b();
        return c().e();
    }

    public static boolean g() {
        Bundle bundle;
        if (c == null) {
            return false;
        }
        ky6 ky6Var = c().u;
        if (ky6Var != null && (bundle = ky6Var.e) != null && !bundle.getBoolean("androidx.mediarouter.media.MediaRouterParams.ENABLE_GROUP_VOLUME_UX", true)) {
            return false;
        }
        return true;
    }

    public static void i(ky6 ky6Var) {
        boolean z;
        b();
        t15 c2 = c();
        ky6 ky6Var2 = c2.u;
        q15 q15Var = c2.a;
        c2.u = ky6Var;
        boolean f = c2.f();
        iw6 iw6Var = c2.r;
        if (f) {
            if (iw6Var == null) {
                iw6 iw6Var2 = new iw6(c2.h, new dj4(c2, (byte) 4));
                c2.r = iw6Var2;
                c2.a(iw6Var2, true);
                c2.k();
                gg3 gg3Var = c2.c;
                ((Handler) gg3Var.d).post((pk7) gg3Var.h);
            }
            if (ky6Var2 != null && ky6Var2.d) {
                z = true;
            } else {
                z = false;
            }
            if (z != ky6Var.d) {
                iw6 iw6Var3 = c2.r;
                iw6Var3.h = c2.A;
                if (!iw6Var3.b) {
                    iw6Var3.b = true;
                    ((d1) iw6Var3.e).sendEmptyMessage(2);
                }
            }
        } else if (iw6Var != null) {
            fy6 d = c2.d(iw6Var);
            if (d != null) {
                b();
                iw6Var.f = null;
                iw6Var.h(null);
                c2.m(d, null);
                q15Var.b(514, d);
                c2.l.remove(d);
            }
            c2.r = null;
            gg3 gg3Var2 = c2.c;
            ((Handler) gg3Var2.d).post((pk7) gg3Var2.h);
        }
        q15Var.b(769, ky6Var);
    }

    public static void j(int i) {
        if (i >= 0 && i <= 3) {
            b();
            t15 c2 = c();
            gy6 c3 = c2.c();
            if (c2.e() != c3) {
                c2.i(c3, i);
                return;
            }
            return;
        }
        no5.i("Unsupported reason to unselect route");
    }

    public final void a(ay6 ay6Var, by6 by6Var, int i) {
        cy6 cy6Var;
        if (ay6Var != null) {
            if (by6Var != null) {
                b();
                ArrayList arrayList = this.b;
                int size = arrayList.size();
                boolean z = false;
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        if (((cy6) arrayList.get(i2)).b == by6Var) {
                            break;
                        }
                        i2++;
                    } else {
                        i2 = -1;
                        break;
                    }
                }
                if (i2 < 0) {
                    cy6Var = new cy6(this, by6Var);
                    arrayList.add(cy6Var);
                } else {
                    cy6Var = (cy6) arrayList.get(i2);
                }
                boolean z2 = true;
                if (i != cy6Var.d) {
                    cy6Var.d = i;
                    z = true;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if ((i & 1) != 0) {
                    z = true;
                }
                cy6Var.e = elapsedRealtime;
                ay6 ay6Var2 = cy6Var.c;
                ay6Var2.a();
                ay6Var.a();
                if (!ay6Var2.b.containsAll(ay6Var.b)) {
                    ay6 ay6Var3 = cy6Var.c;
                    ?? obj = new Object();
                    if (ay6Var3 != null) {
                        ay6Var3.a();
                        if (!ay6Var3.b.isEmpty()) {
                            obj.a = new ArrayList(ay6Var3.b);
                        }
                        obj.a(ay6Var.c());
                        cy6Var.c = obj.b();
                    } else {
                        no5.i("selector must not be null");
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
            no5.i("callback must not be null");
            return;
        }
        no5.i("selector must not be null");
    }

    public final void h(by6 by6Var) {
        if (by6Var != null) {
            b();
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    if (((cy6) arrayList.get(i)).b == by6Var) {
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
        no5.i("callback must not be null");
    }
}
