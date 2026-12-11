package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.SpannableStringBuilder;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.media3.decoder.ffmpeg.FfmpegAudioRenderer;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.FileInputStream;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ThemeActivity;
public class no6 implements ty7, pr, pc6, vb1, k6a, f77, ne9, ssa, lw5, cg9, dr2, n43, h63, c50, f3a, am8, pe9, ymc {
    public static no6 c;
    public final Object a;
    public static final Object b = new Object();
    public static final d1f d = new d1f((byte) 1);

    public no6(byte b2) {
        r7f r7fVar;
        switch (b2) {
            case 2:
                if (Build.VERSION.SDK_INT >= 26) {
                    this.a = new w4(this);
                    return;
                } else {
                    this.a = new w4(this);
                    return;
                }
            case 23:
                this.a = new ConcurrentHashMap(16);
                return;
            default:
                try {
                    r7fVar = (r7f) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    r7fVar = d;
                }
                r7f[] r7fVarArr = {d1f.b, r7fVar};
                ?? obj = new Object();
                obj.a = r7fVarArr;
                Charset charset = t1f.a;
                this.a = obj;
                return;
        }
    }

    public static no6 P0() {
        no6 no6Var;
        synchronized (b) {
            no6Var = c;
            if (no6Var == null) {
                HandlerThread handlerThread = new HandlerThread("MLHandler", 9);
                handlerThread.start();
                no6 no6Var2 = new no6(handlerThread.getLooper());
                c = no6Var2;
                no6Var = no6Var2;
            }
        }
        return no6Var;
    }

