package defpackage;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Handler;
import android.os.Process;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.Log;
import android.util.LongSparseArray;
import android.view.View;
import android.view.Window;
import androidx.media3.decoder.ffmpeg.FfmpegAudioRenderer;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.concurrent.TimeoutException;
import org.telegram.messenger.MediaController;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
public final class kp9 implements gj, c47, qv0, e1a, fna, jg7, m37, lx9, mt1, t98, ni1, qa9, np2, q23, j43, u30, by9, lg8 {
    public static kp9 c;
    public static final lp9 d = new lp9(0, 0, 0, false, false);
    public static final Object e = new Object();
    public static volatile kp9 f;
    public final byte a;
    public Object b;

    public kp9(byte b) {
        this.a = b;
        switch (b) {
            case 10:
                this.b = new LongSparseArray();
                return;
            case 27:
                this.b = new ConcurrentHashMap(16);
                return;
            default:
                this.b = new th2[oj.values().length];
                return;
        }
    }

    public static synchronized kp9 I0() {
        kp9 kp9Var;
        synchronized (kp9.class) {
            kp9Var = c;
            if (kp9Var == null) {
                kp9Var = new kp9((byte) 0, false);
                c = kp9Var;
            }
        }
        return kp9Var;
    }

    public static kp9 J0(Context context) {
        kp9 kp9Var;
        synchronized (e) {
            if (f == null) {
                Context applicationContext = context.getApplicationContext();
                kp9 kp9Var2 = new kp9((byte) 1, false);
                vn4 vn4Var = new vn4((byte) 8, false);
                vn4Var.b = applicationContext;
                vn4Var.c = applicationContext.getContentResolver();
                kp9Var2.b = vn4Var;
                f = kp9Var2;
            }
            kp9Var = f;
        }
        return kp9Var;
    }

    @Override
    public final void A(boolean z) {
        l81 l81Var = (l81) this.b;
        l81Var.finishFragment();
        if (l81.f0(l81Var) != null && l81.g0(l81Var).getFragmentStack().size() >= 2) {
            e eVar = (e) l81.i0(l81Var).getFragmentStack().get(l81.h0(l81Var).getFragmentStack().size() - 2);
            if (eVar instanceof cv1) {
                ((cv1) eVar).j6(l81Var.Q, l81Var.R + 86400, z);
                return;
            }
            return;
        }
        cv1 cv1Var = l81Var.O;
        if (cv1Var != null) {
            cv1Var.j6(l81Var.Q, l81Var.R + 86400, z);
        }
    }

    @Override
    public final boolean A0() {
        return true;
    }

    @Override
    public final void B(Object obj) {
        f13 f13Var = (f13) obj;
        f13Var.getClass();
        xa1 xa1Var = (xa1) this.b;
        if (xa1Var.r() instanceof no7) {
            xa1Var.resumeWith(new qg9(f13Var));
        }
    }

    @Override
    public final boolean B0(int i, View view) {
        return false;
    }

    @Override
    public final void C(j37 j37Var, n37 n37Var) {
        ((hd1) this.b).f.removeCallbacksAndMessages(j37Var);
    }

