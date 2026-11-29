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
import androidx.car.app.model.CarIcon;
import androidx.core.graphics.drawable.IconCompat;
import androidx.media3.decoder.ffmpeg.FfmpegAudioRenderer;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.concurrent.TimeoutException;
import org.telegram.messenger.MediaController;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
public final class tp9 implements hk, w47, pw0, m1a, ona, fh7, g47, tx9, ju1, ea8, lj1, ab9, kq2, h53, u40, jy9, ug8 {
    public static tp9 c;
    public static final up9 d = new up9(0, 0, 0, false, false);
    public static final tp9 e = new tp9(new int[]{1, 2}, (byte) 1);
    public static final Object f = new Object();
    public static volatile tp9 h;
    public final byte a;
    public Object b;

    public tp9(byte b) {
        this.a = b;
        switch (b) {
            case 11:
                this.b = new LongSparseArray();
                return;
            case 27:
                this.b = new ConcurrentHashMap(16);
                return;
            default:
                this.b = new nz6[pk.values().length];
                return;
        }
    }

    public static synchronized tp9 E0() {
        tp9 tp9Var;
        synchronized (tp9.class) {
            tp9Var = c;
            if (tp9Var == null) {
                tp9Var = new tp9((byte) 0, false);
                c = tp9Var;
            }
        }
        return tp9Var;
    }

    public static tp9 G0(Context context) {
        tp9 tp9Var;
        synchronized (f) {
            if (h == null) {
                Context applicationContext = context.getApplicationContext();
                tp9 tp9Var2 = new tp9((byte) 2, false);
                pk4 pk4Var = new pk4((byte) 10, false);
                pk4Var.b = applicationContext;
                pk4Var.c = applicationContext.getContentResolver();
                tp9Var2.b = pk4Var;
                h = tp9Var2;
            }
            tp9Var = h;
        }
        return tp9Var;
    }

    @Override
    public final void A(boolean z) {
        m91 m91Var = (m91) this.b;
        m91Var.finishFragment();
        if (m91.h0(m91Var) != null && m91.i0(m91Var).getFragmentStack().size() >= 2) {
            e eVar = (e) m91.k0(m91Var).getFragmentStack().get(m91.j0(m91Var).getFragmentStack().size() - 2);
            if (eVar instanceof zv1) {
                ((zv1) eVar).k6(m91Var.Q, m91Var.R + 86400, z);
                return;
            }
            return;
        }
        zv1 zv1Var = m91Var.O;
        if (zv1Var != null) {
            zv1Var.k6(m91Var.Q, m91Var.R + 86400, z);
        }
    }

