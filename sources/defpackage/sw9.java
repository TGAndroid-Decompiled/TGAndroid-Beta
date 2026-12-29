package defpackage;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.RectF;
import android.os.Build;
import android.os.Handler;
import android.os.Process;
import android.provider.Settings;
import android.text.SpannableStringBuilder;
import android.util.Log;
import android.view.View;
import android.view.Window;
import androidx.media3.decoder.ffmpeg.FfmpegAudioRenderer;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.k;
import org.telegram.ui.l;
public final class sw9 implements ok, ia7, lw0, v08, a5a, bc1, v8a, j97, ak1, ud5, lc4, me9, br2, d43, y53, x50 {
    public static sw9 c;
    public static final tw9 d = new tw9(0, 0, 0, false, false);
    public static final Object e = new Object();
    public static volatile sw9 f;
    public final byte a;
    public Object b;

    public sw9(int i, int i2, int[] iArr) {
        this.a = (byte) 9;
        my5[] my5VarArr = new my5[(iArr.length / 2) + 1];
        this.b = my5VarArr;
        my5 my5Var = new my5(i, i2);
        int i3 = 0;
        my5VarArr[0] = my5Var;
        while (i3 < iArr.length / 2) {
            int i4 = i3 + 1;
            int i5 = i3 << 1;
            ((my5[]) this.b)[i4] = new my5(iArr[i5], iArr[i5 + 1]);
            i3 = i4;
        }
    }

    public static synchronized sw9 I0() {
        sw9 sw9Var;
        synchronized (sw9.class) {
            sw9Var = c;
            if (sw9Var == null) {
                sw9Var = new sw9((byte) 0, false);
                c = sw9Var;
            }
        }
        return sw9Var;
    }

    public static sw9 J0(Context context) {
        sw9 sw9Var;
        synchronized (e) {
            if (f == null) {
                Context applicationContext = context.getApplicationContext();
                sw9 sw9Var2 = new sw9((byte) 1, false);
                ey3 ey3Var = new ey3((byte) 17, false);
                ey3Var.b = applicationContext;
                ey3Var.c = applicationContext.getContentResolver();
                sw9Var2.b = ey3Var;
                f = sw9Var2;
            }
            sw9Var = f;
        }
        return sw9Var;
    }

    public static sw9 M0(int i) {
        boolean z;
        Point point = nm.q;
        int i2 = (int) (point.x * 0.5f);
        int i3 = (int) (point.y * 0.5f);
        if (i2 == i3) {
            return new sw9(i2, i3, new int[0]);
        }
        if (i == 3) {
            return new sw9(i2, i3, new int[]{i3, i2});
        }
        boolean z2 = true;
        if (i == 1) {
            z = true;
        } else {
            z = false;
        }
        if (i2 >= i3) {
            z2 = false;
        }
        if (z == z2) {
            return new sw9(i2, i3, new int[0]);
        }
        return new sw9(i3, i2, new int[0]);
    }

    @Override
    public final void A(long j) {
        ((gq2) this.b).presentFragment(yv1.ra(j));
    }

    @Override
    public final void A0(long j, int i, long j2) {
        c57 c57Var = ((FfmpegAudioRenderer) this.b).N;
        Handler handler = (Handler) c57Var.b;
        if (handler != null) {
            handler.post(new n50(c57Var, i, j, j2, (byte) 0));
        }
    }

    @Override
    public final void B(View view, af9 af9Var, boolean z, boolean z2) {
        sf2 sf2Var = (sf2) this.b;
        sf2Var.a.Hb(null, sf2Var.e, sf2Var.b, view, 0.0f, 0.0f, af9Var, false, z, z2, false);
        nm.h3(new wa2(this, (byte) 4));
    }

    @Override
    public final void C(int i, int i2, boolean z) {
        a1 a1Var = (a1) this.b;
        a1Var.i1(i, i2, z);
        a1Var.dismiss();
    }

    @Override
    public final int C0() {
        return ((ChatAttachAlertPhotoLayout) this.b).a1;
    }

    @Override
    public final void D(String str) {
        hx0 hx0Var = (hx0) this.b;
        try {
            hx0Var.T = System.currentTimeMillis();
            hx0Var.v("qr_text_received", new JSONObject().put("data", str));
        } catch (JSONException e2) {
            ug4.g(e2, true);
        }
    }

