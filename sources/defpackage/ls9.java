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
public final class ls9 implements pj, x67, ow0, e4a, kqa, gj7, h67, l0a, mu1, vc8, nj1, r99, SuccessContinuation, w6a, me6, aw7 {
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
                this.b = new bj2[xj.values().length];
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
            ((cw1) this.b).startActivityForResult(createChooser, 1);
        } catch (Exception e2) {
            ve4.g(e2, true);
        }
    }

    @Override
    public final boolean B0(int i, View view) {
        return false;
    }

    @Override
    public final boolean C(e67 e67Var) {
        switch (this.a) {
            case 3:
                b9 b9Var = (b9) this.b;
                if (e67Var != b9Var.c) {
                    i67 i67Var = ((wjb) e67Var).A;
                    x67 x67Var = b9Var.e;
                    if (x67Var != null) {
                        return x67Var.C(e67Var);
                    }
                }
                return false;
            default:
                Window.Callback callback = ((op) this.b).f.getCallback();
                if (callback != null) {
                    callback.onMenuOpened(108, e67Var);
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
        g76 g76Var = (g76) obj;
        sh3 sh3Var = (sh3) this.b;
        if (g76Var != null && sh3Var.s0) {
            el4.g(sh3Var, " did not return a View from onCreateView() or this was called before onCreateView().", "Fragment ");
        }
    }

    public final boolean G(p27 p27Var) {
        em4 em4Var = (em4) this.b;
        s27 s27Var = p27Var.a;
        em4Var.getClass();
        int i = s27Var.c;
        String str = s27Var.a;
        try {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 != 23 || !str.equals("android.media.session.MediaController")) {
                ApplicationInfo applicationInfo = ((Context) em4Var.b).getPackageManager().getApplicationInfo(str, 0);
                if (applicationInfo != null) {
                    if (i2 < 28) {
                        i = applicationInfo.uid;
                    }
                    if (i != 1000 && i != Process.myUid() && !em4Var.s(s27Var, "android.permission.STATUS_BAR_SERVICE") && !em4Var.s(s27Var, "android.permission.MEDIA_CONTENT_CONTROL")) {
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
            amd.b("MediaSessionManager", "Package " + str + " doesn't exist");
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
    public final void R0(pe6 pe6Var, long j, long j2, int i) {
        i38 i38Var = (i38) pe6Var;
        i83 i83Var = (i83) this.b;
        je6 je6Var = new je6(i38Var.a, i38Var.b, j);
        if (i != 0) {
            u7b u7bVar = i38Var.d;
            je6Var.d = u7bVar.c;
            je6Var.e = u7bVar.d;
            je6Var.f = j2;
            je6Var.g = u7bVar.b;
        }
        i83Var.r.v(new ke6(je6Var), i38Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    @Override
    public final void c(int i, boolean z) {
        vh1 vh1Var = ((th1) this.b).f;
        vh1Var.E = i;
        vh1Var.d(true);
    }

    @Override
    public final ne6 c2(pe6 pe6Var, long j, long j2, IOException iOException, int i) {
        int size;
        int i2;
        ne6 ne6Var;
        yf6 yf6Var;
        i38 i38Var = (i38) pe6Var;
        i83 i83Var = (i83) this.b;
        je6 je6Var = new je6(i38Var.a, i38Var.b, j);
        u7b u7bVar = i38Var.d;
        je6Var.d = u7bVar.c;
        je6Var.e = u7bVar.d;
        je6Var.f = j2;
        je6Var.g = u7bVar.b;
        ke6 ke6Var = new ke6(je6Var);
        md mdVar = new md(iOException, i, (byte) 8);
        synchronized (i83Var.u) {
            size = i83Var.B.size();
            is5 listIterator = i83Var.B.listIterator(0);
            i2 = 0;
            while (listIterator.hasNext()) {
                Long l = (Long) i83Var.A.get(((yf6) listIterator.next()).b);
                if (l != null && l.longValue() > j) {
                    i2++;
                }
            }
        }
        he6 he6Var = new he6(false, size, i2, 1, 0);
        i83Var.n.getClass();
        ie6 u3 = qdf.u3(he6Var, mdVar);
        if (u3 != null && u3.a == 1) {
            Uri uri = i38Var.b.a;
            synchronized (i83Var.u) {
                is5 listIterator2 = i83Var.B.listIterator(0);
                while (true) {
                    if (listIterator2.hasNext()) {
                        yf6Var = (yf6) listIterator2.next();
                        if (uri.equals(yf6Var.a)) {
                            break;
                        }
                    } else {
                        yf6Var = null;
                        break;
                    }
                }
                if (yf6Var != null) {
                    i83Var.A.put(yf6Var.b, Long.valueOf(u3.b + j));
                }
            }
            if (yf6Var != null) {
                i83Var.I.postDelayed(i83Var.w, 0L);
                i83Var.r.s(ke6Var, i38Var.c, iOException, true);
                i83Var.n.getClass();
                return p17.y;
            }
        }
        i83Var.n.getClass();
        long w3 = qdf.w3(mdVar);
        if (w3 == -9223372036854775807L) {
            ne6Var = p17.E;
        } else {
            ne6Var = new ne6(0, w3);
        }
        boolean a = ne6Var.a();
        i83Var.r.s(ke6Var, i38Var.c, iOException, !a);
        if (!a) {
            i83Var.n.getClass();
        }
        return ne6Var;
    }

    @Override
    public final float d0() {
        return a10.d(9.66f, dh0.h(((y71) this.b).Q), 0);
    }

    @Override
    public final void f(e67 e67Var, boolean z) {
        switch (this.a) {
            case 3:
                if (e67Var instanceof wjb) {
                    ((wjb) e67Var).z.k().c(false);
                }
                x67 x67Var = ((b9) this.b).e;
                if (x67Var != null) {
                    x67Var.f(e67Var, z);
                    return;
                }
                return;
            default:
                ((op) this.b).g(e67Var);
                return;
        }
    }

    @Override
    public final void f0(pe6 pe6Var, long j, long j2) {
        int size;
        long j3;
        i38 i38Var = (i38) pe6Var;
        i83 i83Var = (i83) this.b;
        je6 je6Var = new je6(i38Var.a, i38Var.b, j);
        u7b u7bVar = i38Var.d;
        je6Var.d = u7bVar.c;
        je6Var.e = u7bVar.d;
        je6Var.f = j2;
        je6Var.g = u7bVar.b;
        ke6 ke6Var = new ke6(je6Var);
        i83Var.n.getClass();
        i83Var.r.p(ke6Var, i38Var.c);
        z73 z73Var = (z73) i38Var.f;
        z73 z73Var2 = i83Var.J;
        if (z73Var2 == null) {
            size = 0;
        } else {
            size = z73Var2.l.size();
        }
        long j4 = z73Var.b(0).b;
        int i = 0;
        while (i < size && i83Var.J.b(i).b < j4) {
            i++;
        }
        if (z73Var.d) {
            if (size - i > z73Var.l.size()) {
                amd.f("DashMediaSource", "Loaded out of sync manifest");
            } else {
                long j5 = i83Var.P;
                j3 = -9223372036854775807L;
                if (j5 != -9223372036854775807L && z73Var.h * 1000 <= j5) {
                    amd.f("DashMediaSource", "Loaded stale dynamic manifest: " + z73Var.h + ", " + i83Var.P);
                } else {
                    i83Var.O = 0;
                }
            }
            int i2 = i83Var.O;
            i83Var.O = i2 + 1;
            if (i2 < i83Var.n.v3(i38Var.c)) {
                i83Var.I.postDelayed(i83Var.w, Math.min((i83Var.O - 1) * 1000, 5000));
                return;
            }
            i83Var.H = new IOException();
            return;
        }
        j3 = -9223372036854775807L;
        i83Var.J = z73Var;
        i83Var.K &= z73Var.d;
        i83Var.L = j - j2;
        i83Var.M = j;
        i83Var.Q += i;
        Uri uri = i38Var.b.a;
        synchronized (i83Var.u) {
            is5 listIterator = i83Var.B.listIterator(0);
            while (true) {
                if (!listIterator.hasNext()) {
                    break;
                } else if (uri.equals(((yf6) listIterator.next()).a)) {
                    if (!z73Var.m.isEmpty()) {
                        i83Var.B = z73Var.m;
                    } else {
                        i83Var.B = ks5.u(new yf6(z2e.a(i38Var.d.c)));
                    }
                }
            }
        }
        z73 z73Var3 = i83Var.J;
        if (z73Var3.d && i83Var.N == j3) {
            x23 x23Var = z73Var3.i;
            if (x23Var != null) {
                String str = x23Var.b;
                if (!Objects.equals(str, "urn:mpeg:dash:utc:direct:2014") && !Objects.equals(str, "urn:mpeg:dash:utc:direct:2012")) {
                    if (!Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2014") && !Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2012")) {
                        if (!Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2014") && !Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2012")) {
                            if (!Objects.equals(str, "urn:mpeg:dash:utc:ntp:2014") && !Objects.equals(str, "urn:mpeg:dash:utc:ntp:2012")) {
                                i83Var.y(new IOException("Unsupported UTC timing scheme"));
                                return;
                            } else {
                                i83Var.w();
                                return;
                            }
                        }
                        i83Var.A(x23Var, new lpf((byte) 16));
                        return;
                    }
                    i83Var.A(x23Var, new Object());
                    return;
                }
                try {
                    i83Var.N = hic.W(x23Var.c) - i83Var.M;
                    i83Var.z(true);
                    return;
                } catch (g38 e2) {
                    i83Var.y(e2);
                    return;
                }
            }
            i83Var.w();
            return;
        }
        i83Var.z(true);
    }

    @Override
    public final void g(e67 e67Var, i67 i67Var) {
        ((ge1) this.b).f.removeCallbacksAndMessages(e67Var);
    }

    @Override
    public final CharSequence getContentDescription() {
        g30 g30Var = (g30) this.b;
        return qf6.a0("AccDescrPlayerDuration", null, 2131754801, qf6.G(g30Var.s2 / 60, "Minutes", new Object[0]) + ' ' + qf6.G(g30Var.s2 % 60, "Seconds", new Object[0]), qf6.G(g30Var.t2 / 60, "Minutes", new Object[0]) + ' ' + qf6.G(g30Var.t2 % 60, "Seconds", new Object[0]));
    }

    @Override
    public final void h(String str) {
        ((cw1) ((zn0) this.b).c).sa(str, false);
    }

    @Override
    public final int h0() {
        return ((y71) this.b).R;
    }

    @Override
    public final void i(boolean z) {
        k91 k91Var = (k91) this.b;
        k91Var.finishFragment();
        if (k91.h0(k91Var) != null && k91.i0(k91Var).getFragmentStack().size() >= 2) {
            e eVar = (e) k91.k0(k91Var).getFragmentStack().get(k91.j0(k91Var).getFragmentStack().size() - 2);
            if (eVar instanceof cw1) {
                ((cw1) eVar).k6(k91Var.Q, k91Var.R + 86400, z);
                return;
            }
            return;
        }
        cw1 cw1Var = k91Var.O;
        if (cw1Var != null) {
            cw1Var.k6(k91Var.Q, k91Var.R + 86400, z);
        }
    }

    @Override
    public final int i0() {
        return 0;
    }

    @Override
    public final void k(View view, ga9 ga9Var, boolean z, boolean z2) {
        nf2 nf2Var = (nf2) this.b;
        nf2Var.a.wb(null, nf2Var.e, nf2Var.b, view, 0.0f, 0.0f, ga9Var, false, z, z2, false);
        pl.e3(new ce2(this, (byte) 2));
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
            MediaController.z().k0(MediaController.z().v0, f2);
        }
        u87 u87Var = MediaController.z().v0;
        if (u87Var != null && u87Var.J3()) {
            ((g30) this.b).R0(u87Var, false);
        }
    }

    @Override
    public final void o(e67 e67Var, i67 i67Var) {
        ge1 ge1Var = (ge1) this.b;
        Handler handler = ge1Var.f;
        fe1 fe1Var = null;
        handler.removeCallbacksAndMessages(null);
        ArrayList arrayList = ge1Var.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                if (e67Var == ((fe1) arrayList.get(i)).b) {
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
            fe1Var = (fe1) arrayList.get(i2);
        }
        handler.postAtTime(new ee1(this, fe1Var, i67Var, e67Var), e67Var, SystemClock.uptimeMillis() + 200);
    }

    public final LongSparseArray q(long j, long j2) {
        LongSparseArray longSparseArray = (LongSparseArray) ((LongSparseArray) this.b).get(j);
        if (longSparseArray == null) {
            return null;
        }
        return (LongSparseArray) longSparseArray.get(j2);
    }

    public final a6b s() {
        Object objectVolatile = rx.a.getObjectVolatile((c6b) this.b, c6b.e);
        if (objectVolatile == cnd.a) {
            objectVolatile = null;
        }
        return (a6b) objectVolatile;
    }

    @Override
    public final void t(boolean z) {
        dn0 dn0Var = ((y71) this.b).U;
        if (dn0Var != null && dn0Var.f != z) {
            dn0Var.a(z, true);
        }
    }

    @Override
    public final Task then(Object obj) {
        uga ugaVar = (uga) obj;
        bj2 bj2Var = (bj2) this.b;
        if (ugaVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings at app startup. Cannot send cached reports", null);
            return Tasks.forResult(null);
        }
        v03 v03Var = (v03) bj2Var.c;
        q03 q03Var = v03.r;
        v03Var.h();
        v03Var.m.h((f23) v03Var.e.b, null);
        v03Var.q.trySetResult(null);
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
    public final void w(pe6 pe6Var, long j, long j2, boolean z) {
        ((i83) this.b).x((i38) pe6Var, j, j2);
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
                pl.f3(new he(this, i, (byte) 6), 50L);
                return;
            default:
                k92 k92Var = (k92) this.b;
                k92Var.W(z, i, i2, 0L, false);
                ua7 ua7Var = k92Var.l0;
                if (ua7Var != null) {
                    ua7Var.g();
                    k92Var.l0 = null;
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

    public ls9(wo5 wo5Var) {
        this.a = (byte) 9;
        u2f.h(wo5Var);
        this.b = wo5Var;
    }

    public ls9(byte b, boolean z) {
        this.a = b;
    }

    @Override
    public final void p(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