    @Override
    public final void A0(long j, int i, long j2) {
        nz6 nz6Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) nz6Var.b;
        if (handler != null) {
            handler.post(new l40(nz6Var, i, j, j2, (byte) 0));
        }
    }

    @Override
    public final void B(d47 d47Var, h47 h47Var) {
        ((ge1) this.b).f.removeCallbacksAndMessages(d47Var);
    }

    public final LongSparseArray C0(long j, long j2) {
        LongSparseArray longSparseArray = (LongSparseArray) ((LongSparseArray) this.b).get(j);
        if (longSparseArray == null) {
            return null;
        }
        return (LongSparseArray) longSparseArray.get(j2);
    }

    @Override
    public final boolean C1(int i) {
        if (i == ((a0a) this.b).e0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean D() {
        nw3 nw3Var = (nw3) this.b;
        if (nw3Var.N1 == nw3Var.l1 && nw3Var.x1 && "inapp".equals(ye7.t1(nw3Var.a).m4.Q0.f)) {
            return false;
        }
        return true;
    }

    @Override
    public final zj6 D0() {
        return null;
    }

    @Override
    public final boolean F(boolean z, float f2, v1a v1aVar) {
        return false;
    }

    @Override
    public final boolean G() {
        return false;
    }

    @Override
    public final void H(long j) {
        ((op2) this.b).presentFragment(zv1.ha(j));
    }

    public final boolean H0(o07 o07Var) {
        pk4 pk4Var = (pk4) this.b;
        r07 r07Var = o07Var.a;
        pk4Var.getClass();
        int i = r07Var.c;
        String str = r07Var.a;
        try {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 != 23 || !str.equals("android.media.session.MediaController")) {
                ApplicationInfo applicationInfo = ((Context) pk4Var.b).getPackageManager().getApplicationInfo(str, 0);
                if (applicationInfo != null) {
                    if (i2 < 28) {
                        i = applicationInfo.uid;
                    }
                    if (i != 1000 && i != Process.myUid() && !pk4Var.r(r07Var, "android.permission.STATUS_BAR_SERVICE") && !pk4Var.r(r07Var, "android.permission.MEDIA_CONTENT_CONTROL")) {
                        String string = Settings.Secure.getString((ContentResolver) pk4Var.c, "enabled_notification_listeners");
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
            rid.b("MediaSessionManager", "Package " + str + " doesn't exist");
            return false;
        }
    }

    @Override
    public final void I(Rect rect) {
        rect.setEmpty();
    }

    public final void I0(d19 d19Var, Thread thread, Throwable th) {
        d03 d03Var = (d03) this.b;
        synchronized (d03Var) {
            String str = "Handling uncaught exception \"" + th + "\" from thread " + thread.getName();
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
            she.a();
            try {
                try {
                    wfc.a(((n13) d03Var.e.b).b(new b03(d03Var, System.currentTimeMillis(), th, thread, d19Var)));
                } catch (TimeoutException unused) {
                    Log.e("FirebaseCrashlytics", "Cannot send reports. Timed out while fetching settings.", null);
                }
            } catch (Exception e2) {
                Log.e("FirebaseCrashlytics", "Error handling uncaught exception", e2);
            }
        }
    }

    @Override
    public final View J(LaunchActivity launchActivity) {
        return null;
    }

    public final void J0(long j, long j2, long j3, Object obj) {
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

    public final Object K0(long j, long j2, long j3) {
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
    public final void L(jh5 jh5Var) {
        nz6 nz6Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) nz6Var.b;
        if (handler != null) {
            handler.post(new m40(nz6Var, jh5Var, (byte) 1));
        }
    }

    public final void L0(CarIcon carIcon) {
        if (carIcon != null && carIcon.getType() == 1) {
            IconCompat icon = carIcon.getIcon();
            if (icon != null) {
                int i = icon.i();
                for (int i2 : (int[]) this.b) {
                    if (i == i2) {
                        if (i == 4 && !"content".equalsIgnoreCase(icon.j().getScheme())) {
                            mo6.f(icon, "Unsupported URI scheme for: ");
                            return;
                        }
                        return;
                    }
                }
                no5.i(mk9.k(i, "Custom icon type is not allowed: "));
                return;
            }
            okb.g("Custom icon does not have a backing IconCompat");
        }
    }

    @Override
    public final void N(String str) {
        ((zv1) ((bo0) this.b).c).ta(str, false);
    }

    @Override
    public final View O() {
        return ((nw3) this.b).N1;
    }

    @Override
    public final boolean P() {
        return false;
    }

    @Override
    public final int R() {
        return 0;
    }

    @Override
    public final int T() {
        return ((nw3) this.b).O1;
    }

    @Override
    public final void V() {
        boolean z;
        op2 op2Var = (op2) this.b;
        fn0 fn0Var = op2Var.a;
        lq2 lq2Var = op2Var.w;
        if (lq2Var.n && lq2Var.l == 0) {
            z = true;
        } else {
            z = false;
        }
        fn0Var.a(z, true);
        op2Var.d.g3.O(true);
    }

    @Override
    public final boolean V0(int i, View view) {
        return false;
    }

    @Override
    public final boolean W() {
        return false;
    }

    @Override
    public final boolean X() {
        return false;
    }

    @Override
    public final void X1(ArrayList arrayList) {
        boolean z;
        a0a a0aVar = (a0a) this.b;
        for (int i = 0; i < arrayList.size(); i++) {
            a0aVar.K.add(((iy9) arrayList.get(i)).a);
        }
        jk3 jk3Var = a0aVar.V;
        if (jk3Var != null) {
            if (a0aVar.E0 > 0) {
                z = true;
            } else {
                z = false;
            }
            jk3Var.d(z, false);
        }
        a0aVar.f();
    }

    @Override
    public final void Y() {
        ((FfmpegAudioRenderer) this.b).u();
    }

    @Override
    public final oi8 Z() {
        return null;
    }

    @Override
    public final zj6 a1() {
        return null;
    }

    @Override
    public final void b() {
        p1d p1dVar = ((nw3) this.b).m1;
        if (p1dVar != null && p1dVar.x) {
            p1dVar.a.f0();
            p1dVar.n();
            p1dVar.g0.d(true, true);
        }
    }

    @Override
    public final boolean b0() {
        return false;
    }

    @Override
    public final void c(int i, boolean z) {
        th1 th1Var = ((rh1) this.b).f;
        th1Var.E = i;
        th1Var.d(true);
    }

    @Override
    public final float c0() {
        return b10.d(9.66f, fh0.f(((z71) this.b).Q), 0);
    }

    @Override
    public final void close() {
        ((op2) this.b).finishFragment();
    }

    @Override
    public final void d(int i) {
        nz6 nz6Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) nz6Var.b;
        if (handler != null) {
            handler.post(new ze(nz6Var, i, (byte) 4));
        }
    }

    @Override
    public final void d0(boolean z) {
        ((zqc) this.b).setEditPillHidden(z);
    }

    @Override
    public final void e0() {
        nw3 nw3Var = (nw3) this.b;
        nw3Var.M1 = null;
        nw3Var.F0();
    }

    @Override
    public final void f(d47 d47Var, boolean z) {
        switch (this.a) {
            case 4:
                if (d47Var instanceof ahb) {
                    ((ahb) d47Var).z.k().c(false);
                }
                w47 w47Var = ((b9) this.b).e;
                if (w47Var != null) {
                    w47Var.f(d47Var, z);
                    return;
                }
                return;
            default:
                ((bq) this.b).g(d47Var);
                return;
        }
    }

    @Override
    public final void f0(d47 d47Var, h47 h47Var) {
        ge1 ge1Var = (ge1) this.b;
        Handler handler = ge1Var.f;
        fe1 fe1Var = null;
        handler.removeCallbacksAndMessages(null);
        ArrayList arrayList = ge1Var.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                if (d47Var == ((fe1) arrayList.get(i)).b) {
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
        handler.postAtTime(new ee1(this, fe1Var, h47Var, d47Var), d47Var, SystemClock.uptimeMillis() + 200);
    }

    @Override
    public final void g0(Exception exc) {
        rid.d("DecoderAudioRenderer", "Audio sink error", exc);
        nz6 nz6Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) nz6Var.b;
        if (handler != null) {
            handler.post(new j40(nz6Var, exc, (byte) 1));
        }
    }

    @Override
    public final CharSequence getContentDescription() {
        i30 i30Var = (i30) this.b;
        return nd6.a0("AccDescrPlayerDuration", null, 2131754801, nd6.G(i30Var.w2 / 60, "Minutes", new Object[0]) + ' ' + nd6.G(i30Var.w2 % 60, "Seconds", new Object[0]), nd6.G(i30Var.x2 / 60, "Minutes", new Object[0]) + ' ' + nd6.G(i30Var.x2 % 60, "Seconds", new Object[0]));
    }

    @Override
    public final long getDuration() {
        return 0L;
    }

    @Override
    public final void h(boolean z) {
        nz6 nz6Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) nz6Var.b;
        if (handler != null) {
            handler.post(new zdc((byte) 3, nz6Var, z));
        }
    }

    @Override
    public final int h0() {
        return ((z71) this.b).R;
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
    public final void j0() {
        ((FfmpegAudioRenderer) this.b).b0 = true;
    }

    @Override
    public final long k() {
        return 0L;
    }

    @Override
    public final void k0(View view, boolean z) {
        if (z == ((ChatAttachAlertPhotoLayout) this.b).L && (view instanceof ma8)) {
            ma8 ma8Var = (ma8) view;
            ma8Var.y.e(ma8Var);
        }
    }

    @Override
    public final void l0(RectF rectF) {
        ((zqc) this.b).l(rectF);
    }

    @Override
    public final void n(long j) {
        FfmpegAudioRenderer ffmpegAudioRenderer = (FfmpegAudioRenderer) this.b;
        ffmpegAudioRenderer.i0 = true;
        nz6 nz6Var = ffmpegAudioRenderer.K;
        Handler handler = (Handler) nz6Var.b;
        if (handler != null) {
            handler.post(new ju(nz6Var, j, (byte) 2));
        }
    }

    @Override
    public final void n0() {
        ((nw3) this.b).G0();
    }

    @Override
    public final void o(boolean z, float f2) {
        if (z) {
            MediaController.z().k0(MediaController.z().v0, f2);
        }
        s67 s67Var = MediaController.z().v0;
        if (s67Var != null && s67Var.I3()) {
            ((i30) this.b).X0(s67Var, false);
        }
    }

    @Override
    public final int o0() {
        return ((nw3) this.b).P1;
    }

    @Override
    public final void p(int i) {
        boolean z;
        a0a a0aVar = (a0a) this.b;
        a0aVar.E0--;
        a0aVar.f0 = i;
        if (a0aVar.g0 != i) {
            a0aVar.s.clear();
        }
        if (a0aVar.h0 != i) {
            a0aVar.J.clear();
        }
        a0aVar.O = true;
        jk3 jk3Var = a0aVar.V;
        if (jk3Var != null) {
            if (a0aVar.E0 > 0) {
                z = true;
            } else {
                z = false;
            }
            jk3Var.d(z, true);
        }
        a0aVar.f();
        jk3 jk3Var2 = a0aVar.V;
        if (jk3Var2 != null) {
            jk3Var2.c();
        }
    }

    @Override
    public final float p0() {
        return 0.0f;
    }

    @Override
    public final int q() {
        return 0;
    }

    @Override
    public final boolean q0(int i) {
        lq6 M = ((ChatAttachAlertPhotoLayout) this.b).H.M(i);
        if (M != null && ChatAttachAlertPhotoLayout.z1.containsKey(Integer.valueOf(M.C))) {
            return true;
        }
        return false;
    }

    @Override
    public final void s(boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        chatAttachAlertPhotoLayout.M = z ? (byte) 1 : (byte) 0;
        chatAttachAlertPhotoLayout.F.g1(true);
    }

    @Override
    public final void t(boolean z) {
        fn0 fn0Var = ((z71) this.b).U;
        if (fn0Var != null && fn0Var.f != z) {
            fn0Var.a(z, true);
        }
    }

    @Override
    public final void t0() {
        ((x43) this.b).e.invalidate();
    }

    @Override
    public final void u(jh5 jh5Var) {
        nz6 nz6Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) nz6Var.b;
        if (handler != null) {
            handler.post(new m40(nz6Var, jh5Var, (byte) 0));
        }
    }

    @Override
    public final void u0() {
        try {
            Intent intent = new Intent();
            intent.setType("video/*");
            intent.setAction("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.sizeLimit", 2097152000L);
            Intent intent2 = new Intent("android.intent.action.PICK");
            intent2.setType("image/*");
            Intent createChooser = Intent.createChooser(intent2, null);
            createChooser.putExtra("android.intent.extra.INITIAL_INTENTS", new Intent[]{intent});
            ((zv1) this.b).startActivityForResult(createChooser, 1);
        } catch (Exception e2) {
            fd4.g(e2, true);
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
    public final View w0() {
        return (zqc) this.b;
    }

    @Override
    public final boolean x0(d47 d47Var) {
        switch (this.a) {
            case 4:
                b9 b9Var = (b9) this.b;
                if (d47Var != b9Var.c) {
                    h47 h47Var = ((ahb) d47Var).A;
                    w47 w47Var = b9Var.e;
                    if (w47Var != null) {
                        return w47Var.x0(d47Var);
                    }
                }
                return false;
            default:
                Window.Callback callback = ((bq) this.b).f.getCallback();
                if (callback != null) {
                    callback.onMenuOpened(108, d47Var);
                    return true;
                }
                return true;
        }
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        switch (this.a) {
            case 3:
                b1 b1Var = (b1) this.b;
                b1Var.n1(i, i2, z);
                b1Var.dismiss();
                return;
            default:
                hm.d3(new ze(this, i, (byte) 6), 50L);
                return;
        }
    }

    @Override
    public final boolean y0() {
        return true;
    }

    @Override
    public final void z() {
        ((FfmpegAudioRenderer) this.b).h0 = true;
    }

    @Override
    public final boolean z0() {
        return false;
    }

    @Override
    public final void C() {
    }

    @Override
    public final void S() {
    }

    @Override
    public final void Y0() {
    }

    @Override
    public final void e() {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void s0() {
    }

    @Override
    public final void x() {
    }

    @Override
    public final void B0(int i) {
    }

    @Override
    public final void F0(boolean z) {
    }

    @Override
    public final void K(View view) {
    }

    @Override
    public final void M(View view) {
    }

    @Override
    public final void Q(yg8 yg8Var) {
    }

    @Override
    public final void S0(boolean z) {
    }

    @Override
    public final void U(float f2) {
    }

    @Override
    public final void a(float f2) {
    }

    @Override
    public final void a0(int i) {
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
    public final void m0(View view) {
    }

    @Override
    public final void E(boolean z, boolean z2) {
    }

    @Override
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
    }

    @Override
    public final void r0(int i, ArrayList arrayList) {
    }

    public tp9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public tp9(um5 um5Var) {
        this.a = (byte) 10;
        hze.h(um5Var);
        this.b = um5Var;
    }

    public tp9(byte b, boolean z) {
        this.a = b;
    }

    @Override
    public final void v0(Canvas canvas, int i, int i2) {
    }
}