    @Override
    public final void D0(boolean z) {
        ((vof) this.b).setLanguagePillHidden(z);
    }

    @Override
    public final void E() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ((ChatAttachAlertPhotoLayout) this.b).T0();
    }

    @Override
    public final void E0(int i, boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        w22 w22Var = chatAttachAlertPhotoLayout.d;
        h72 h72Var = chatAttachAlertPhotoLayout.V;
        r62 r62Var = chatAttachAlertPhotoLayout.T;
        if (z) {
            int i2 = i - chatAttachAlertPhotoLayout.c1;
            SharedPreferences.Editor edit = mk7.g1().edit();
            if (i2 == 0) {
                edit.remove("attachGridColumnsChange");
            } else {
                edit.putInt("attachGridColumnsChange", i2);
            }
            edit.apply();
        }
        int childCount = r62Var.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = r62Var.getChildAt(i3);
            if ((childAt instanceof ei8) && (childAt.getTag() instanceof Integer)) {
                h72Var.L((ei8) childAt, ((Integer) childAt.getTag()).intValue());
            }
        }
        if (h72Var.b() > 30 && w22Var.V0) {
            chatAttachAlertPhotoLayout.g0(1.0f);
        }
        chatAttachAlertPhotoLayout.W0();
        chatAttachAlertPhotoLayout.m0();
        w22Var.q1(chatAttachAlertPhotoLayout, 0);
        chatAttachAlertPhotoLayout.i0();
        r62Var.invalidate();
        chatAttachAlertPhotoLayout.o();
        chatAttachAlertPhotoLayout.T0();
    }

    @Override
    public final void F() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        boolean z = ChatAttachAlertPhotoLayout.T1;
        chatAttachAlertPhotoLayout.W0();
        chatAttachAlertPhotoLayout.o();
    }

    @Override
    public final qt0 F0() {
        return null;
    }

    @Override
    public final void G(int i, float f2, float f3, mc4 mc4Var) {
        ((ma2) this.b).r0(f2);
    }

    @Override
    public final void G0(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        zk0 zk0Var = (zk0) this.b;
        if (charSequence != null) {
            if (zk0Var.S()) {
                zk0Var.X(charSequence);
            }
            kl0 kl0Var = zk0Var.p0;
            mr7 mr7Var = kl0Var.q;
            if (mr7Var == null) {
                mr7Var = new mr7();
                kl0Var.q = mr7Var;
            }
            kl0.f(mr7Var, null);
        }
    }

    @Override
    public final void H() {
        k kVar = (k) this.b;
        l lVar = kVar.P;
        ay ayVar = lVar.O;
        if (ayVar != null) {
            if (!ayVar.h) {
                ayVar.h = true;
                ayVar.release();
                ayVar.O.p();
            }
        } else if (lVar.y0[0] == kVar) {
            lVar.D();
        }
    }

    @Override
    public final void I(float f2, float f3, int i, int i2) {
        int i3;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        h72 h72Var = chatAttachAlertPhotoLayout.V;
        h72Var.b();
        int i4 = chatAttachAlertPhotoLayout.a1;
        boolean z = h72Var.f;
        chatAttachAlertPhotoLayout.a1 = i;
        h72Var.b();
        boolean z2 = h72Var.f;
        s22 s22Var = chatAttachAlertPhotoLayout.b1;
        s22Var.b(chatAttachAlertPhotoLayout.g1, nm.M(2.0f), i, chatAttachAlertPhotoLayout.t0(i));
        chatAttachAlertPhotoLayout.Z0 = s22Var.c;
        s32 s32Var = chatAttachAlertPhotoLayout.U;
        s32Var.x1(i);
        int i5 = s22Var.d;
        int i6 = s22Var.e;
        r62 r62Var = chatAttachAlertPhotoLayout.T;
        if (r62Var.getPaddingLeft() != i5 || r62Var.getPaddingRight() != i6) {
            r62Var.setPadding(i5, r62Var.getPaddingTop(), i6, r62Var.getPaddingBottom());
        }
        if (i4 != i) {
            if (z) {
                if (z2) {
                    h72Var.j(i4, i);
                } else {
                    h72Var.s(i4);
                }
            } else if (z2) {
                h72Var.i(i);
            }
        }
        int y0 = chatAttachAlertPhotoLayout.y0(i, chatAttachAlertPhotoLayout.Z0, chatAttachAlertPhotoLayout.h1);
        if (y0 != chatAttachAlertPhotoLayout.b0) {
            chatAttachAlertPhotoLayout.b0 = y0;
            h72Var.g(h72Var.b() - 1);
        }
        boolean z3 = h72Var.e;
        if (i2 >= 0) {
            i3 = (z3 ? 1 : 0) + (chatAttachAlertPhotoLayout.E1 ? 1 : 0) + i2;
        } else if (i2 <= -3) {
            i3 = (z3 ? 1 : 0) + ((-3) - i2);
        } else {
            f3 = f2 - chatAttachAlertPhotoLayout.d1.c.m;
            i3 = 0;
        }
        if (i3 > 0 && z2 && i3 >= i) {
            i3++;
        }
        s32Var.g1(i3, Math.round(f3) - r62Var.getPaddingTop());
    }

    @Override
    public final boolean J() {
        return true;
    }

    @Override
    public final boolean K(float f2) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        r62 r62Var = chatAttachAlertPhotoLayout.T;
        if (chatAttachAlertPhotoLayout.K0 && !chatAttachAlertPhotoLayout.k1 && chatAttachAlertPhotoLayout.o1 != null && chatAttachAlertPhotoLayout.g1 > 0 && !chatAttachAlertPhotoLayout.q0 && !chatAttachAlertPhotoLayout.s0 && !chatAttachAlertPhotoLayout.f0) {
            w22 w22Var = chatAttachAlertPhotoLayout.d;
            if (!w22Var.Q && w22Var.K1 == chatAttachAlertPhotoLayout && w22Var.L1 == null && r62Var.getTranslationY() == 0.0f && !r62Var.getFastScroll().n && !r62Var.getFastScroll().p0 && !PhotoViewer.s0().W0()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean K0(e67 e67Var) {
        ey3 ey3Var = (ey3) this.b;
        h67 h67Var = e67Var.a;
        ey3Var.getClass();
        int i = h67Var.c;
        String str = h67Var.a;
        try {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 != 23 || !str.equals("android.media.session.MediaController")) {
                ApplicationInfo applicationInfo = ((Context) ey3Var.b).getPackageManager().getApplicationInfo(str, 0);
                if (applicationInfo != null) {
                    if (i2 < 28) {
                        i = applicationInfo.uid;
                    }
                    if (i != 1000 && i != Process.myUid() && !ey3Var.x(h67Var, "android.permission.STATUS_BAR_SERVICE") && !ey3Var.x(h67Var, "android.permission.MEDIA_CONTENT_CONTROL")) {
                        String string = Settings.Secure.getString((ContentResolver) ey3Var.c, "enabled_notification_listeners");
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
            tgg.b("MediaSessionManager", "Package " + str + " doesn't exist");
            return false;
        }
    }

    @Override
    public final boolean L() {
        return false;
    }

    @Override
    public final void L0(RectF rectF) {
        rectF.set(((vof) this.b).W);
    }

    @Override
    public final void M(ach achVar) {
        c57 c57Var = ((FfmpegAudioRenderer) this.b).N;
        Handler handler = (Handler) c57Var.b;
        if (handler != null) {
            handler.post(new o50(c57Var, achVar, (byte) 1));
        }
    }

    @Override
    public final void O() {
        boolean z;
        gq2 gq2Var = (gq2) this.b;
        fo0 fo0Var = gq2Var.a;
        cr2 cr2Var = gq2Var.w;
        if (cr2Var.n && cr2Var.l == 0) {
            z = true;
        } else {
            z = false;
        }
        fo0Var.a(z, true);
        gq2Var.d.j3.O(true);
    }

    public final void O0(long j) {
        boolean z;
        sd3 sd3Var = (sd3) this.b;
        db4 db4Var = sd3Var.o;
        if (j < 0 && j != -9223372036854775807L) {
            z = false;
        } else {
            z = true;
        }
        wyh.f(z);
        db4Var.b = j;
        l1f l1fVar = sd3Var.q;
        l1fVar.getClass();
        l1fVar.e();
        l1fVar.i.d(null, 4, 0, 0).b();
    }

    @Override
    public final void R() {
        ((FfmpegAudioRenderer) this.b).u();
    }

    @Override
    public final Paint.FontMetricsInt S() {
        return ((fd1) this.b).f.getEditText().getPaint().getFontMetricsInt();
    }

    @Override
    public final boolean T(String str, ub1 ub1Var) {
        return false;
    }

    @Override
    public final void U() {
        int i;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        r62 r62Var = chatAttachAlertPhotoLayout.T;
        boolean z = ChatAttachAlertPhotoLayout.T1;
        w22 w22Var = chatAttachAlertPhotoLayout.d;
        if (!w22Var.m() && !w22Var.o()) {
            i = 3;
        } else {
            i = 4;
        }
        chatAttachAlertPhotoLayout.c1 = i;
        jg9 fastScroll = r62Var.getFastScroll();
        if (fastScroll.getAlpha() > 0.0f) {
            chatAttachAlertPhotoLayout.g0(0.0f);
            chatAttachAlertPhotoLayout.J1.addListener(new u5(this, fastScroll, (byte) 16));
        } else {
            fastScroll.setIsVisible(false);
        }
        chatAttachAlertPhotoLayout.h0();
        int childCount = r62Var.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = r62Var.getChildAt(i2);
            if (childAt instanceof ei8) {
                childAt.setClipToOutline(false);
            }
        }
        r62Var.invalidate();
        chatAttachAlertPhotoLayout.o();
    }

    public final void U0(w89 w89Var, Thread thread, Throwable th) {
        u03 u03Var = (u03) this.b;
        synchronized (u03Var) {
            String str = "Handling uncaught exception \"" + th + "\" from thread " + thread.getName();
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
            vih.a();
            try {
                try {
                    zbf.a(((e23) u03Var.e.b).b(new s03(u03Var, System.currentTimeMillis(), th, thread, w89Var)));
                } catch (TimeoutException unused) {
                    Log.e("FirebaseCrashlytics", "Cannot send reports. Timed out while fetching settings.", null);
                }
            } catch (Exception e2) {
                Log.e("FirebaseCrashlytics", "Error handling uncaught exception", e2);
            }
        }
    }

    @Override
    public final void V(float f2, int i) {
        ma2 ma2Var = (ma2) this.b;
        ma2Var.c.setLayerType(0, null);
        if (f2 == 0.0f && !ma2Var.S) {
            ma2Var.c.setVisibility(4);
            if (Build.MODEL.toLowerCase().startsWith("zte") && Build.VERSION.SDK_INT <= 28) {
                ma2Var.I.setFocusableInTouchMode(false);
            }
        }
        ex7.e().k(ex7.m1, 512);
    }

    public final JSONObject V0() {
        FileInputStream fileInputStream;
        JSONObject jSONObject;
        FileInputStream fileInputStream2 = null;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Checking for cached settings...", null);
        }
        try {
            File file = (File) this.b;
            if (file.exists()) {
                fileInputStream = new FileInputStream(file);
                try {
                    try {
                        jSONObject = new JSONObject(fp2.l(fileInputStream));
                        fileInputStream2 = fileInputStream;
                    } catch (Exception e2) {
                        e = e2;
                        Log.e("FirebaseCrashlytics", "Failed to fetch cached settings", e);
                        fp2.b(fileInputStream, "Error while closing settings cache file.");
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileInputStream2 = fileInputStream;
                    fp2.b(fileInputStream2, "Error while closing settings cache file.");
                    throw th;
                }
            } else {
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", "Settings file does not exist.", null);
                }
                jSONObject = null;
            }
            fp2.b(fileInputStream2, "Error while closing settings cache file.");
            return jSONObject;
        } catch (Exception e3) {
            e = e3;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            fp2.b(fileInputStream2, "Error while closing settings cache file.");
            throw th;
        }
    }

    @Override
    public final void W(Exception exc) {
        tgg.e("DecoderAudioRenderer", "Audio sink error", exc);
        c57 c57Var = ((FfmpegAudioRenderer) this.b).N;
        Handler handler = (Handler) c57Var.b;
        if (handler != null) {
            handler.post(new l50(c57Var, exc, (byte) 1));
        }
    }

    @Override
    public final void X(int i, boolean z) {
        ((k) this.b).g(i, z);
    }

    @Override
    public final void Y() {
        ((ChatAttachAlertPhotoLayout) this.b).T.P0(true);
    }

    @Override
    public final View Z0() {
        return (vof) this.b;
    }

    @Override
    public final void a(float f2) {
        byte b = this.a;
    }

    @Override
    public final void b(int i, boolean z) {
        switch (this.a) {
            case 11:
                hq0 hq0Var = ((cq0) this.b).d;
                hq0Var.h0 = i;
                hq0Var.R0(true);
                return;
            default:
                hi1 hi1Var = ((fi1) this.b).f;
                hi1Var.H = i;
                hi1Var.d(true);
                return;
        }
    }

    @Override
    public final void c(int i) {
        c57 c57Var = ((FfmpegAudioRenderer) this.b).N;
        Handler handler = (Handler) c57Var.b;
        if (handler != null) {
            handler.post(new xe(c57Var, i, (byte) 5));
        }
    }

    @Override
    public final void c0() {
        ((FfmpegAudioRenderer) this.b).e0 = true;
    }

    @Override
    public final void close() {
        ((gq2) this.b).finishFragment();
    }

    @Override
    public final int d(View view) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        return ((ChatAttachAlertPhotoLayout) this.b).b1(view);
    }

    @Override
    public final int d0(Object obj) {
        if (obj instanceof py4) {
            my4 my4Var = ((ChatAttachAlertPhotoLayout) this.b).o1;
            if (my4Var != null) {
                py4 py4Var = (py4) obj;
                py4[] py4VarArr = my4Var.e;
                for (int i = 0; i < py4VarArr.length; i++) {
                    py4 py4Var2 = py4VarArr[i];
                    if (py4Var2 == py4Var || py4Var2.d(py4Var)) {
                        return ChatAttachAlertPhotoLayout.U1.size() + i;
                    }
                }
                return Integer.MIN_VALUE;
            }
            return Integer.MIN_VALUE;
        }
        int indexOf = ChatAttachAlertPhotoLayout.U1.indexOf(obj);
        if (indexOf >= 0) {
            return indexOf;
        }
        return Integer.MIN_VALUE;
    }

    @Override
    public final void e(p97 p97Var, boolean z) {
        switch (this.a) {
            case 3:
                if (p97Var instanceof nob) {
                    ((nob) p97Var).z.k().c(false);
                }
                ia7 ia7Var = ((c9) this.b).e;
                if (ia7Var != null) {
                    ia7Var.e(p97Var, z);
                    return;
                }
                return;
            default:
                ((nq) this.b).g(p97Var);
                return;
        }
    }

    @Override
    public final void e0(ach achVar) {
        c57 c57Var = ((FfmpegAudioRenderer) this.b).N;
        Handler handler = (Handler) c57Var.b;
        if (handler != null) {
            handler.post(new o50(c57Var, achVar, (byte) 0));
        }
    }

    @Override
    public final void f() {
        byte b = this.a;
    }

    @Override
    public final int f0() {
        return 0;
    }

    @Override
    public final CharSequence getContentDescription() {
        return " ";
    }

    @Override
    public final void h(boolean z) {
        c57 c57Var = ((FfmpegAudioRenderer) this.b).N;
        Handler handler = (Handler) c57Var.b;
        if (handler != null) {
            handler.post(new s9f(c57Var, z, (byte) 3));
        }
    }

    @Override
    public final boolean i() {
        int topScrollOffset;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        ci9 N = chatAttachAlertPhotoLayout.T.N(0);
        if (N != null) {
            int top = N.a.getTop();
            topScrollOffset = chatAttachAlertPhotoLayout.getTopScrollOffset();
            if (top > topScrollOffset) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void j() {
        ay ayVar = ((k) this.b).P.O;
        if (ayVar != null) {
            ayVar.a(true);
        }
    }

    @Override
    public final void m0() {
        ((o53) this.b).e.invalidate();
    }

    @Override
    public final void n(long j) {
        FfmpegAudioRenderer ffmpegAudioRenderer = (FfmpegAudioRenderer) this.b;
        ffmpegAudioRenderer.l0 = true;
        c57 c57Var = ffmpegAudioRenderer.N;
        Handler handler = (Handler) c57Var.b;
        if (handler != null) {
            handler.post(new tu(c57Var, j, (byte) 2));
        }
    }

    @Override
    public final boolean n0() {
        return false;
    }

    @Override
    public final void o(boolean z, float f2) {
        lme lmeVar = (lme) ((u01) this.b);
        int i = (int) (yle.q * 100.0f);
        int i2 = (int) (f2 * 100.0f);
        yle.q = f2;
        if (i != i2) {
            ThemeActivity themeActivity = lmeVar.f.e;
            mg9 mg9Var = (mg9) themeActivity.b.N(themeActivity.j0);
            if (mg9Var != null) {
                ((fje) mg9Var.a).setText(fj6.a0("AutoNightBrightnessInfo", null, 2131753748, Integer.valueOf((int) (yle.q * 100.0f))));
            }
            yle.B(true);
        }
    }

    @Override
    public final void onDismiss() {
        hx0 hx0Var = (hx0) this.b;
        hx0Var.v("scan_qr_popup_closed", null);
        hx0Var.l0 = false;
    }

    @Override
    public final void onResult(Object obj) {
        a33 a33Var = (a33) obj;
        a33Var.getClass();
        mc1 mc1Var = (mc1) this.b;
        if (mc1Var.r() instanceof mw7) {
            mc1Var.resumeWith(a33Var);
        }
    }

    @Override
    public final void p0(xd5 xd5Var) {
        int i;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        s22 s22Var = chatAttachAlertPhotoLayout.f1;
        h72 h72Var = chatAttachAlertPhotoLayout.V;
        h72Var.b();
        boolean z = h72Var.e;
        boolean z2 = false;
        if (z && chatAttachAlertPhotoLayout.j1) {
            i = nm.M(56.0f);
        } else {
            i = 0;
        }
        boolean z3 = chatAttachAlertPhotoLayout.E1;
        int max = Math.max(0, h72Var.s - h72Var.r);
        if (z && !chatAttachAlertPhotoLayout.j1) {
            z2 = true;
        }
        int paddingBottom = chatAttachAlertPhotoLayout.T.getPaddingBottom();
        xd5Var.j = z2;
        xd5Var.k = z3;
        xd5Var.l = max;
        xd5Var.m = i;
        xd5Var.n = paddingBottom;
        int i2 = xd5Var.a;
        while (i2 <= xd5Var.b) {
            s22Var.b(chatAttachAlertPhotoLayout.g1, nm.M(2.0f), i2, chatAttachAlertPhotoLayout.t0(i2));
            int i3 = s22Var.c;
            int i4 = s22Var.b;
            int i5 = s22Var.d;
            int i6 = s22Var.a;
            int i7 = i2;
            xd5Var.p(i7, i3, i3, i4, i5, oq1.i(i6, 1, i4, i3 * i6), chatAttachAlertPhotoLayout.y0(i2, i3, chatAttachAlertPhotoLayout.h1));
            i2 = i7 + 1;
        }
    }

    @Override
    public final Object q(int i) {
        if (i >= 0) {
            ArrayList arrayList = ChatAttachAlertPhotoLayout.U1;
            int size = arrayList.size();
            if (i < size) {
                return arrayList.get(i);
            }
            int i2 = i - size;
            my4 my4Var = ((ChatAttachAlertPhotoLayout) this.b).o1;
            if (my4Var != null) {
                py4[] py4VarArr = my4Var.e;
                if (i2 < py4VarArr.length) {
                    return py4VarArr[i2];
                }
                return null;
            }
            return null;
        }
        return null;
    }

    @Override
    public final String q0() {
        return ((hx0) this.b).m0;
    }

    @Override
    public final void r(Object obj) {
        t23 t23Var = (t23) obj;
        t23Var.getClass();
        mc1 mc1Var = (mc1) this.b;
        if (mc1Var.r() instanceof mw7) {
            mc1Var.resumeWith(new bo9(t23Var));
        }
    }

    @Override
    public final float r0() {
        int topScrollOffset;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        topScrollOffset = chatAttachAlertPhotoLayout.getTopScrollOffset();
        return topScrollOffset + chatAttachAlertPhotoLayout.d1.c.m;
    }

    @Override
    public final boolean s0(int i, View view) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void t() {
        ((FfmpegAudioRenderer) this.b).k0 = true;
    }

    @Override
    public final String v(boolean z, boolean z2) {
        return "UNSUPPORTED";
    }

    @Override
    public final boolean x() {
        return false;
    }

    @Override
    public final void x0(int i, int i2, CharSequence charSequence, boolean z) {
        ad1 ad1Var = ((fd1) this.b).f;
        if (ad1Var == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ad1Var.getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                oz3.l(spannableStringBuilder, ad1Var.getEditText().getPaint().getFontMetricsInt(), false);
            }
            ad1Var.setText(spannableStringBuilder);
            ad1Var.setSelection(i + charSequence.length());
        } catch (Exception e2) {
            ug4.g(e2, true);
        }
    }

    @Override
    public final void y0() {
        k kVar = (k) this.b;
        l lVar = kVar.P;
        if (lVar.y0[0] == kVar) {
            lVar.D();
        }
    }

    @Override
    public final boolean z0(p97 p97Var) {
        switch (this.a) {
            case 3:
                c9 c9Var = (c9) this.b;
                if (p97Var != c9Var.c) {
                    t97 t97Var = ((nob) p97Var).A;
                    ia7 ia7Var = c9Var.e;
                    if (ia7Var != null) {
                        return ia7Var.z0(p97Var);
                    }
                }
                return false;
            default:
                Window.Callback callback = ((nq) this.b).f.getCallback();
                if (callback != null) {
                    callback.onMenuOpened(108, p97Var);
                    return true;
                }
                return true;
        }
    }

    private final void S0() {
    }

    private final void T0() {
    }

    @Override
    public final void b0() {
    }

    @Override
    public final void g() {
    }

    @Override
    public final void i1() {
    }

    @Override
    public final void j0() {
    }

    @Override
    public final void l() {
    }

    @Override
    public final void o0() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void y() {
    }

    private final void P0(float f2) {
    }

    private final void R0(float f2) {
    }

    @Override
    public final void B0(boolean z) {
    }

    @Override
    public final void H0(String str) {
    }

    @Override
    public final void N(boolean z) {
    }

    @Override
    public final void N0(yp7 yp7Var) {
    }

    @Override
    public final void Q(int i) {
    }

    @Override
    public final void Q0(boolean z) {
    }

    @Override
    public final void Z(boolean z) {
    }

    @Override
    public final void i0(int i) {
    }

    @Override
    public final void k0(boolean z) {
    }

    @Override
    public final void m(TLRPC.Document document) {
    }

    @Override
    public final void p(String str) {
    }

    @Override
    public final void s(ArrayList arrayList) {
    }

    @Override
    public final void u0(boolean z) {
    }

    @Override
    public final void v0(int i) {
    }

    @Override
    public final void w0(boolean z) {
    }

    @Override
    public final void z(boolean z) {
    }

    public sw9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public sw9(bi4 bi4Var) {
        this.a = (byte) 14;
        this.b = new File((File) bi4Var.c, "com.crashlytics.settings.json");
    }

    public sw9(byte b, boolean z) {
        this.a = b;
    }

    public sw9(byte b) {
        this.a = b;
        switch (b) {
            case 7:
                this.b = new AtomicInteger(0);
                return;
            default:
                this.b = new c57[vk.values().length];
                return;
        }
    }

    @Override
    public final void g0(TLRPC.TL_document tL_document, String str, Object obj) {
    }

    @Override
    public final void k(c7c c7cVar, String str, TLObject tLObject) {
    }

    @Override
    public final void l0(int i, int i2, boolean z) {
    }

    @Override
    public final void t0(ntb ntbVar, boolean z, int i) {
    }

    @Override
    public final void u(k2d k2dVar, String str, ArrayList arrayList) {
    }

    @Override
    public final void h0(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4) {
    }

    @Override
    public final void a0(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }

    @Override
    public final void P(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4, String str2) {
    }
}