    public static Task U0(Callable callable) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        gwb.c(1, new jzd(callable, taskCompletionSource, (byte) 18));
        return taskCompletionSource.getTask();
    }

    @Override
    public final void A(String str) {
        zw0 zw0Var = (zw0) this.a;
        try {
            zw0Var.Q = System.currentTimeMillis();
            zw0Var.v("qr_text_received", new JSONObject().put("data", str));
        } catch (JSONException e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final boolean A0(int i) {
        vt6 M = ((ChatAttachAlertPhotoLayout) this.a).S.M(i);
        if (M != null && ChatAttachAlertPhotoLayout.L1.containsKey(Integer.valueOf(M.C))) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean A1(int i) {
        if (i == ((v4a) this.a).e0) {
            return true;
        }
        return false;
    }

    @Override
    public final void B() {
        ((FfmpegAudioRenderer) this.a).h0 = true;
    }

    @Override
    public final boolean C(int i) {
        if (((ChatAttachAlertPhotoLayout) this.a).S.d(i) == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void D(Object obj) {
        b33 b33Var = (b33) obj;
        b33Var.getClass();
        gc1 gc1Var = (gc1) this.a;
        if (gc1Var.r() instanceof au7) {
            gc1Var.resumeWith(new ul9(b33Var));
        }
    }

    @Override
    public final vn6 D0() {
        return null;
    }

    @Override
    public final kbd F0(View view, kbd kbdVar) {
        boolean z;
        kbd kbdVar2;
        int b2;
        int c2;
        boolean z2;
        int color;
        int d2 = kbdVar.d();
        aq aqVar = (aq) this.a;
        Context context = aqVar.e;
        int d3 = kbdVar.d();
        ActionBarContextView actionBarContextView = aqVar.E;
        int i = 8;
        if (actionBarContextView != null && (actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) aqVar.E.getLayoutParams();
            boolean z3 = true;
            if (aqVar.E.isShown()) {
                if (aqVar.m0 == null) {
                    aqVar.m0 = new Rect();
                    aqVar.n0 = new Rect();
                }
                Rect rect = aqVar.m0;
                Rect rect2 = aqVar.n0;
                rect.set(kbdVar.b(), kbdVar.d(), kbdVar.c(), kbdVar.a());
                ViewGroup viewGroup = aqVar.K;
                Method method = mrc.a;
                if (method != null) {
                    try {
                        method.invoke(viewGroup, rect, rect2);
                    } catch (Exception e) {
                        Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e);
                    }
                }
                int i2 = rect.top;
                int i3 = rect.left;
                int i4 = rect.right;
                ViewGroup viewGroup2 = aqVar.K;
                WeakHashMap weakHashMap = qpc.a;
                kbd a = jpc.a(viewGroup2);
                if (a == null) {
                    c2 = 0;
                    b2 = 0;
                } else {
                    b2 = a.b();
                    c2 = a.c();
                }
                if (marginLayoutParams.topMargin == i2 && marginLayoutParams.leftMargin == i3 && marginLayoutParams.rightMargin == i4) {
                    z2 = false;
                } else {
                    marginLayoutParams.topMargin = i2;
                    marginLayoutParams.leftMargin = i3;
                    marginLayoutParams.rightMargin = i4;
                    z2 = true;
                }
                if (i2 > 0 && aqVar.M == null) {
                    View view2 = new View(context);
                    aqVar.M = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = b2;
                    layoutParams.rightMargin = c2;
                    aqVar.K.addView(aqVar.M, -1, layoutParams);
                } else {
                    View view3 = aqVar.M;
                    if (view3 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view3.getLayoutParams();
                        int i5 = marginLayoutParams2.height;
                        int i6 = marginLayoutParams.topMargin;
                        if (i5 != i6 || marginLayoutParams2.leftMargin != b2 || marginLayoutParams2.rightMargin != c2) {
                            marginLayoutParams2.height = i6;
                            marginLayoutParams2.leftMargin = b2;
                            marginLayoutParams2.rightMargin = c2;
                            aqVar.M.setLayoutParams(marginLayoutParams2);
                        }
                    }
                }
                View view4 = aqVar.M;
                if (view4 == null) {
                    z3 = false;
                }
                if (z3 && view4.getVisibility() != 0) {
                    View view5 = aqVar.M;
                    if ((view5.getWindowSystemUiVisibility() & 8192) != 0) {
                        color = context.getColor(2131099654);
                    } else {
                        color = context.getColor(2131099653);
                    }
                    view5.setBackgroundColor(color);
                }
                if (!aqVar.R && z3) {
                    d3 = 0;
                }
                z = z3;
                z3 = z2;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z = false;
            } else {
                z = false;
                z3 = false;
            }
            if (z3) {
                aqVar.E.setLayoutParams(marginLayoutParams);
            }
        } else {
            z = false;
        }
        View view6 = aqVar.M;
        if (view6 != null) {
            if (z) {
                i = 0;
            }
            view6.setVisibility(i);
        }
        if (d2 != d3) {
            kbdVar2 = kbdVar.f(kbdVar.b(), d3, kbdVar.c(), kbdVar.a());
        } else {
            kbdVar2 = kbdVar;
        }
        return qpc.i(view, kbdVar2);
    }

    @Override
    public final boolean G() {
        tx3 tx3Var = (tx3) this.a;
        if (tx3Var.J1 == tx3Var.h1 && tx3Var.t1 && "inapp".equals(li7.s1(tx3Var.a).n4.S0.f)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean H(boolean z, float f, t6a t6aVar) {
        return false;
    }

    @Override
    public final boolean H0() {
        return true;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final void I0(int i, int i2, CharSequence charSequence, boolean z) {
        uc1 uc1Var = ((ad1) this.a).f;
        if (uc1Var == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(uc1Var.getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                ay3.l(spannableStringBuilder, uc1Var.getEditText().getPaint().getFontMetricsInt(), false);
            }
            uc1Var.setText(spannableStringBuilder);
            uc1Var.setSelection(i + charSequence.length());
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void J(long j) {
        ((hq2) this.a).presentFragment(hw1.ha(j));
    }

    @Override
    public final void J0(long j, int i, long j2) {
        jj2 jj2Var = ((FfmpegAudioRenderer) this.a).K;
        Handler handler = (Handler) jj2Var.b;
        if (handler != null) {
            handler.post(new t40(jj2Var, i, j, j2, (byte) 0));
        }
    }

    @Override
    public final boolean K(String str, ob1 ob1Var) {
        return false;
    }

    @Override
    public final boolean K0() {
        return false;
    }

    @Override
    public final void L(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final View M(LaunchActivity launchActivity) {
        return null;
    }

    public v4 N0(int i) {
        return null;
    }

    public v4 O0(int i) {
        return null;
    }

    @Override
    public final void P(cl5 cl5Var) {
        jj2 jj2Var = ((FfmpegAudioRenderer) this.a).K;
        Handler handler = (Handler) jj2Var.b;
        if (handler != null) {
            handler.post(new u40(jj2Var, cl5Var, (byte) 1));
        }
    }

    public final void Q0() {
        ((qs4) this.a).d.R();
    }

    @Override
    public final View R() {
        return ((tx3) this.a).J1;
    }

    public final void R0(rd1 rd1Var, Thread thread, Throwable th) {
        b13 b13Var = (b13) this.a;
        synchronized (b13Var) {
            String str = "Handling uncaught exception \"" + th + "\" from thread " + thread.getName();
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
            sne.a();
            try {
                try {
                    clc.a(((m23) b13Var.e.b).b(new z03(b13Var, System.currentTimeMillis(), th, thread, rd1Var)));
                } catch (TimeoutException unused) {
                    Log.e("FirebaseCrashlytics", "Cannot send reports. Timed out while fetching settings.", null);
                }
            } catch (Exception e) {
                Log.e("FirebaseCrashlytics", "Error handling uncaught exception", e);
            }
        }
    }

    @Override
    public final boolean S() {
        return false;
    }

    public boolean S0(int i, int i2, Bundle bundle) {
        return false;
    }

    public final JSONObject T0() {
        FileInputStream fileInputStream;
        JSONObject jSONObject;
        FileInputStream fileInputStream2 = null;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Checking for cached settings...", null);
        }
        try {
            File file = (File) this.a;
            if (file.exists()) {
                fileInputStream = new FileInputStream(file);
                try {
                    try {
                        jSONObject = new JSONObject(ip2.l(fileInputStream));
                        fileInputStream2 = fileInputStream;
                    } catch (Exception e) {
                        e = e;
                        Log.e("FirebaseCrashlytics", "Failed to fetch cached settings", e);
                        ip2.b(fileInputStream, "Error while closing settings cache file.");
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileInputStream2 = fileInputStream;
                    ip2.b(fileInputStream2, "Error while closing settings cache file.");
                    throw th;
                }
            } else {
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", "Settings file does not exist.", null);
                }
                jSONObject = null;
            }
            ip2.b(fileInputStream2, "Error while closing settings cache file.");
            return jSONObject;
        } catch (Exception e2) {
            e = e2;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            ip2.b(fileInputStream2, "Error while closing settings cache file.");
            throw th;
        }
    }

    @Override
    public final int U() {
        return 0;
    }

    @Override
    public final void V() {
        ((x53) this.a).e.invalidate();
    }

    @Override
    public final vn6 W0() {
        return null;
    }

    @Override
    public final int X() {
        return ((tx3) this.a).K1;
    }

    @Override
    public final void X1(ArrayList arrayList) {
        boolean z;
        v4a v4aVar = (v4a) this.a;
        for (int i = 0; i < arrayList.size(); i++) {
            v4aVar.K.add(((e3a) arrayList.get(i)).a);
        }
        jl3 jl3Var = v4aVar.V;
        if (jl3Var != null) {
            if (v4aVar.E0 > 0) {
                z = true;
            } else {
                z = false;
            }
            jl3Var.d(z, false);
        }
        v4aVar.f();
    }

    @Override
    public final void Z() {
        boolean z;
        hq2 hq2Var = (hq2) this.a;
        on0 on0Var = hq2Var.a;
        er2 er2Var = hq2Var.w;
        if (er2Var.n && er2Var.l == 0) {
            z = true;
        } else {
            z = false;
        }
        on0Var.a(z, true);
        hq2Var.d.h3.O(true);
    }

    @Override
    public final boolean a0() {
        return false;
    }

    @Override
    public final void b() {
        g7d g7dVar = ((tx3) this.a).i1;
        if (g7dVar != null && g7dVar.x) {
            g7dVar.a.f0();
            g7dVar.n();
            g7dVar.g0.d(true, true);
        }
    }

    @Override
    public final boolean b0() {
        return false;
    }

    @Override
    public final boolean mo14c(float f, float f2, int i, View view) {
        kk4 kk4Var = (kk4) this.a;
        if (view instanceof wma) {
            kk4Var.f(((wma) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof zma) {
            kk4Var.f(((zma) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof rma) {
            kk4Var.f(((rma) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof zy2) {
            kk4Var.f(((zy2) view).getMessageObject(), view, 0);
            return true;
        } else {
            if (view instanceof xh3) {
                if (!kk4Var.p0.U()) {
                    xh3 xh3Var = (xh3) view;
                    if (xh3Var.Y(f)) {
                        kk4Var.j0.p(xh3Var);
                        return true;
                    }
                }
                kk4Var.f(((xh3) view).getMessage(), view, 0);
            }
            return true;
        }
    }

    @Override
    public final void c0() {
        ((FfmpegAudioRenderer) this.a).u();
    }

    @Override
    public final void close() {
        ((hq2) this.a).finishFragment();
    }

    @Override
    public final void d(int i) {
        jj2 jj2Var = ((FfmpegAudioRenderer) this.a).K;
        Handler handler = (Handler) jj2Var.b;
        if (handler != null) {
            handler.post(new ae(jj2Var, i, (byte) 5));
        }
    }

    @Override
    public final String d0() {
        return ((zw0) this.a).j0;
    }

    @Override
    public final un8 e0() {
        return null;
    }

    @Override
    public final boolean f() {
        return false;
    }

    @Override
    public final Paint.FontMetricsInt f0() {
        return ((ad1) this.a).f.getEditText().getPaint().getFontMetricsInt();
    }

    @Override
    public final void g() {
        ((kk4) this.a).j0.finish();
    }

    @Override
    public final CharSequence getContentDescription() {
        return " ";
    }

    @Override
    public final long getDuration() {
        return 0L;
    }

    @Override
    public final void h(boolean z) {
        jj2 jj2Var = ((FfmpegAudioRenderer) this.a).K;
        Handler handler = (Handler) jj2Var.b;
        if (handler != null) {
            handler.post(new cjc((byte) 3, jj2Var, z));
        }
    }

    @Override
    public final int h0() {
        return 0;
    }

    @Override
    public final void invalidate() {
        ((ep4) this.a).o.invalidate();
    }

    @Override
    public final void j(long j) {
        FfmpegAudioRenderer ffmpegAudioRenderer = (FfmpegAudioRenderer) this.a;
        ffmpegAudioRenderer.i0 = true;
        jj2 jj2Var = ffmpegAudioRenderer.K;
        Handler handler = (Handler) jj2Var.b;
        if (handler != null) {
            handler.post(new gu(jj2Var, j, (byte) 2));
        }
    }

    @Override
    public final boolean j0() {
        return false;
    }

    @Override
    public final long k() {
        return 0L;
    }

    @Override
    public final float k0() {
        return j10.d(9.66f, oh0.h(((sk1) this.a).U0), 0);
    }

    @Override
    public final void l0() {
        tx3 tx3Var = (tx3) this.a;
        tx3Var.I1 = null;
        tx3Var.z0();
    }

    @Override
    public final void m(boolean z, float f) {
        wwb wwbVar = (wwb) ((l01) this.a);
        int i = (int) (jwb.q * 100.0f);
        int i2 = (int) (f * 100.0f);
        jwb.q = f;
        if (i != i2) {
            ThemeActivity themeActivity = wwbVar.f.e;
            ie9 ie9Var = (ie9) themeActivity.b.L(themeActivity.g0);
            if (ie9Var != null) {
                ((rtb) ie9Var.a).setText(jh6.a0("AutoNightBrightnessInfo", null, 2131753780, Integer.valueOf((int) (jwb.q * 100.0f))));
            }
            jwb.E(true);
        }
    }

    @Override
    public final void m0(Exception exc) {
        hod.d("DecoderAudioRenderer", "Audio sink error", exc);
        jj2 jj2Var = ((FfmpegAudioRenderer) this.a).K;
        Handler handler = (Handler) jj2Var.b;
        if (handler != null) {
            handler.post(new r40(jj2Var, exc, (byte) 1));
        }
    }

    @Override
    public final void n(float f) {
        ((kk4) this.a).j0.h(f);
    }

    @Override
    public final int n0() {
        sk1 sk1Var = (sk1) this.a;
        return sk1Var.V0 + sk1Var.W0;
    }

    @Override
    public final void o(int i) {
        boolean z;
        v4a v4aVar = (v4a) this.a;
        v4aVar.E0--;
        v4aVar.f0 = i;
        if (v4aVar.g0 != i) {
            v4aVar.s.clear();
        }
        if (v4aVar.h0 != i) {
            v4aVar.J.clear();
        }
        v4aVar.O = true;
        jl3 jl3Var = v4aVar.V;
        if (jl3Var != null) {
            if (v4aVar.E0 > 0) {
                z = true;
            } else {
                z = false;
            }
            jl3Var.d(z, true);
        }
        v4aVar.f();
        jl3 jl3Var2 = v4aVar.V;
        if (jl3Var2 != null) {
            jl3Var2.c();
        }
    }

    @Override
    public final boolean o0(View view) {
        return false;
    }

    @Override
    public final void onDismiss() {
        zw0 zw0Var = (zw0) this.a;
        zw0Var.v("scan_qr_popup_closed", null);
        zw0Var.i0 = false;
    }

    @Override
    public final void onResult(Object obj) {
        j33 j33Var = (j33) obj;
        j33Var.getClass();
        gc1 gc1Var = (gc1) this.a;
        if (gc1Var.r() instanceof au7) {
            gc1Var.resumeWith(j33Var);
        }
    }

    @Override
    public final int p() {
        return 0;
    }

    @Override
    public final void p0() {
        ((td0) this.a).a.invalidate();
    }

    @Override
    public final void q(boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.a;
        chatAttachAlertPhotoLayout.a0 = z ? (byte) 1 : (byte) 0;
        chatAttachAlertPhotoLayout.Q.i1(true);
    }

    @Override
    public final void q0() {
        ((FfmpegAudioRenderer) this.a).b0 = true;
    }

    @Override
    public final void r0(View view, boolean z) {
        if (z == ((ChatAttachAlertPhotoLayout) this.a).W && (view instanceof of8)) {
            of8 of8Var = (of8) view;
            of8Var.y.c(of8Var);
        }
    }

    @Override
    public final boolean t() {
        return false;
    }

    @Override
    public final void t0() {
        ((tx3) this.a).A0();
    }

    @Override
    public final boolean u(float f) {
        return false;
    }

    @Override
    public final void v(boolean z) {
        Runnable runnable = ((sk1) this.a).S0;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final int v0() {
        return ((tx3) this.a).L1;
    }

    @Override
    public final void x(cl5 cl5Var) {
        jj2 jj2Var = ((FfmpegAudioRenderer) this.a).K;
        Handler handler = (Handler) jj2Var.b;
        if (handler != null) {
            handler.post(new u40(jj2Var, cl5Var, (byte) 0));
        }
    }

    @Override
    public final float x0() {
        return 0.0f;
    }

    @Override
    public final boolean z() {
        return false;
    }

    @Override
    public final void C0() {
    }

    @Override
    public final void F() {
    }

    @Override
    public final void G0() {
    }

    @Override
    public final void W() {
    }

    @Override
    public final void a() {
    }

    @Override
    public final void i() {
    }

    @Override
    public final void w() {
    }

    @Override
    public final void y() {
    }

    @Override
    public final void L0(int i) {
    }

    @Override
    public final void M0(String str) {
    }

    @Override
    public final void N(View view) {
    }

    @Override
    public final void Q(View view) {
    }

    @Override
    public final void T(em8 em8Var) {
    }

    @Override
    public final void Y(float f) {
    }

    @Override
    public final void e(long j) {
    }

    @Override
    public void g0(int i) {
    }

    @Override
    public final void i0(boolean z) {
    }

    @Override
    public final void l(View view) {
    }

    @Override
    public final void r(boolean z) {
    }

    @Override
    public final void s0(View view) {
    }

    @Override
    public final void w0(rn7 rn7Var) {
    }

    @Override
    public void y0(int i) {
    }

    @Override
    public final void z0(boolean z) {
    }

    @Override
    public final void B0(int i, ArrayList arrayList) {
    }

    @Override
    public final void s(SurfaceTexture surfaceTexture, Bitmap bitmap) {
    }

    @Override
    public final void E(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
    }

    @Override
    public final void E0(Canvas canvas, int i, int i2) {
    }

    @Override
    public final void O(View view, float f, float f2) {
    }

    @Override
    public final void u0(TLRPC.TL_document tL_document, String str, Object obj) {
    }

    public no6(Looper looper) {
        Handler handler = new Handler(looper);
        Looper.getMainLooper();
        this.a = handler;
    }

    public no6(Object obj) {
        this.a = obj;
    }

    public no6(qg4 qg4Var) {
        this.a = new File((File) qg4Var.c, "com.crashlytics.settings.json");
    }

    public no6(boolean z) {
        this.a = new AtomicBoolean(z);
    }

    @Override
    public final void c(float f, float f2, int i, View view) {
        ca7 messageObject;
        fh1 fh1Var = (fh1) this.a;
        HashSet hashSet = fh1Var.r0;
        if ((view instanceof mm1) && (messageObject = ((mm1) view).getMessageObject()) != null) {
            long j = messageObject.J0;
            if (j != -1) {
                if (hashSet.contains(Long.valueOf(j))) {
                    hashSet.remove(Long.valueOf(messageObject.J0));
                } else {
                    hashSet.add(Long.valueOf(messageObject.J0));
                }
                fh1Var.b1(true);
                fh1Var.P0();
                fh1Var.F.f();
                return;
            }
        }
        fh1Var.N0(view, f, f2);
    }
}
