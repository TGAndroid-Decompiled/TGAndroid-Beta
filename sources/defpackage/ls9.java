package defpackage;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Process;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.Log;
import android.util.LongSparseArray;
import android.view.View;
import android.view.Window;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import j$.util.Objects;
import java.io.IOException;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.ui.ActionBar.e;
public final class ls9 implements oj, w67, nw0, e4a, kqa, gj7, g67, l0a, lu1, vc8, mj1, q99, SuccessContinuation, w6a, le6, aw7 {
    public static ls9 c;
    public static final ms9 d = new ms9(0, 0, 0, false, false);
    public static final Object e = new Object();
    public static volatile ls9 f;
    public final byte a;
    public Object b;

    public ls9(byte b) {
        this.a = b;
        switch (b) {
            case 10:
                this.b = new LongSparseArray();
                return;
            case 26:
                this.b = new c6b(oec.b);
                return;
            default:
                this.b = new aj2[wj.values().length];
                return;
        }
    }

    public static synchronized ls9 D() {
        ls9 ls9Var;
        synchronized (ls9.class) {
            ls9Var = c;
            if (ls9Var == null) {
                ls9Var = new ls9((byte) 0, false);
                c = ls9Var;
            }
        }
        return ls9Var;
    }

    public static ls9 F(Context context) {
        ls9 ls9Var;
        synchronized (e) {
            if (f == null) {
                Context applicationContext = context.getApplicationContext();
                ls9 ls9Var2 = new ls9((byte) 1, false);
                em4 em4Var = new em4((byte) 10, false);
                em4Var.b = applicationContext;
                em4Var.c = applicationContext.getContentResolver();
                ls9Var2.b = em4Var;
                f = ls9Var2;
            }
            ls9Var = f;
        }
        return ls9Var;
    }

    @Override
    public final View A() {
        return (ztc) this.b;
    }

    @Override
    public final void B() {
        try {
            Intent intent = new Intent();
            intent.setType("video/*");
            intent.setAction("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.sizeLimit", 2097152000L);
            Intent intent2 = new Intent("android.intent.action.PICK");
            intent2.setType("image/*");
            Intent createChooser = Intent.createChooser(intent2, null);
            createChooser.putExtra("android.intent.extra.INITIAL_INTENTS", new Intent[]{intent});
            ((bw1) this.b).startActivityForResult(createChooser, 1);
        } catch (Exception e2) {
            ve4.g(e2, true);
        }
    }

    @Override
    public final boolean B0(int i, View view) {
        return false;
    }

    @Override
    public final boolean C(d67 d67Var) {
        switch (this.a) {
            case 3:
                b9 b9Var = (b9) this.b;
                if (d67Var != b9Var.c) {
                    h67 h67Var = ((wjb) d67Var).A;
                    w67 w67Var = b9Var.e;
                    if (w67Var != null) {
                        return w67Var.C(d67Var);
                    }
                }
                return false;
            default:
                Window.Callback callback = ((np) this.b).f.getCallback();
                if (callback != null) {
                    callback.onMenuOpened(108, d67Var);
                    return true;
                }
                return true;
        }
    }