    @Override
    public final void C0(long j, int i, long j2) {
        th2 th2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) th2Var.b;
        if (handler != null) {
            handler.post(new l30(th2Var, i, j, j2, (byte) 0));
        }
    }

    @Override
    public final boolean C1(int i) {
        if (i == ((sz9) this.b).e0) {
            return true;
        }
        return false;
    }

    @Override
    public final ej6 D0() {
        return null;
    }

    @Override
    public final boolean E() {
        rv3 rv3Var = (rv3) this.b;
        if (rv3Var.N1 == rv3Var.l1 && rv3Var.x1 && "inapp".equals(ce7.s1(rv3Var.a).l4.Q0.f)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean E0() {
        return false;
    }

    @Override
    public final boolean G(boolean z, float f2, n1a n1aVar) {
        return false;
    }

    @Override
    public final boolean H() {
        return false;
    }

    public final LongSparseArray H0(long j, long j2) {
        LongSparseArray longSparseArray = (LongSparseArray) ((LongSparseArray) this.b).get(j);
        if (longSparseArray == null) {
            return null;
        }
        return (LongSparseArray) longSparseArray.get(j2);
    }

    @Override
    public final void I(long j) {
        ((ro2) this.b).presentFragment(cv1.ga(j));
    }

    @Override
    public final void J(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final View K(LaunchActivity launchActivity) {
        return null;
    }

    public final boolean K0(vz6 vz6Var) {
        vn4 vn4Var = (vn4) this.b;
        yz6 yz6Var = vz6Var.a;
        vn4Var.getClass();
        int i = yz6Var.c;
        String str = yz6Var.a;
        try {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 != 23 || !str.equals("android.media.session.MediaController")) {
                ApplicationInfo applicationInfo = ((Context) vn4Var.b).getPackageManager().getApplicationInfo(str, 0);
                if (applicationInfo != null) {
                    if (i2 < 28) {
                        i = applicationInfo.uid;
                    }
                    if (i != 1000 && i != Process.myUid() && !vn4Var.m0(yz6Var, "android.permission.STATUS_BAR_SERVICE") && !vn4Var.m0(yz6Var, "android.permission.MEDIA_CONTENT_CONTROL")) {
                        String string = Settings.Secure.getString((ContentResolver) vn4Var.c, "enabled_notification_listeners");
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
            bid.b("MediaSessionManager", "Package " + str + " doesn't exist");
            return false;
        }
    }

    @Override
    public final void M(og5 og5Var) {
        th2 th2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) th2Var.b;
        if (handler != null) {
            handler.post(new m30(th2Var, og5Var, (byte) 1));
        }
    }

    public final void M0(v09 v09Var, Thread thread, Throwable th) {
        hz2 hz2Var = (hz2) this.b;
        synchronized (hz2Var) {
            String str = "Handling uncaught exception \"" + th + "\" from thread " + thread.getName();
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
            ahe.a();
            try {
                try {
                    lfc.a(((r03) hz2Var.e.b).b(new fz2(hz2Var, System.currentTimeMillis(), th, thread, v09Var)));
                } catch (TimeoutException unused) {
                    Log.e("FirebaseCrashlytics", "Cannot send reports. Timed out while fetching settings.", null);
                }
            } catch (Exception e2) {
                Log.e("FirebaseCrashlytics", "Error handling uncaught exception", e2);
            }
        }
    }

    public final void N0(long j, long j2, long j3, Object obj) {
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
    public final void O(String str) {
        ((cv1) ((bn0) this.b).c).sa(str, false);
    }

    public final Object O0(long j, long j2, long j3) {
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
    public final View P() {
        return ((rv3) this.b).N1;
    }

    @Override
    public final boolean Q() {
        return false;
    }

    @Override
    public final int S() {
        return 0;
    }

    @Override
    public final int U() {
        return ((rv3) this.b).O1;
    }

    @Override
    public final void W() {
        boolean z;
        ro2 ro2Var = (ro2) this.b;
        fm0 fm0Var = ro2Var.a;
        op2 op2Var = ro2Var.w;
        if (op2Var.n && op2Var.l == 0) {
            z = true;
        } else {
            z = false;
        }
        fm0Var.a(z, true);
        ro2Var.d.g3.O(true);
    }

    @Override
    public final boolean X() {
        return false;
    }

    @Override
    public final void X1(ArrayList arrayList) {
        boolean z;
        sz9 sz9Var = (sz9) this.b;
        for (int i = 0; i < arrayList.size(); i++) {
            sz9Var.K.add(((ay9) arrayList.get(i)).a);
        }
        mj3 mj3Var = sz9Var.V;
        if (mj3Var != null) {
            if (sz9Var.E0 > 0) {
                z = true;
            } else {
                z = false;
            }
            mj3Var.d(z, false);
        }
        sz9Var.f();
    }

    @Override
    public final boolean Y() {
        return false;
    }

    @Override
    public final void Z() {
        ((FfmpegAudioRenderer) this.b).u();
    }

    @Override
    public final ej6 Z0() {
        return null;
    }

    @Override
    public final fi8 a0() {
        return null;
    }

    @Override
    public final void b() {
        e1d e1dVar = ((rv3) this.b).m1;
        if (e1dVar != null && e1dVar.x) {
            e1dVar.a.f0();
            e1dVar.n();
            e1dVar.g0.d(true, true);
        }
    }

    @Override
    public final void b0() {
        ((z33) this.b).e.invalidate();
    }

    @Override
    public final void c(int i, boolean z) {
        vg1 vg1Var = ((tg1) this.b).f;
        vg1Var.E = i;
        vg1Var.d(true);
    }

    @Override
    public final void close() {
        ((ro2) this.b).finishFragment();
    }

    @Override
    public final void d(int i) {
        th2 th2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) th2Var.b;
        if (handler != null) {
            handler.post(new yd(th2Var, i, (byte) 4));
        }
    }

    @Override
    public final boolean d0() {
        return false;
    }

    @Override
    public final float e0() {
        return b00.d(9.66f, eg0.f(((a71) this.b).Q), 0);
    }

    @Override
    public final void f(j37 j37Var, boolean z) {
        switch (this.a) {
            case 3:
                if (j37Var instanceof qgb) {
                    ((qgb) j37Var).z.k().c(false);
                }
                c47 c47Var = ((b9) this.b).e;
                if (c47Var != null) {
                    c47Var.f(j37Var, z);
                    return;
                }
                return;
            default:
                ((bp) this.b).g(j37Var);
                return;
        }
    }

    @Override
    public final void f0(boolean z) {
        ((pqc) this.b).setEditPillHidden(z);
    }

    @Override
    public final void g0() {
        rv3 rv3Var = (rv3) this.b;
        rv3Var.M1 = null;
        rv3Var.F0();
    }

    @Override
    public final CharSequence getContentDescription() {
        i20 i20Var = (i20) this.b;
        return sc6.a0("AccDescrPlayerDuration", null, 2131754801, sc6.G(i20Var.w2 / 60, "Minutes", new Object[0]) + ' ' + sc6.G(i20Var.w2 % 60, "Seconds", new Object[0]), sc6.G(i20Var.x2 / 60, "Minutes", new Object[0]) + ' ' + sc6.G(i20Var.x2 % 60, "Seconds", new Object[0]));
    }

    @Override
    public final long getDuration() {
        return 0L;
    }

    @Override
    public final void h(boolean z) {
        th2 th2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) th2Var.b;
        if (handler != null) {
            handler.post(new odc((byte) 3, th2Var, z));
        }
    }

    @Override
    public final void h0(Exception exc) {
        bid.d("DecoderAudioRenderer", "Audio sink error", exc);
        th2 th2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) th2Var.b;
        if (handler != null) {
            handler.post(new j30(th2Var, exc, (byte) 1));
        }
    }

    @Override
    public final boolean i() {
        return false;
    }

    @Override
    public final int i0() {
        return 0;
    }

    @Override
    public final int j0() {
        return ((a71) this.b).R;
    }

    @Override
    public final long k() {
        return 0L;
    }

    @Override
    public final void k0(j37 j37Var, n37 n37Var) {
        hd1 hd1Var = (hd1) this.b;
        Handler handler = hd1Var.f;
        gd1 gd1Var = null;
        handler.removeCallbacksAndMessages(null);
        ArrayList arrayList = hd1Var.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                if (j37Var == ((gd1) arrayList.get(i)).b) {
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
            gd1Var = (gd1) arrayList.get(i2);
        }
        handler.postAtTime(new fd1(this, gd1Var, n37Var, j37Var), j37Var, SystemClock.uptimeMillis() + 200);
    }

    @Override
    public final void l0() {
        ((FfmpegAudioRenderer) this.b).b0 = true;
    }

    @Override
    public final void m0(RectF rectF) {
        ((pqc) this.b).l(rectF);
    }

    @Override
    public final void n(long j) {
        FfmpegAudioRenderer ffmpegAudioRenderer = (FfmpegAudioRenderer) this.b;
        ffmpegAudioRenderer.i0 = true;
        th2 th2Var = ffmpegAudioRenderer.K;
        Handler handler = (Handler) th2Var.b;
        if (handler != null) {
            handler.post(new jt(th2Var, j, (byte) 2));
        }
    }

    @Override
    public final void n0(View view, boolean z) {
        if (z == ((ChatAttachAlertPhotoLayout) this.b).L && (view instanceof ba8)) {
            ba8 ba8Var = (ba8) view;
            ba8Var.y.c(ba8Var);
        }
    }

    @Override
    public final void o(boolean z, float f2) {
        if (z) {
            MediaController.z().l0(MediaController.z().v0, f2);
        }
        y57 y57Var = MediaController.z().v0;
        if (y57Var != null && y57Var.I3()) {
            ((i20) this.b).X0(y57Var, false);
        }
    }

    @Override
    public final void onResult(Object obj) {
        m13 m13Var = (m13) obj;
        m13Var.getClass();
        xa1 xa1Var = (xa1) this.b;
        if (xa1Var.r() instanceof no7) {
            xa1Var.resumeWith(m13Var);
        }
    }

    @Override
    public final void p(int i) {
        boolean z;
        sz9 sz9Var = (sz9) this.b;
        sz9Var.E0--;
        sz9Var.f0 = i;
        if (sz9Var.g0 != i) {
            sz9Var.s.clear();
        }
        if (sz9Var.h0 != i) {
            sz9Var.J.clear();
        }
        sz9Var.O = true;
        mj3 mj3Var = sz9Var.V;
        if (mj3Var != null) {
            if (sz9Var.E0 > 0) {
                z = true;
            } else {
                z = false;
            }
            mj3Var.d(z, true);
        }
        sz9Var.f();
        mj3 mj3Var2 = sz9Var.V;
        if (mj3Var2 != null) {
            mj3Var2.c();
        }
    }

    @Override
    public final void p0() {
        ((rv3) this.b).G0();
    }

    @Override
    public final int q() {
        return 0;
    }

    @Override
    public final int q0() {
        return ((rv3) this.b).P1;
    }

    @Override
    public final void r(boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        chatAttachAlertPhotoLayout.M = z ? (byte) 1 : (byte) 0;
        chatAttachAlertPhotoLayout.F.h1(true);
    }

    @Override
    public final float r0() {
        return 0.0f;
    }

    @Override
    public final boolean s0(int i) {
        rp6 M = ((ChatAttachAlertPhotoLayout) this.b).H.M(i);
        if (M != null && ChatAttachAlertPhotoLayout.v1.containsKey(Integer.valueOf(M.C))) {
            return true;
        }
        return false;
    }

    @Override
    public final void t(boolean z) {
        fm0 fm0Var = ((a71) this.b).U;
        if (fm0Var != null && fm0Var.f != z) {
            fm0Var.a(z, true);
        }
    }

    @Override
    public final void u(og5 og5Var) {
        th2 th2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) th2Var.b;
        if (handler != null) {
            handler.post(new m30(th2Var, og5Var, (byte) 0));
        }
    }

    @Override
    public final boolean v() {
        return false;
    }

    @Override
    public final boolean w(int i) {
        if (((ChatAttachAlertPhotoLayout) this.b).H.d(i) == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final View x0() {
        return (pqc) this.b;
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        switch (this.a) {
            case 2:
                b1 b1Var = (b1) this.b;
                b1Var.n1(i, i2, z);
                b1Var.dismiss();
                return;
            default:
                gl.e3(new yd(this, i, (byte) 6), 50L);
                return;
        }
    }

    @Override
    public final void y0() {
        try {
            Intent intent = new Intent();
            intent.setType("video/*");
            intent.setAction("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.sizeLimit", 2097152000L);
            Intent intent2 = new Intent("android.intent.action.PICK");
            intent2.setType("image/*");
            Intent createChooser = Intent.createChooser(intent2, null);
            createChooser.putExtra("android.intent.extra.INITIAL_INTENTS", new Intent[]{intent});
            ((cv1) this.b).startActivityForResult(createChooser, 1);
        } catch (Exception e2) {
            yc4.g(e2, true);
        }
    }

    @Override
    public final void z() {
        ((FfmpegAudioRenderer) this.b).h0 = true;
    }

    @Override
    public final boolean z0(j37 j37Var) {
        switch (this.a) {
            case 3:
                b9 b9Var = (b9) this.b;
                if (j37Var != b9Var.c) {
                    n37 n37Var = ((qgb) j37Var).A;
                    c47 c47Var = b9Var.e;
                    if (c47Var != null) {
                        return c47Var.z0(j37Var);
                    }
                }
                return false;
            default:
                Window.Callback callback = ((bp) this.b).f.getCallback();
                if (callback != null) {
                    callback.onMenuOpened(108, j37Var);
                    return true;
                }
                return true;
        }
    }

    @Override
    public final void D() {
    }

    @Override
    public final void L0() {
    }

    @Override
    public final void T() {
    }

    @Override
    public final void e() {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void w0() {
    }

    @Override
    public final void x() {
    }

    @Override
    public final void F0(boolean z) {
    }

    @Override
    public final void G0(int i) {
    }

    @Override
    public final void L(View view) {
    }

    @Override
    public final void N(View view) {
    }

    @Override
    public final void R(pg8 pg8Var) {
    }

    @Override
    public final void V(float f2) {
    }

    @Override
    public final void a(float f2) {
    }

    @Override
    public final void c0(int i) {
    }

    @Override
    public final void g(long j) {
    }

    @Override
    public final void l(View view) {
    }

    @Override
    public final void m(ArrayList arrayList) {
    }

    @Override
    public final void o0(View view) {
    }

    @Override
    public final void t0(boolean z) {
    }

    @Override
    public final void F(boolean z, boolean z2) {
    }

    @Override
    public final void s(SurfaceTexture surfaceTexture, Bitmap bitmap) {
    }

    @Override
    public final void u0(int i, ArrayList arrayList) {
    }

    public kp9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public kp9(zl5 zl5Var) {
        this.a = (byte) 9;
        vye.h(zl5Var);
        this.b = zl5Var;
    }

    public kp9(byte b, boolean z) {
        this.a = b;
    }

    @Override
    public final void v0(Canvas canvas, int i, int i2) {
    }
}
