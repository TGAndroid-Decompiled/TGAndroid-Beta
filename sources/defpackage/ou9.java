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
import androidx.car.app.model.CarIcon;
import androidx.core.graphics.drawable.IconCompat;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import j$.util.Objects;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import org.telegram.messenger.MediaController;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ou9 implements ak, f87, yw0, k6a, iy7, ssa, qk7, p77, p2a, ru1, gf8, uj1, dc9, SuccessContinuation, c9a, fg6 {
    public static ou9 c;
    public static final pu9 d = new pu9(0, 0, 0, false, false);
    public static final ou9 e = new ou9(new int[]{1, 2}, (byte) 1);
    public static final Object f = new Object();
    public static volatile ou9 h;
    public final byte a;
    public Object b;

    public ou9(byte b) {
        this.a = b;
        switch (b) {
            case 10:
                this.b = new CopyOnWriteArrayList();
                return;
            case 13:
                this.b = new LongSparseArray();
                return;
            case 29:
                this.b = new q8b(sgc.b);
                return;
            default:
                this.b = new jj2[ik.values().length];
                return;
        }
    }

    public static synchronized ou9 B() {
        ou9 ou9Var;
        synchronized (ou9.class) {
            ou9Var = c;
            if (ou9Var == null) {
                ou9Var = new ou9((byte) 0, false);
                c = ou9Var;
            }
        }
        return ou9Var;
    }

    public static ou9 D(Context context) {
        ou9 ou9Var;
        synchronized (f) {
            if (h == null) {
                Context applicationContext = context.getApplicationContext();
                ou9 ou9Var2 = new ou9((byte) 2, false);
                bq4 bq4Var = new bq4((byte) 9);
                bq4Var.b = applicationContext;
                bq4Var.c = applicationContext.getContentResolver();
                ou9Var2.b = bq4Var;
                h = ou9Var2;
            }
            ou9Var = h;
        }
        return ou9Var;
    }

    public final o8b A() {
        Object objectVolatile = ay.a.getObjectVolatile((q8b) this.b, q8b.e);
        if (objectVolatile == jpd.a) {
            objectVolatile = null;
        }
        return (o8b) objectVolatile;
    }

    @Override
    public final View C() {
        return (gwc) this.b;
    }

    public final boolean E(x37 x37Var) {
        bq4 bq4Var = (bq4) this.b;
        a47 a47Var = x37Var.a;
        bq4Var.getClass();
        int i = a47Var.c;
        String str = a47Var.a;
        try {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 != 23 || !str.equals("android.media.session.MediaController")) {
                ApplicationInfo applicationInfo = ((Context) bq4Var.b).getPackageManager().getApplicationInfo(str, 0);
                if (applicationInfo != null) {
                    if (i2 < 28) {
                        i = applicationInfo.uid;
                    }
                    if (i != 1000 && i != Process.myUid() && !bq4Var.B(a47Var, "android.permission.STATUS_BAR_SERVICE") && !bq4Var.B(a47Var, "android.permission.MEDIA_CONTENT_CONTROL")) {
                        String string = Settings.Secure.getString((ContentResolver) bq4Var.c, "enabled_notification_listeners");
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
            hod.b("MediaSessionManager", "Package " + str + " doesn't exist");
            return false;
        }
    }

    @Override
    public final void F() {
        try {
            Intent intent = new Intent();
            intent.setType("video/*");
            intent.setAction("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.sizeLimit", 2097152000L);
            Intent intent2 = new Intent("android.intent.action.PICK");
            intent2.setType("image/*");
            Intent createChooser = Intent.createChooser(intent2, null);
            createChooser.putExtra("android.intent.extra.INITIAL_INTENTS", new Intent[]{intent});
            ((hw1) this.b).startActivityForResult(createChooser, 1);
        } catch (Exception e2) {
            lf4.g(e2, true);
        }
    }

    public final void G(long j, long j2, long j3, Object obj) {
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

    public final Object H(long j, long j2, long j3) {
        LongSparseArray longSparseArray;
        LongSparseArray longSparseArray2 = (LongSparseArray) ((LongSparseArray) this.b).get(j);
        if (longSparseArray2 == null || (longSparseArray = (LongSparseArray) longSparseArray2.get(j2)) == null) {
            return null;
        }
        Object obj = longSparseArray.get(j3);
        longSparseArray.remove(j3);
        return obj;
    }

    public final void I(defpackage.o8b r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ou9.I(o8b):void");
    }

    public final void J(CarIcon carIcon) {
        if (carIcon != null && carIcon.getType() == 1) {
            IconCompat icon = carIcon.getIcon();
            if (icon != null) {
                int i = icon.i();
                for (int i2 : (int[]) this.b) {
                    if (i == i2) {
                        if (i == 4 && !"content".equalsIgnoreCase(icon.j().getScheme())) {
                            ih6.h(icon, "Unsupported URI scheme for: ");
                            return;
                        }
                        return;
                    }
                }
                ih6.i(gp9.k(i, "Custom icon type is not allowed: "));
                return;
            }
            xpb.d("Custom icon does not have a backing IconCompat");
        }
    }

    @Override
    public final void J0(ig6 ig6Var, long j, long j2, int i) {
        t58 t58Var = (t58) ig6Var;
        p83 p83Var = (p83) this.b;
        cg6 cg6Var = new cg6(t58Var.a, t58Var.b, j);
        if (i != 0) {
            hab habVar = t58Var.d;
            cg6Var.d = habVar.c;
            cg6Var.e = habVar.d;
            cg6Var.f = j2;
            cg6Var.g = habVar.b;
        }
        p83Var.r.u(new dg6(cg6Var), t58Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    @Override
    public final boolean K(m77 m77Var) {
        switch (this.a) {
            case 4:
                d9 d9Var = (d9) this.b;
                if (m77Var != d9Var.c) {
                    q77 q77Var = ((imb) m77Var).A;
                    f87 f87Var = d9Var.e;
                    if (f87Var != null) {
                        return f87Var.K(m77Var);
                    }
                }
                return false;
            default:
                Window.Callback callback = ((aq) this.b).f.getCallback();
                if (callback != null) {
                    callback.onMenuOpened(108, m77Var);
                    return true;
                }
                return true;
        }
    }

    @Override
    public final boolean L0(int i, View view) {
        return false;
    }

    @Override
    public final void W(Object obj) {
        lk0 lk0Var = (lk0) this.b;
        if (((Boolean) obj).booleanValue()) {
            if (lk0Var.S()) {
                lk0Var.X(lk0Var.q(2131689614));
            }
            wk0 wk0Var = lk0Var.m0;
            if (!wk0Var.l) {
                Log.w("BiometricFragment", "Failure not sent to client. Client is not awaiting a result.");
            } else {
                Executor executor = wk0Var.b;
                if (executor == null) {
                    executor = new jk0((byte) 1);
                }
                executor.execute(new ck0(lk0Var, (byte) 0));
            }
            wk0 wk0Var2 = lk0Var.m0;
            dp7 dp7Var = wk0Var2.s;
            if (dp7Var == null) {
                dp7Var = new dp7();
                wk0Var2.s = dp7Var;
            }
            wk0.f(dp7Var, Boolean.FALSE);
        }
    }

    @Override
    public final void c(int i, boolean z) {
        ci1 ci1Var = ((ai1) this.b).f;
        ci1Var.E = i;
        ci1Var.d(true);
    }

    @Override
    public final gg6 c2(ig6 ig6Var, long j, long j2, IOException iOException, int i) {
        int size;
        int i2;
        gg6 gg6Var;
        rh6 rh6Var;
        t58 t58Var = (t58) ig6Var;
        p83 p83Var = (p83) this.b;
        cg6 cg6Var = new cg6(t58Var.a, t58Var.b, j);
        hab habVar = t58Var.d;
        cg6Var.d = habVar.c;
        cg6Var.e = habVar.d;
        cg6Var.f = j2;
        cg6Var.g = habVar.b;
        dg6 dg6Var = new dg6(cg6Var);
        pd pdVar = new pd(iOException, i, (byte) 8);
        synchronized (p83Var.u) {
            size = p83Var.B.size();
            zt5 listIterator = p83Var.B.listIterator(0);
            i2 = 0;
            while (listIterator.hasNext()) {
                Long l = (Long) p83Var.A.get(((rh6) listIterator.next()).b);
                if (l != null && l.longValue() > j) {
                    i2++;
                }
            }
        }
        ag6 ag6Var = new ag6(false, size, i2, 1, 0);
        p83Var.n.getClass();
        bg6 u3 = wff.u3(ag6Var, pdVar);
        if (u3 != null && u3.a == 1) {
            Uri uri = t58Var.b.a;
            synchronized (p83Var.u) {
                zt5 listIterator2 = p83Var.B.listIterator(0);
                while (true) {
                    if (listIterator2.hasNext()) {
                        rh6Var = (rh6) listIterator2.next();
                        if (uri.equals(rh6Var.a)) {
                            break;
                        }
                    } else {
                        rh6Var = null;
                        break;
                    }
                }
                if (rh6Var != null) {
                    p83Var.A.put(rh6Var.b, Long.valueOf(u3.b + j));
                }
            }
            if (rh6Var != null) {
                p83Var.I.postDelayed(p83Var.w, 0L);
                p83Var.r.s(dg6Var, t58Var.c, iOException, true);
                p83Var.n.getClass();
                return x27.y;
            }
        }
        p83Var.n.getClass();
        long w3 = wff.w3(pdVar);
        if (w3 == -9223372036854775807L) {
            gg6Var = x27.E;
        } else {
            gg6Var = new gg6(0, w3);
        }
        boolean a = gg6Var.a();
        p83Var.r.s(dg6Var, t58Var.c, iOException, !a);
        if (!a) {
            p83Var.n.getClass();
        }
        return gg6Var;
    }

    @Override
    public final void e(m77 m77Var, boolean z) {
        switch (this.a) {
            case 4:
                if (m77Var instanceof imb) {
                    ((imb) m77Var).z.k().c(false);
                }
                f87 f87Var = ((d9) this.b).e;
                if (f87Var != null) {
                    f87Var.e(m77Var, z);
                    return;
                }
                return;
            default:
                ((aq) this.b).g(m77Var);
                return;
        }
    }

    @Override
    public final void e0(ig6 ig6Var, long j, long j2) {
        int size;
        long j3;
        t58 t58Var = (t58) ig6Var;
        p83 p83Var = (p83) this.b;
        cg6 cg6Var = new cg6(t58Var.a, t58Var.b, j);
        hab habVar = t58Var.d;
        cg6Var.d = habVar.c;
        cg6Var.e = habVar.d;
        cg6Var.f = j2;
        cg6Var.g = habVar.b;
        dg6 dg6Var = new dg6(cg6Var);
        p83Var.n.getClass();
        p83Var.r.p(dg6Var, t58Var.c);
        g83 g83Var = (g83) t58Var.f;
        g83 g83Var2 = p83Var.J;
        if (g83Var2 == null) {
            size = 0;
        } else {
            size = g83Var2.l.size();
        }
        long j4 = g83Var.b(0).b;
        int i = 0;
        while (i < size && p83Var.J.b(i).b < j4) {
            i++;
        }
        if (g83Var.d) {
            if (size - i > g83Var.l.size()) {
                hod.f("DashMediaSource", "Loaded out of sync manifest");
            } else {
                long j5 = p83Var.P;
                j3 = -9223372036854775807L;
                if (j5 != -9223372036854775807L && g83Var.h * 1000 <= j5) {
                    hod.f("DashMediaSource", "Loaded stale dynamic manifest: " + g83Var.h + ", " + p83Var.P);
                } else {
                    p83Var.O = 0;
                }
            }
            int i2 = p83Var.O;
            p83Var.O = i2 + 1;
            if (i2 < p83Var.n.v3(t58Var.c)) {
                p83Var.I.postDelayed(p83Var.w, Math.min((p83Var.O - 1) * 1000, 5000));
                return;
            }
            p83Var.H = new IOException();
            return;
        }
        j3 = -9223372036854775807L;
        p83Var.J = g83Var;
        p83Var.K &= g83Var.d;
        p83Var.L = j - j2;
        p83Var.M = j;
        p83Var.Q += i;
        Uri uri = t58Var.b.a;
        synchronized (p83Var.u) {
            zt5 listIterator = p83Var.B.listIterator(0);
            while (true) {
                if (!listIterator.hasNext()) {
                    break;
                } else if (uri.equals(((rh6) listIterator.next()).a)) {
                    if (!g83Var.m.isEmpty()) {
                        p83Var.B = g83Var.m;
                    } else {
                        p83Var.B = bu5.u(new rh6(g5e.a(t58Var.d.c)));
                    }
                }
            }
        }
        g83 g83Var3 = p83Var.J;
        if (g83Var3.d && p83Var.N == j3) {
            j5 j5Var = g83Var3.i;
            if (j5Var != null) {
                String str = j5Var.b;
                if (!Objects.equals(str, "urn:mpeg:dash:utc:direct:2014") && !Objects.equals(str, "urn:mpeg:dash:utc:direct:2012")) {
                    if (!Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2014") && !Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2012")) {
                        if (!Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2014") && !Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2012")) {
                            if (!Objects.equals(str, "urn:mpeg:dash:utc:ntp:2014") && !Objects.equals(str, "urn:mpeg:dash:utc:ntp:2012")) {
                                p83Var.y(new IOException("Unsupported UTC timing scheme"));
                                return;
                            } else {
                                p83Var.w();
                                return;
                            }
                        }
                        p83Var.A(j5Var, new rrf((byte) 16));
                        return;
                    }
                    p83Var.A(j5Var, new Object());
                    return;
                }
                try {
                    p83Var.N = nkc.W(j5Var.c) - p83Var.M;
                    p83Var.z(true);
                    return;
                } catch (r58 e2) {
                    p83Var.y(e2);
                    return;
                }
            }
            p83Var.w();
            return;
        }
        p83Var.z(true);
    }

    @Override
    public final void f(boolean z) {
        v91 v91Var = (v91) this.b;
        v91Var.finishFragment();
        if (v91.i0(v91Var) != null && v91.j0(v91Var).getFragmentStack().size() >= 2) {
            e eVar = (e) v91.l0(v91Var).getFragmentStack().get(v91.k0(v91Var).getFragmentStack().size() - 2);
            if (eVar instanceof hw1) {
                ((hw1) eVar).l6(v91Var.Q, v91Var.R + 86400, z);
                return;
            }
            return;
        }
        hw1 hw1Var = v91Var.O;
        if (hw1Var != null) {
            hw1Var.l6(v91Var.Q, v91Var.R + 86400, z);
        }
    }

    @Override
    public final void g(m77 m77Var, q77 q77Var) {
        ((pe1) this.b).f.removeCallbacksAndMessages(m77Var);
    }

    @Override
    public final CharSequence getContentDescription() {
        p30 p30Var = (p30) this.b;
        return jh6.a0("AccDescrPlayerDuration", null, 2131754801, jh6.G(p30Var.s2 / 60, "Minutes", new Object[0]) + ' ' + jh6.G(p30Var.s2 % 60, "Seconds", new Object[0]), jh6.G(p30Var.t2 / 60, "Minutes", new Object[0]) + ' ' + jh6.G(p30Var.t2 % 60, "Seconds", new Object[0]));
    }

    @Override
    public final void h(ig6 ig6Var, long j, long j2, boolean z) {
        ((p83) this.b).x((t58) ig6Var, j, j2);
    }

    @Override
    public final int h0() {
        return 0;
    }

    @Override
    public final void j(String str) {
        ((hw1) ((ko0) this.b).c).ta(str, false);
    }

    @Override
    public final float k0() {
        return j10.d(9.66f, oh0.h(((i81) this.b).Q), 0);
    }

    @Override
    public final void l(View view, sc9 sc9Var, boolean z, boolean z2) {
        uf2 uf2Var = (uf2) this.b;
        uf2Var.a.xb(null, uf2Var.e, uf2Var.b, view, 0.0f, 0.0f, sc9Var, false, z, z2, false);
        am.f3(new je2(this, (byte) 2));
    }

    @Override
    public final void m(boolean z, float f2) {
        if (z) {
            MediaController.y().g0(MediaController.y().v0, f2);
        }
        ca7 ca7Var = MediaController.y().v0;
        if (ca7Var != null && ca7Var.J3()) {
            ((p30) this.b).R0(ca7Var, false);
        }
    }

    @Override
    public final boolean n() {
        return true;
    }

    @Override
    public final int n0() {
        return ((i81) this.b).R;
    }

    @Override
    public final boolean o() {
        return false;
    }

    @Override
    public final void p(m77 m77Var, q77 q77Var) {
        pe1 pe1Var = (pe1) this.b;
        Handler handler = pe1Var.f;
        oe1 oe1Var = null;
        handler.removeCallbacksAndMessages(null);
        ArrayList arrayList = pe1Var.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                if (m77Var == ((oe1) arrayList.get(i)).b) {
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
            oe1Var = (oe1) arrayList.get(i2);
        }
        handler.postAtTime(new ne1(this, oe1Var, q77Var, m77Var), m77Var, SystemClock.uptimeMillis() + 200);
    }

    public final void q(sk0 sk0Var, rk0 rk0Var) {
        tt4 tt4Var = (tt4) this.b;
        if (tt4Var == null) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Client fragment manager was null.");
        } else if (tt4Var.P()) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Called after onSaveInstanceState().");
        } else {
            tt4 tt4Var2 = (tt4) this.b;
            lk0 lk0Var = (lk0) tt4Var2.D("androidx.biometric.BiometricFragment");
            if (lk0Var == null) {
                lk0Var = new lk0();
                se0 se0Var = new se0(tt4Var2);
                se0Var.f(0, lk0Var, "androidx.biometric.BiometricFragment");
                se0Var.e(true, true);
                tt4Var2.A(true);
                tt4Var2.E();
            }
            rs4 k = lk0Var.k();
            if (k == null) {
                Log.e("BiometricFragment", "Not launching prompt. Client activity was null.");
                return;
            }
            lk0Var.m0.d = sk0Var;
            int a = j1e.a(sk0Var, rk0Var);
            if (Build.VERSION.SDK_INT < 30 && a == 15 && rk0Var == null) {
                lk0Var.m0.e = yoe.a();
            } else {
                lk0Var.m0.e = rk0Var;
            }
            boolean R = lk0Var.R();
            wk0 wk0Var = lk0Var.m0;
            if (R) {
                wk0Var.i = lk0Var.q(2131689577);
            } else {
                wk0Var.i = null;
            }
            if (lk0Var.R() && new pk0(new ok0((Context) k, (byte) 0)).a(255) != 0) {
                lk0Var.m0.l = true;
                lk0Var.T();
            } else if (lk0Var.m0.n) {
                lk0Var.l0.postDelayed(new kk0(lk0Var), 600L);
            } else {
                lk0Var.Y();
            }
        }
    }

    @Override
    public final void s(int i, int i2, boolean z) {
        switch (this.a) {
            case 3:
                b1 b1Var = (b1) this.b;
                b1Var.h1(i, i2, z);
                b1Var.dismiss();
                return;
            case 9:
                am.g3(new ae(this, i, (byte) 7), 50L);
                return;
            default:
                q92 q92Var = (q92) this.b;
                q92Var.W(z, i, i2, 0L, false);
                dc7 dc7Var = q92Var.l0;
                if (dc7Var != null) {
                    dc7Var.g();
                    q92Var.l0 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final Task then(Object obj) {
        aja ajaVar = (aja) obj;
        jj2 jj2Var = (jj2) this.b;
        if (ajaVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings at app startup. Cannot send cached reports", null);
            return Tasks.forResult(null);
        }
        b13 b13Var = (b13) jj2Var.c;
        w03 w03Var = b13.r;
        b13Var.h();
        b13Var.m.h((m23) b13Var.e.b, null);
        b13Var.q.trySetResult(null);
        return Tasks.forResult(null);
    }

    @Override
    public final void u(boolean z) {
        ((gwc) this.b).setEditPillHidden(z);
    }

    @Override
    public final void v(boolean z) {
        on0 on0Var = ((i81) this.b).U;
        if (on0Var != null && on0Var.f != z) {
            on0Var.a(z, true);
        }
    }

    @Override
    public final void x(RectF rectF) {
        ((gwc) this.b).l(rectF);
    }

    @Override
    public final boolean y() {
        return false;
    }

    public final LongSparseArray z(long j, long j2) {
        LongSparseArray longSparseArray = (LongSparseArray) ((LongSparseArray) this.b).get(j);
        if (longSparseArray == null) {
            return null;
        }
        return (LongSparseArray) longSparseArray.get(j2);
    }

    @Override
    public final void d() {
    }

    @Override
    public final void t() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void a(float f2) {
    }

    @Override
    public final void i(ArrayList arrayList) {
    }

    @Override
    public final void k(int i) {
    }

    @Override
    public final void b(boolean z, boolean z2) {
    }

    public ou9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public ou9(byte b, boolean z) {
        this.a = b;
    }

    public ou9(LaunchActivity launchActivity, Executor executor, c2e c2eVar) {
        this.a = (byte) 12;
        if (launchActivity == null) {
            ih6.i("FragmentActivity must not be null.");
            throw null;
        } else if (executor != null) {
            tt4 s = launchActivity.s();
            wk0 wk0Var = (wk0) new uj9(launchActivity).k(wk0.class);
            this.b = s;
            wk0Var.b = executor;
            wk0Var.c = c2eVar;
        } else {
            ih6.i("Executor must not be null.");
            throw null;
        }
    }

    @Override
    public final void r(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