    public final StringBuilder E() {
        y1 y1Var = (y1) this.b;
        if (y1Var instanceof a38) {
            StringBuilder sb = ((a38) y1Var).b.b;
            if (sb.length() != 0) {
                return sb;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void E0(Object obj) {
        f76 f76Var = (f76) obj;
        rh3 rh3Var = (rh3) this.b;
        if (f76Var != null && rh3Var.s0) {
            el4.g(rh3Var, " did not return a View from onCreateView() or this was called before onCreateView().", "Fragment ");
        }
    }

    public final boolean G(o27 o27Var) {
        em4 em4Var = (em4) this.b;
        r27 r27Var = o27Var.a;
        em4Var.getClass();
        int i = r27Var.c;
        String str = r27Var.a;
        try {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 != 23 || !str.equals("android.media.session.MediaController")) {
                ApplicationInfo applicationInfo = ((Context) em4Var.b).getPackageManager().getApplicationInfo(str, 0);
                if (applicationInfo != null) {
                    if (i2 < 28) {
                        i = applicationInfo.uid;
                    }
                    if (i != 1000 && i != Process.myUid() && !em4Var.s(r27Var, "android.permission.STATUS_BAR_SERVICE") && !em4Var.s(r27Var, "android.permission.MEDIA_CONTENT_CONTROL")) {
                        String string = Settings.Secure.getString((ContentResolver) em4Var.c, "enabled_notification_listeners");
                        if (string != null) {
                            for (String str2 : string.split(":")) {
                                ComponentName unflattenFromString = ComponentName.unflattenFromString(str2);
                                if (unflattenFromString != null && unflattenFromString.getPackageName().equals(str)) {
                                    return true;
                                }
                            }
                        }
                    } else {
                        return true;
                    }
                }
                return false;
            }
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            bmd.b("MediaSessionManager", "Package " + str + " doesn't exist");
            return false;
        }
    }

    public final void H(long j, long j2, long j3, Object obj) {
        LongSparseArray longSparseArray = (LongSparseArray) this.b;
        LongSparseArray longSparseArray2 = (LongSparseArray) longSparseArray.get(j);
        if (longSparseArray2 == null) {
            longSparseArray2 = new LongSparseArray();
            longSparseArray.put(j, longSparseArray2);
        }
        LongSparseArray longSparseArray3 = (LongSparseArray) longSparseArray2.get(j2);
        if (longSparseArray3 == null) {
            longSparseArray3 = new LongSparseArray();
            longSparseArray2.put(j2, longSparseArray3);
        }
        longSparseArray3.get(j3);
        longSparseArray3.put(j3, obj);
    }

    public final Object I(long j, long j2, long j3) {
        LongSparseArray longSparseArray;
        LongSparseArray longSparseArray2 = (LongSparseArray) ((LongSparseArray) this.b).get(j);
        if (longSparseArray2 == null || (longSparseArray = (LongSparseArray) longSparseArray2.get(j2)) == null) {
            return null;
        }
        Object obj = longSparseArray.get(j3);
        longSparseArray.remove(j3);
        return obj;
    }

    public final void J(defpackage.a6b r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ls9.J(a6b):void");
    }

    @Override
    public final void R0(oe6 oe6Var, long j, long j2, int i) {
        i38 i38Var = (i38) oe6Var;
        h83 h83Var = (h83) this.b;
        ie6 ie6Var = new ie6(i38Var.a, i38Var.b, j);
        if (i != 0) {
            u7b u7bVar = i38Var.d;
            ie6Var.d = u7bVar.c;
            ie6Var.e = u7bVar.d;
            ie6Var.f = j2;
            ie6Var.g = u7bVar.b;
        }
        h83Var.r.v(new je6(ie6Var), i38Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    @Override
    public final void c(int i, boolean z) {
        uh1 uh1Var = ((sh1) this.b).f;
        uh1Var.E = i;
        uh1Var.d(true);
    }

    @Override
    public final me6 c2(oe6 oe6Var, long j, long j2, IOException iOException, int i) {
        int size;
        int i2;
        me6 me6Var;
        xf6 xf6Var;
        i38 i38Var = (i38) oe6Var;
        h83 h83Var = (h83) this.b;
        ie6 ie6Var = new ie6(i38Var.a, i38Var.b, j);
        u7b u7bVar = i38Var.d;
        ie6Var.d = u7bVar.c;
        ie6Var.e = u7bVar.d;
        ie6Var.f = j2;
        ie6Var.g = u7bVar.b;
        je6 je6Var = new je6(ie6Var);
        ld ldVar = new ld(iOException, i, (byte) 8);
        synchronized (h83Var.u) {
            size = h83Var.B.size();
            hs5 listIterator = h83Var.B.listIterator(0);
            i2 = 0;
            while (listIterator.hasNext()) {
                Long l = (Long) h83Var.A.get(((xf6) listIterator.next()).b);
                if (l != null && l.longValue() > j) {
                    i2++;
                }
            }
        }
        ge6 ge6Var = new ge6(false, size, i2, 1, 0);
        h83Var.n.getClass();
        he6 u3 = rdf.u3(ge6Var, ldVar);
        if (u3 != null && u3.a == 1) {
            Uri uri = i38Var.b.a;
            synchronized (h83Var.u) {
                hs5 listIterator2 = h83Var.B.listIterator(0);
                while (true) {
                    if (listIterator2.hasNext()) {
                        xf6Var = (xf6) listIterator2.next();
                        if (uri.equals(xf6Var.a)) {
                            break;
                        }
                    } else {
                        xf6Var = null;
                        break;
                    }
                }
                if (xf6Var != null) {
                    h83Var.A.put(xf6Var.b, Long.valueOf(u3.b + j));
                }
            }
            if (xf6Var != null) {
                h83Var.I.postDelayed(h83Var.w, 0L);
                h83Var.r.s(je6Var, i38Var.c, iOException, true);
                h83Var.n.getClass();
                return o17.y;
            }
        }
        h83Var.n.getClass();
        long w3 = rdf.w3(ldVar);
        if (w3 == -9223372036854775807L) {
            me6Var = o17.E;
        } else {
            me6Var = new me6(0, w3);
        }
        boolean a = me6Var.a();
        h83Var.r.s(je6Var, i38Var.c, iOException, !a);
        if (!a) {
            h83Var.n.getClass();
        }
        return me6Var;
    }

    @Override
    public final float d0() {
        return z00.d(9.66f, ch0.h(((x71) this.b).Q), 0);
    }

    @Override
    public final void f(d67 d67Var, boolean z) {
        switch (this.a) {
            case 3:
                if (d67Var instanceof wjb) {
                    ((wjb) d67Var).z.k().c(false);
                }
                w67 w67Var = ((b9) this.b).e;
                if (w67Var != null) {
                    w67Var.f(d67Var, z);
                    return;
                }
                return;
            default:
                ((np) this.b).g(d67Var);
                return;
        }
    }

    @Override
    public final void f0(oe6 oe6Var, long j, long j2) {
        int size;
        long j3;
        i38 i38Var = (i38) oe6Var;
        h83 h83Var = (h83) this.b;
        ie6 ie6Var = new ie6(i38Var.a, i38Var.b, j);
        u7b u7bVar = i38Var.d;
        ie6Var.d = u7bVar.c;
        ie6Var.e = u7bVar.d;
        ie6Var.f = j2;
        ie6Var.g = u7bVar.b;
        je6 je6Var = new je6(ie6Var);
        h83Var.n.getClass();
        h83Var.r.p(je6Var, i38Var.c);
        y73 y73Var = (y73) i38Var.f;
        y73 y73Var2 = h83Var.J;
        if (y73Var2 == null) {
            size = 0;
        } else {
            size = y73Var2.l.size();
        }
        long j4 = y73Var.b(0).b;
        int i = 0;
        while (i < size && h83Var.J.b(i).b < j4) {
            i++;
        }
        if (y73Var.d) {
            if (size - i > y73Var.l.size()) {
                bmd.f("DashMediaSource", "Loaded out of sync manifest");
            } else {
                long j5 = h83Var.P;
                j3 = -9223372036854775807L;
                if (j5 != -9223372036854775807L && y73Var.h * 1000 <= j5) {
                    bmd.f("DashMediaSource", "Loaded stale dynamic manifest: " + y73Var.h + ", " + h83Var.P);
                } else {
                    h83Var.O = 0;
                }
            }
            int i2 = h83Var.O;
            h83Var.O = i2 + 1;
            if (i2 < h83Var.n.v3(i38Var.c)) {
                h83Var.I.postDelayed(h83Var.w, Math.min((h83Var.O - 1) * 1000, 5000));
                return;
            }
            h83Var.H = new IOException();
            return;
        }
        j3 = -9223372036854775807L;
        h83Var.J = y73Var;
        h83Var.K &= y73Var.d;
        h83Var.L = j - j2;
        h83Var.M = j;
        h83Var.Q += i;
        Uri uri = i38Var.b.a;
        synchronized (h83Var.u) {
            hs5 listIterator = h83Var.B.listIterator(0);
            while (true) {
                if (!listIterator.hasNext()) {
                    break;
                } else if (uri.equals(((xf6) listIterator.next()).a)) {
                    if (!y73Var.m.isEmpty()) {
                        h83Var.B = y73Var.m;
                    } else {
                        h83Var.B = js5.u(new xf6(a3e.a(i38Var.d.c)));
                    }
                }
            }
        }
        y73 y73Var3 = h83Var.J;
        if (y73Var3.d && h83Var.N == j3) {
            w23 w23Var = y73Var3.i;
            if (w23Var != null) {
                String str = w23Var.b;
                if (!Objects.equals(str, "urn:mpeg:dash:utc:direct:2014") && !Objects.equals(str, "urn:mpeg:dash:utc:direct:2012")) {
                    if (!Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2014") && !Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2012")) {
                        if (!Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2014") && !Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2012")) {
                            if (!Objects.equals(str, "urn:mpeg:dash:utc:ntp:2014") && !Objects.equals(str, "urn:mpeg:dash:utc:ntp:2012")) {
                                h83Var.y(new IOException("Unsupported UTC timing scheme"));
                                return;
                            } else {
                                h83Var.w();
                                return;
                            }
                        }
                        h83Var.A(w23Var, new mpf((byte) 16));
                        return;
                    }
                    h83Var.A(w23Var, new Object());
                    return;
                }
                try {
                    h83Var.N = hic.W(w23Var.c) - h83Var.M;
                    h83Var.z(true);
                    return;
                } catch (g38 e2) {
                    h83Var.y(e2);
                    return;
                }
            }
            h83Var.w();
            return;
        }
        h83Var.z(true);
    }

    @Override
    public final void g(d67 d67Var, h67 h67Var) {
        ((fe1) this.b).f.removeCallbacksAndMessages(d67Var);
    }

    @Override
    public final CharSequence getContentDescription() {
        f30 f30Var = (f30) this.b;
        return pf6.a0("AccDescrPlayerDuration", null, 2131754801, pf6.G(f30Var.s2 / 60, "Minutes", new Object[0]) + ' ' + pf6.G(f30Var.s2 % 60, "Seconds", new Object[0]), pf6.G(f30Var.t2 / 60, "Minutes", new Object[0]) + ' ' + pf6.G(f30Var.t2 % 60, "Seconds", new Object[0]));
    }

    @Override
    public final void h(String str) {
        ((bw1) ((yn0) this.b).c).sa(str, false);
    }

    @Override
    public final int h0() {
        return ((x71) this.b).R;
    }

    @Override
    public final void i(boolean z) {
        j91 j91Var = (j91) this.b;
        j91Var.finishFragment();
        if (j91.h0(j91Var) != null && j91.i0(j91Var).getFragmentStack().size() >= 2) {
            e eVar = (e) j91.k0(j91Var).getFragmentStack().get(j91.j0(j91Var).getFragmentStack().size() - 2);
            if (eVar instanceof bw1) {
                ((bw1) eVar).k6(j91Var.Q, j91Var.R + 86400, z);
                return;
            }
            return;
        }
        bw1 bw1Var = j91Var.O;
        if (bw1Var != null) {
            bw1Var.k6(j91Var.Q, j91Var.R + 86400, z);
        }
    }

    @Override
    public final int i0() {
        return 0;
    }

    @Override
    public final void k(View view, fa9 fa9Var, boolean z, boolean z2) {
        mf2 mf2Var = (mf2) this.b;
        mf2Var.a.wb(null, mf2Var.e, mf2Var.b, view, 0.0f, 0.0f, fa9Var, false, z, z2, false);
        ol.d3(new be2(this, (byte) 2));
    }

    @Override
    public final boolean l() {
        return true;
    }

    @Override
    public final boolean m() {
        return false;
    }

    @Override
    public final void n(boolean z, float f2) {
        if (z) {
            MediaController.y().j0(MediaController.y().v0, f2);
        }
        t87 t87Var = MediaController.y().v0;
        if (t87Var != null && t87Var.I3()) {
            ((f30) this.b).R0(t87Var, false);
        }
    }

    @Override
    public final void o(d67 d67Var, h67 h67Var) {
        fe1 fe1Var = (fe1) this.b;
        Handler handler = fe1Var.f;
        ee1 ee1Var = null;
        handler.removeCallbacksAndMessages(null);
        ArrayList arrayList = fe1Var.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                if (d67Var == ((ee1) arrayList.get(i)).b) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i == -1) {
            return;
        }
        int i2 = i + 1;
        if (i2 < arrayList.size()) {
            ee1Var = (ee1) arrayList.get(i2);
        }
        handler.postAtTime(new de1(this, ee1Var, h67Var, d67Var), d67Var, SystemClock.uptimeMillis() + 200);
    }

    public final LongSparseArray q(long j, long j2) {
        LongSparseArray longSparseArray = (LongSparseArray) ((LongSparseArray) this.b).get(j);
        if (longSparseArray == null) {
            return null;
        }
        return (LongSparseArray) longSparseArray.get(j2);
    }

    public final a6b s() {
        Object objectVolatile = qx.a.getObjectVolatile((c6b) this.b, c6b.e);
        if (objectVolatile == dnd.a) {
            objectVolatile = null;
        }
        return (a6b) objectVolatile;
    }

    @Override
    public final void t(boolean z) {
        cn0 cn0Var = ((x71) this.b).U;
        if (cn0Var != null && cn0Var.f != z) {
            cn0Var.a(z, true);
        }
    }

    @Override
    public final Task then(Object obj) {
        uga ugaVar = (uga) obj;
        aj2 aj2Var = (aj2) this.b;
        if (ugaVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings at app startup. Cannot send cached reports", null);
            return Tasks.forResult(null);
        }
        u03 u03Var = (u03) aj2Var.c;
        p03 p03Var = u03.r;
        u03Var.h();
        u03Var.m.h((e23) u03Var.e.b, null);
        u03Var.q.trySetResult(null);
        return Tasks.forResult(null);
    }

    @Override
    public final boolean u() {
        return false;
    }

    @Override
    public final void v(boolean z) {
        ((ztc) this.b).setEditPillHidden(z);
    }

    @Override
    public final void w(oe6 oe6Var, long j, long j2, boolean z) {
        ((h83) this.b).x((i38) oe6Var, j, j2);
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        switch (this.a) {
            case 2:
                b1 b1Var = (b1) this.b;
                b1Var.h1(i, i2, z);
                b1Var.dismiss();
                return;
            case 8:
                ol.e3(new ge(this, i, (byte) 6), 50L);
                return;
            default:
                j92 j92Var = (j92) this.b;
                j92Var.W(z, i, i2, 0L, false);
                ta7 ta7Var = j92Var.l0;
                if (ta7Var != null) {
                    ta7Var.g();
                    j92Var.l0 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void z(RectF rectF) {
        ((ztc) this.b).l(rectF);
    }

    @Override
    public final void e() {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void x() {
    }

    @Override
    public final void a(float f2) {
    }

    @Override
    public final void d(ArrayList arrayList) {
    }

    @Override
    public final void j(int i) {
    }

    @Override
    public final void b(boolean z, boolean z2) {
    }

    public ls9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public ls9(vo5 vo5Var) {
        this.a = (byte) 9;
        v2f.h(vo5Var);
        this.b = vo5Var;
    }

    public ls9(byte b, boolean z) {
        this.a = b;
    }

    @Override
    public final void p(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
