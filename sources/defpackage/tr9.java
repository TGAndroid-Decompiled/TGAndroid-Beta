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
import java.util.HashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.ActionBar.e;
public final class tr9 implements gj, d67, bw0, n3a, tpa, ni7, n57, uz9, yt1, ec8, zi1, x89, SuccessContinuation, f6a, rd6, jv7 {
    public static tr9 c;
    public static final ur9 d = new ur9(0, 0, 0, false, false);
    public static final Object e = new Object();
    public static volatile tr9 f;
    public final byte a;
    public Object b;

    public tr9(byte b) {
        this.a = b;
        switch (b) {
            case 10:
                this.b = new LongSparseArray();
                return;
            case 22:
                this.b = new HashMap();
                return;
            case 27:
                this.b = new i5b(rdc.b);
                return;
            default:
                this.b = new ni2[oj.values().length];
                return;
        }
    }

    public static tr9 A(Context context) {
        tr9 tr9Var;
        synchronized (e) {
            if (f == null) {
                Context applicationContext = context.getApplicationContext();
                tr9 tr9Var2 = new tr9((byte) 1, false);
                jl4 jl4Var = new jl4((byte) 10, false);
                jl4Var.b = applicationContext;
                jl4Var.c = applicationContext.getContentResolver();
                tr9Var2.b = jl4Var;
                f = tr9Var2;
            }
            tr9Var = f;
        }
        return tr9Var;
    }

    public static synchronized tr9 z() {
        tr9 tr9Var;
        synchronized (tr9.class) {
            tr9Var = c;
            if (tr9Var == null) {
                tr9Var = new tr9((byte) 0, false);
                c = tr9Var;
            }
        }
        return tr9Var;
    }

    public final boolean B(v17 v17Var) {
        jl4 jl4Var = (jl4) this.b;
        y17 y17Var = v17Var.a;
        jl4Var.getClass();
        int i = y17Var.c;
        String str = y17Var.a;
        try {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 != 23 || !str.equals("android.media.session.MediaController")) {
                ApplicationInfo applicationInfo = ((Context) jl4Var.b).getPackageManager().getApplicationInfo(str, 0);
                if (applicationInfo != null) {
                    if (i2 < 28) {
                        i = applicationInfo.uid;
                    }
                    if (i != 1000 && i != Process.myUid() && !jl4Var.r(y17Var, "android.permission.STATUS_BAR_SERVICE") && !jl4Var.r(y17Var, "android.permission.MEDIA_CONTENT_CONTROL")) {
                        String string = Settings.Secure.getString((ContentResolver) jl4Var.c, "enabled_notification_listeners");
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
            ald.b("MediaSessionManager", "Package " + str + " doesn't exist");
            return false;
        }
    }

    public final void C(long j, long j2, long j3, Object obj) {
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

    @Override
    public final void C0(Object obj) {
        l66 l66Var = (l66) obj;
        yg3 yg3Var = (yg3) this.b;
        if (l66Var != null && yg3Var.s0) {
            kk4.g(yg3Var, " did not return a View from onCreateView() or this was called before onCreateView().", "Fragment ");
        }
    }

    public final Object D(long j, long j2, long j3) {
        LongSparseArray longSparseArray;
        LongSparseArray longSparseArray2 = (LongSparseArray) ((LongSparseArray) this.b).get(j);
        if (longSparseArray2 == null || (longSparseArray = (LongSparseArray) longSparseArray2.get(j2)) == null) {
            return null;
        }
        Object obj = longSparseArray.get(j3);
        longSparseArray.remove(j3);
        return obj;
    }

    @Override
    public final void E(boolean z) {
        ((ctc) this.b).setEditPillHidden(z);
    }

    public final void F(defpackage.g5b r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tr9.F(g5b):void");
    }

    @Override
    public final void G(RectF rectF) {
        ((ctc) this.b).l(rectF);
    }

    @Override
    public final View J() {
        return (ctc) this.b;
    }

    @Override
    public final boolean L(k57 k57Var) {
        switch (this.a) {
            case 3:
                b9 b9Var = (b9) this.b;
                if (k57Var != b9Var.c) {
                    o57 o57Var = ((cjb) k57Var).A;
                    d67 d67Var = b9Var.e;
                    if (d67Var != null) {
                        return d67Var.L(k57Var);
                    }
                }
                return false;
            default:
                Window.Callback callback = ((ap) this.b).f.getCallback();
                if (callback != null) {
                    callback.onMenuOpened(108, k57Var);
                    return true;
                }
                return true;
        }
    }

    @Override
    public final void W0(ud6 ud6Var, long j, long j2, int i) {
        r28 r28Var = (r28) ud6Var;
        o73 o73Var = (o73) this.b;
        od6 od6Var = new od6(r28Var.a, r28Var.b, j);
        if (i != 0) {
            a7b a7bVar = r28Var.d;
            od6Var.d = a7bVar.c;
            od6Var.e = a7bVar.d;
            od6Var.f = j2;
            od6Var.g = a7bVar.b;
        }
        o73Var.r.u(new pd6(od6Var), r28Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    @Override
    public final void c(int i, boolean z) {
        hh1 hh1Var = ((fh1) this.b).f;
        hh1Var.E = i;
        hh1Var.d(true);
    }

    @Override
    public final float c0() {
        return m00.d(9.66f, pg0.h(((l71) this.b).Q), 0);
    }

    @Override
    public final void f(k57 k57Var, boolean z) {
        switch (this.a) {
            case 3:
                if (k57Var instanceof cjb) {
                    ((cjb) k57Var).z.k().c(false);
                }
                d67 d67Var = ((b9) this.b).e;
                if (d67Var != null) {
                    d67Var.f(k57Var, z);
                    return;
                }
                return;
            default:
                ((ap) this.b).g(k57Var);
                return;
        }
    }

    @Override
    public final sd6 f2(ud6 ud6Var, long j, long j2, IOException iOException, int i) {
        int size;
        int i2;
        sd6 sd6Var;
        df6 df6Var;
        r28 r28Var = (r28) ud6Var;
        o73 o73Var = (o73) this.b;
        od6 od6Var = new od6(r28Var.a, r28Var.b, j);
        a7b a7bVar = r28Var.d;
        od6Var.d = a7bVar.c;
        od6Var.e = a7bVar.d;
        od6Var.f = j2;
        od6Var.g = a7bVar.b;
        pd6 pd6Var = new pd6(od6Var);
        dd ddVar = new dd(iOException, i, (byte) 8);
        synchronized (o73Var.u) {
            size = o73Var.B.size();
            nr5 listIterator = o73Var.B.listIterator(0);
            i2 = 0;
            while (listIterator.hasNext()) {
                Long l = (Long) o73Var.A.get(((df6) listIterator.next()).b);
                if (l != null && l.longValue() > j) {
                    i2++;
                }
            }
        }
        md6 md6Var = new md6(false, size, i2, 1, 0);
        o73Var.n.getClass();
        nd6 u3 = qcf.u3(md6Var, ddVar);
        if (u3 != null && u3.a == 1) {
            Uri uri = r28Var.b.a;
            synchronized (o73Var.u) {
                nr5 listIterator2 = o73Var.B.listIterator(0);
                while (true) {
                    if (listIterator2.hasNext()) {
                        df6Var = (df6) listIterator2.next();
                        if (uri.equals(df6Var.a)) {
                            break;
                        }
                    } else {
                        df6Var = null;
                        break;
                    }
                }
                if (df6Var != null) {
                    o73Var.A.put(df6Var.b, Long.valueOf(u3.b + j));
                }
            }
            if (df6Var != null) {
                o73Var.I.postDelayed(o73Var.w, 0L);
                o73Var.r.s(pd6Var, r28Var.c, iOException, true);
                o73Var.n.getClass();
                return v07.y;
            }
        }
        o73Var.n.getClass();
        long w3 = qcf.w3(ddVar);
        if (w3 == -9223372036854775807L) {
            sd6Var = v07.E;
        } else {
            sd6Var = new sd6(0, w3);
        }
        boolean a = sd6Var.a();
        o73Var.r.s(pd6Var, r28Var.c, iOException, !a);
        if (!a) {
            o73Var.n.getClass();
        }
        return sd6Var;
    }

    @Override
    public final void g(k57 k57Var, o57 o57Var) {
        ((td1) this.b).f.removeCallbacksAndMessages(k57Var);
    }

    @Override
    public final void g0(ud6 ud6Var, long j, long j2) {
        int size;
        long j3;
        r28 r28Var = (r28) ud6Var;
        o73 o73Var = (o73) this.b;
        od6 od6Var = new od6(r28Var.a, r28Var.b, j);
        a7b a7bVar = r28Var.d;
        od6Var.d = a7bVar.c;
        od6Var.e = a7bVar.d;
        od6Var.f = j2;
        od6Var.g = a7bVar.b;
        pd6 pd6Var = new pd6(od6Var);
        o73Var.n.getClass();
        o73Var.r.p(pd6Var, r28Var.c);
        f73 f73Var = (f73) r28Var.f;
        f73 f73Var2 = o73Var.J;
        if (f73Var2 == null) {
            size = 0;
        } else {
            size = f73Var2.l.size();
        }
        long j4 = f73Var.b(0).b;
        int i = 0;
        while (i < size && o73Var.J.b(i).b < j4) {
            i++;
        }
        if (f73Var.d) {
            if (size - i > f73Var.l.size()) {
                ald.f("DashMediaSource", "Loaded out of sync manifest");
            } else {
                long j5 = o73Var.P;
                j3 = -9223372036854775807L;
                if (j5 != -9223372036854775807L && f73Var.h * 1000 <= j5) {
                    ald.f("DashMediaSource", "Loaded stale dynamic manifest: " + f73Var.h + ", " + o73Var.P);
                } else {
                    o73Var.O = 0;
                }
            }
            int i2 = o73Var.O;
            o73Var.O = i2 + 1;
            if (i2 < o73Var.n.v3(r28Var.c)) {
                o73Var.I.postDelayed(o73Var.w, Math.min((o73Var.O - 1) * 1000, 5000));
                return;
            }
            o73Var.H = new IOException();
            return;
        }
        j3 = -9223372036854775807L;
        o73Var.J = f73Var;
        o73Var.K &= f73Var.d;
        o73Var.L = j - j2;
        o73Var.M = j;
        o73Var.Q += i;
        Uri uri = r28Var.b.a;
        synchronized (o73Var.u) {
            nr5 listIterator = o73Var.B.listIterator(0);
            while (true) {
                if (!listIterator.hasNext()) {
                    break;
                } else if (uri.equals(((df6) listIterator.next()).a)) {
                    if (!f73Var.m.isEmpty()) {
                        o73Var.B = f73Var.m;
                    } else {
                        o73Var.B = pr5.u(new df6(z1e.a(r28Var.d.c)));
                    }
                }
            }
        }
        f73 f73Var3 = o73Var.J;
        if (f73Var3.d && o73Var.N == j3) {
            d23 d23Var = f73Var3.i;
            if (d23Var != null) {
                String str = d23Var.b;
                if (!Objects.equals(str, "urn:mpeg:dash:utc:direct:2014") && !Objects.equals(str, "urn:mpeg:dash:utc:direct:2012")) {
                    if (!Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2014") && !Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2012")) {
                        if (!Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2014") && !Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2012")) {
                            if (!Objects.equals(str, "urn:mpeg:dash:utc:ntp:2014") && !Objects.equals(str, "urn:mpeg:dash:utc:ntp:2012")) {
                                o73Var.y(new IOException("Unsupported UTC timing scheme"));
                                return;
                            } else {
                                o73Var.w();
                                return;
                            }
                        }
                        o73Var.A(d23Var, new lof((byte) 16));
                        return;
                    }
                    o73Var.A(d23Var, new Object());
                    return;
                }
                try {
                    o73Var.N = jhc.W(d23Var.c) - o73Var.M;
                    o73Var.z(true);
                    return;
                } catch (p28 e2) {
                    o73Var.y(e2);
                    return;
                }
            }
            o73Var.w();
            return;
        }
        o73Var.z(true);
    }

    @Override
    public final CharSequence getContentDescription() {
        s20 s20Var = (s20) this.b;
        return ve6.a0("AccDescrPlayerDuration", null, 2131754801, ve6.G(s20Var.s2 / 60, "Minutes", new Object[0]) + ' ' + ve6.G(s20Var.s2 % 60, "Seconds", new Object[0]), ve6.G(s20Var.t2 / 60, "Minutes", new Object[0]) + ' ' + ve6.G(s20Var.t2 % 60, "Seconds", new Object[0]));
    }

    @Override
    public final void h(String str) {
        ((ov1) ((mn0) this.b).c).ra(str, false);
    }

    @Override
    public final int h0() {
        return ((l71) this.b).R;
    }

    @Override
    public final void i(boolean z) {
        x81 x81Var = (x81) this.b;
        x81Var.finishFragment();
        if (x81.g0(x81Var) != null && x81.h0(x81Var).getFragmentStack().size() >= 2) {
            e eVar = (e) x81.j0(x81Var).getFragmentStack().get(x81.i0(x81Var).getFragmentStack().size() - 2);
            if (eVar instanceof ov1) {
                ((ov1) eVar).j6(x81Var.Q, x81Var.R + 86400, z);
                return;
            }
            return;
        }
        ov1 ov1Var = x81Var.O;
        if (ov1Var != null) {
            ov1Var.j6(x81Var.Q, x81Var.R + 86400, z);
        }
    }

    @Override
    public final void j(View view, m99 m99Var, boolean z, boolean z2) {
        ze2 ze2Var = (ze2) this.b;
        ze2Var.a.vb(null, ze2Var.e, ze2Var.b, view, 0.0f, 0.0f, m99Var, false, z, z2, false);
        gl.d3(new od2(this, (byte) 2));
    }

    @Override
    public final int j0() {
        return 0;
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final boolean l() {
        return false;
    }

    @Override
    public final void n(boolean z, float f2) {
        if (z) {
            MediaController.z().k0(MediaController.z().v0, f2);
        }
        a87 a87Var = MediaController.z().v0;
        if (a87Var != null && a87Var.I3()) {
            ((s20) this.b).R0(a87Var, false);
        }
    }

    @Override
    public final void o(k57 k57Var, o57 o57Var) {
        td1 td1Var = (td1) this.b;
        Handler handler = td1Var.f;
        sd1 sd1Var = null;
        handler.removeCallbacksAndMessages(null);
        ArrayList arrayList = td1Var.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                if (k57Var == ((sd1) arrayList.get(i)).b) {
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
            sd1Var = (sd1) arrayList.get(i2);
        }
        handler.postAtTime(new rd1(this, sd1Var, o57Var, k57Var), k57Var, SystemClock.uptimeMillis() + 200);
    }

    @Override
    public final void p() {
        try {
            Intent intent = new Intent();
            intent.setType("video/*");
            intent.setAction("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.sizeLimit", 2097152000L);
            Intent intent2 = new Intent("android.intent.action.PICK");
            intent2.setType("image/*");
            Intent createChooser = Intent.createChooser(intent2, null);
            createChooser.putExtra("android.intent.extra.INITIAL_INTENTS", new Intent[]{intent});
            ((ov1) this.b).startActivityForResult(createChooser, 1);
        } catch (Exception e2) {
            ae4.g(e2, true);
        }
    }

    @Override
    public final void s(boolean z) {
        qm0 qm0Var = ((l71) this.b).U;
        if (qm0Var != null && qm0Var.f != z) {
            qm0Var.a(z, true);
        }
    }

    @Override
    public final boolean t() {
        return false;
    }

    @Override
    public final Task then(Object obj) {
        ega egaVar = (ega) obj;
        ni2 ni2Var = (ni2) this.b;
        if (egaVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings at app startup. Cannot send cached reports", null);
            return Tasks.forResult(null);
        }
        b03 b03Var = (b03) ni2Var.c;
        wz2 wz2Var = b03.r;
        b03Var.h();
        b03Var.m.h((l13) b03Var.e.b, null);
        b03Var.q.trySetResult(null);
        return Tasks.forResult(null);
    }

    public final LongSparseArray u(long j, long j2) {
        LongSparseArray longSparseArray = (LongSparseArray) ((LongSparseArray) this.b).get(j);
        if (longSparseArray == null) {
            return null;
        }
        return (LongSparseArray) longSparseArray.get(j2);
    }

    public final g5b v() {
        Object objectVolatile = dx.a.getObjectVolatile((i5b) this.b, i5b.e);
        if (objectVolatile == cmd.a) {
            objectVolatile = null;
        }
        return (g5b) objectVolatile;
    }

    @Override
    public final void w(ud6 ud6Var, long j, long j2, boolean z) {
        ((o73) this.b).x((r28) ud6Var, j, j2);
    }

    @Override
    public final boolean w0(int i, View view) {
        return false;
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
                gl.e3(new yd(this, i, (byte) 6), 50L);
                return;
            default:
                w82 w82Var = (w82) this.b;
                w82Var.W(z, i, i2, 0L, false);
                aa7 aa7Var = w82Var.l0;
                if (aa7Var != null) {
                    aa7Var.g();
                    w82Var.l0 = null;
                    return;
                }
                return;
        }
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
    public final void m(int i) {
    }

    @Override
    public final void b(boolean z, boolean z2) {
    }

    public tr9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public tr9(bo5 bo5Var) {
        this.a = (byte) 9;
        w1f.h(bo5Var);
        this.b = bo5Var;
    }

    public tr9(byte b, boolean z) {
        this.a = b;
    }

    @Override
    public final void q(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
