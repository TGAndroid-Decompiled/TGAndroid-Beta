package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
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
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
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
public class if9 implements lw7, dr, aw7, e4a, lb1, x57, bc9, kqa, wu5, sd9, vq2, f43, a63, s40, b1a, oj8 {
    public static if9 d;
    public final byte a;
    public final Object b;
    public static final Object c = new Object();
    public static final xye e = new xye((byte) 1);

    public if9(byte b) {
        k5f k5fVar;
        this.a = b;
        switch (b) {
            case 3:
                if (Build.VERSION.SDK_INT >= 26) {
                    this.b = new w4(this);
                    return;
                } else {
                    this.b = new w4(this);
                    return;
                }
            case 26:
                this.b = new ConcurrentHashMap(16);
                return;
            default:
                try {
                    k5fVar = (k5f) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    k5fVar = e;
                }
                k5f[] k5fVarArr = {xye.b, k5fVar};
                ?? obj = new Object();
                obj.a = k5fVarArr;
                Charset charset = nze.a;
                this.b = obj;
                return;
        }
    }

    public static if9 I0() {
        if9 if9Var;
        synchronized (c) {
            if9Var = d;
            if (if9Var == null) {
                HandlerThread handlerThread = new HandlerThread("MLHandler", 9);
                handlerThread.start();
                if9 if9Var2 = new if9(handlerThread.getLooper());
                d = if9Var2;
                if9Var = if9Var2;
            }
        }
        return if9Var;
    }

    public static if9 J0(int i) {
        boolean z;
        Point point = pl.q;
        int i2 = (int) (point.x * 0.5f);
        int i3 = (int) (point.y * 0.5f);
        if (i2 == i3) {
            return new if9(i2, i3, new int[0]);
        }
        if (i == 3) {
            return new if9(i2, i3, new int[]{i3, i2});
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
            return new if9(i2, i3, new int[0]);
        }
        return new if9(i3, i2, new int[0]);
    }

    public static Task O0(Callable callable) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        zzb.c(1, new cxd(callable, taskCompletionSource, (byte) 18));
        return taskCompletionSource.getTask();
    }

    @Override
    public final void A0(long j, int i, long j2) {
        bj2 bj2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) bj2Var.b;
        if (handler != null) {
            handler.post(new j40(bj2Var, i, j, j2, (byte) 0));
        }
    }

    @Override
    public final boolean B() {
        mx3 mx3Var = (mx3) this.b;
        if (mx3Var.J1 == mx3Var.h1 && mx3Var.t1 && "inapp".equals(ah7.s1(mx3Var.a).n4.S0.f)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean B0() {
        return false;
    }

    @Override
    public final boolean C(boolean z, float f, n4a n4aVar) {
        return false;
    }

    @Override
    public final boolean C1(int i) {
        if (i == ((s2a) this.b).e0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean D() {
        return false;
    }

    @Override
    public final bm6 D0() {
        return null;
    }

    @Override
    public final void E(long j) {
        ((zp2) this.b).presentFragment(cw1.ga(j));
    }

    @Override
    public final void E0(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        ak0 ak0Var = (ak0) this.b;
        if (charSequence != null) {
            if (ak0Var.S()) {
                ak0Var.X(charSequence);
            }
            lk0 lk0Var = ak0Var.m0;
            sn7 sn7Var = lk0Var.q;
            if (sn7Var == null) {
                sn7Var = new sn7();
                lk0Var.q = sn7Var;
            }
            lk0.f(sn7Var, null);
        }
    }

    @Override
    public final void F(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final View G(LaunchActivity launchActivity) {
        return null;
    }

    public v4 G0(int i) {
        return null;
    }

    public v4 H0(int i) {
        return null;
    }

    @Override
    public final boolean I(String str, eb1 eb1Var) {
        return false;
    }

    @Override
    public final void K(lj5 lj5Var) {
        bj2 bj2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) bj2Var.b;
        if (handler != null) {
            handler.post(new k40(bj2Var, lj5Var, (byte) 1));
        }
    }

    public final void L0(hd1 hd1Var, Thread thread, Throwable th) {
        v03 v03Var = (v03) this.b;
        synchronized (v03Var) {
            String str = "Handling uncaught exception \"" + th + "\" from thread " + thread.getName();
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
            mle.a();
            try {
                try {
                    vic.a(((f23) v03Var.e.b).b(new t03(v03Var, System.currentTimeMillis(), th, thread, hd1Var)));
                } catch (TimeoutException unused) {
                    Log.e("FirebaseCrashlytics", "Cannot send reports. Timed out while fetching settings.", null);
                }
            } catch (Exception e2) {
                Log.e("FirebaseCrashlytics", "Error handling uncaught exception", e2);
            }
        }
    }

    @Override
    public final View M() {
        return ((mx3) this.b).J1;
    }

    public boolean M0(int i, int i2, Bundle bundle) {
        return false;
    }

    @Override
    public final boolean N() {
        return false;
    }

    public final JSONObject N0() {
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
                        jSONObject = new JSONObject(zo2.l(fileInputStream));
                        fileInputStream2 = fileInputStream;
                    } catch (Exception e2) {
                        e = e2;
                        Log.e("FirebaseCrashlytics", "Failed to fetch cached settings", e);
                        zo2.b(fileInputStream, "Error while closing settings cache file.");
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileInputStream2 = fileInputStream;
                    zo2.b(fileInputStream2, "Error while closing settings cache file.");
                    throw th;
                }
            } else {
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", "Settings file does not exist.", null);
                }
                jSONObject = null;
            }
            zo2.b(fileInputStream2, "Error while closing settings cache file.");
            return jSONObject;
        } catch (Exception e3) {
            e = e3;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            zo2.b(fileInputStream2, "Error while closing settings cache file.");
            throw th;
        }
    }

    @Override
    public final int P() {
        return 0;
    }

    @Override
    public final void Q() {
        ((q53) this.b).e.invalidate();
    }

    @Override
    public final int S() {
        return ((mx3) this.b).K1;
    }

    @Override
    public final void U() {
        boolean z;
        zp2 zp2Var = (zp2) this.b;
        dn0 dn0Var = zp2Var.a;
        wq2 wq2Var = zp2Var.w;
        if (wq2Var.n && wq2Var.l == 0) {
            z = true;
        } else {
            z = false;
        }
        dn0Var.a(z, true);
        zp2Var.d.g3.O(true);
    }

    @Override
    public final String V() {
        return ((pw0) this.b).j0;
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
        s2a s2aVar = (s2a) this.b;
        for (int i = 0; i < arrayList.size(); i++) {
            s2aVar.K.add(((a1a) arrayList.get(i)).a);
        }
        bl3 bl3Var = s2aVar.V;
        if (bl3Var != null) {
            if (s2aVar.E0 > 0) {
                z = true;
            } else {
                z = false;
            }
            bl3Var.d(z, false);
        }
        s2aVar.f();
    }

    @Override
    public final void Y() {
        ((FfmpegAudioRenderer) this.b).u();
    }

    @Override
    public final Paint.FontMetricsInt Z() {
        return ((qc1) this.b).f.getEditText().getPaint().getFontMetricsInt();
    }

    @Override
    public final void a(Object obj) {
        t23 t23Var = (t23) obj;
        t23Var.getClass();
        wb1 wb1Var = (wb1) this.b;
        if (wb1Var.r() instanceof nr7) {
            wb1Var.resumeWith(new rj9(t23Var));
        }
    }

    @Override
    public final jl8 a0() {
        return null;
    }

    @Override
    public final bm6 a1() {
        return null;
    }

    @Override
    public final void b() {
        z4d z4dVar = ((mx3) this.b).i1;
        if (z4dVar != null && z4dVar.x) {
            z4dVar.a.f0();
            z4dVar.n();
            z4dVar.g0.d(true, true);
        }
    }

    @Override
    public final boolean c0() {
        return false;
    }

    @Override
    public final void close() {
        ((zp2) this.b).finishFragment();
    }

    @Override
    public final float d0() {
        return a10.d(9.66f, dh0.h(((kk1) this.b).U0), 0);
    }

    @Override
    public final void e0() {
        mx3 mx3Var = (mx3) this.b;
        mx3Var.I1 = null;
        mx3Var.z0();
    }

    @Override
    public final void f(int i) {
        bj2 bj2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) bj2Var.b;
        if (handler != null) {
            handler.post(new he(bj2Var, i, (byte) 4));
        }
    }

    @Override
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final boolean g() {
        return false;
    }

    @Override
    public final void g0(Exception exc) {
        amd.d("DecoderAudioRenderer", "Audio sink error", exc);
        bj2 bj2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) bj2Var.b;
        if (handler != null) {
            handler.post(new h40(bj2Var, exc, (byte) 1));
        }
    }

    @Override
    public final CharSequence getContentDescription() {
        switch (this.a) {
            case 10:
                return null;
            default:
                return " ";
        }
    }

    @Override
    public final long getDuration() {
        return 0L;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        u87 messageObject;
        yg1 yg1Var = (yg1) this.b;
        HashSet hashSet = yg1Var.r0;
        if ((view instanceof fm1) && (messageObject = ((fm1) view).getMessageObject()) != null) {
            long j = messageObject.J0;
            if (j != -1) {
                if (hashSet.contains(Long.valueOf(j))) {
                    hashSet.remove(Long.valueOf(messageObject.J0));
                } else {
                    hashSet.add(Long.valueOf(messageObject.J0));
                }
                yg1Var.a1(true);
                yg1Var.O0();
                yg1Var.F.f();
                return;
            }
        }
        yg1Var.M0(view, f, f2);
    }

    @Override
    public final int h0() {
        kk1 kk1Var = (kk1) this.b;
        return kk1Var.V0 + kk1Var.W0;
    }

    @Override
    public final void i(boolean z) {
        bj2 bj2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) bj2Var.b;
        if (handler != null) {
            handler.post(new xgc((byte) 3, bj2Var, z));
        }
    }

    @Override
    public final int i0() {
        byte b = this.a;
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
        if (z == ((ChatAttachAlertPhotoLayout) this.b).W && (view instanceof dd8)) {
            dd8 dd8Var = (dd8) view;
            dd8Var.y.d(dd8Var);
        }
    }

    @Override
    public final void m(long j) {
        FfmpegAudioRenderer ffmpegAudioRenderer = (FfmpegAudioRenderer) this.b;
        ffmpegAudioRenderer.i0 = true;
        bj2 bj2Var = ffmpegAudioRenderer.K;
        Handler handler = (Handler) bj2Var.b;
        if (handler != null) {
            handler.post(new wt(bj2Var, j, (byte) 2));
        }
    }

    @Override
    public final void n(boolean z, float f) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                wl0.j1 = f;
                psa psaVar = ((wl0) obj).h1;
                psaVar.L();
                psaVar.N();
                return;
            default:
                jub jubVar = (jub) ((b01) obj);
                int i = (int) (wtb.q * 100.0f);
                int i2 = (int) (f * 100.0f);
                wtb.q = f;
                if (i != i2) {
                    ThemeActivity themeActivity = jubVar.f.e;
                    wb9 wb9Var = (wb9) themeActivity.b.L(themeActivity.g0);
                    if (wb9Var != null) {
                        ((grb) wb9Var.a).setText(qf6.a0("AutoNightBrightnessInfo", null, 2131753779, Integer.valueOf((int) (wtb.q * 100.0f))));
                    }
                    wtb.E(true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void n0() {
        ((mx3) this.b).A0();
    }

    @Override
    public final void o(int i) {
        boolean z;
        s2a s2aVar = (s2a) this.b;
        s2aVar.E0--;
        s2aVar.f0 = i;
        if (s2aVar.g0 != i) {
            s2aVar.s.clear();
        }
        if (s2aVar.h0 != i) {
            s2aVar.J.clear();
        }
        s2aVar.O = true;
        bl3 bl3Var = s2aVar.V;
        if (bl3Var != null) {
            if (s2aVar.E0 > 0) {
                z = true;
            } else {
                z = false;
            }
            bl3Var.d(z, true);
        }
        s2aVar.f();
        bl3 bl3Var2 = s2aVar.V;
        if (bl3Var2 != null) {
            bl3Var2.c();
        }
    }

    @Override
    public final int o0() {
        return ((mx3) this.b).L1;
    }

    @Override
    public final void onDismiss() {
        pw0 pw0Var = (pw0) this.b;
        pw0Var.v("scan_qr_popup_closed", null);
        pw0Var.i0 = false;
    }

    @Override
    public final void onResult(Object obj) {
        b33 b33Var = (b33) obj;
        b33Var.getClass();
        wb1 wb1Var = (wb1) this.b;
        if (wb1Var.r() instanceof nr7) {
            wb1Var.resumeWith(b33Var);
        }
    }

    @Override
    public final int p() {
        return 0;
    }

    @Override
    public final d9d p0(View view, d9d d9dVar) {
        boolean z;
        d9d d9dVar2;
        int b;
        int c2;
        boolean z2;
        int color;
        int d2 = d9dVar.d();
        op opVar = (op) this.b;
        Context context = opVar.e;
        int d3 = d9dVar.d();
        ActionBarContextView actionBarContextView = opVar.E;
        int i = 8;
        if (actionBarContextView != null && (actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) opVar.E.getLayoutParams();
            boolean z3 = true;
            if (opVar.E.isShown()) {
                if (opVar.m0 == null) {
                    opVar.m0 = new Rect();
                    opVar.n0 = new Rect();
                }
                Rect rect = opVar.m0;
                Rect rect2 = opVar.n0;
                rect.set(d9dVar.b(), d9dVar.d(), d9dVar.c(), d9dVar.a());
                ViewGroup viewGroup = opVar.K;
                Method method = hpc.a;
                if (method != null) {
                    try {
                        method.invoke(viewGroup, rect, rect2);
                    } catch (Exception e2) {
                        Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e2);
                    }
                }
                int i2 = rect.top;
                int i3 = rect.left;
                int i4 = rect.right;
                ViewGroup viewGroup2 = opVar.K;
                WeakHashMap weakHashMap = knc.a;
                d9d a = dnc.a(viewGroup2);
                if (a == null) {
                    c2 = 0;
                    b = 0;
                } else {
                    b = a.b();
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
                if (i2 > 0 && opVar.M == null) {
                    View view2 = new View(context);
                    opVar.M = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = b;
                    layoutParams.rightMargin = c2;
                    opVar.K.addView(opVar.M, -1, layoutParams);
                } else {
                    View view3 = opVar.M;
                    if (view3 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view3.getLayoutParams();
                        int i5 = marginLayoutParams2.height;
                        int i6 = marginLayoutParams.topMargin;
                        if (i5 != i6 || marginLayoutParams2.leftMargin != b || marginLayoutParams2.rightMargin != c2) {
                            marginLayoutParams2.height = i6;
                            marginLayoutParams2.leftMargin = b;
                            marginLayoutParams2.rightMargin = c2;
                            opVar.M.setLayoutParams(marginLayoutParams2);
                        }
                    }
                }
                View view4 = opVar.M;
                if (view4 == null) {
                    z3 = false;
                }
                if (z3 && view4.getVisibility() != 0) {
                    View view5 = opVar.M;
                    if ((view5.getWindowSystemUiVisibility() & 8192) != 0) {
                        color = context.getColor(2131099654);
                    } else {
                        color = context.getColor(2131099653);
                    }
                    view5.setBackgroundColor(color);
                }
                if (!opVar.R && z3) {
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
                opVar.E.setLayoutParams(marginLayoutParams);
            }
        } else {
            z = false;
        }
        View view6 = opVar.M;
        if (view6 != null) {
            if (z) {
                i = 0;
            }
            view6.setVisibility(i);
        }
        if (d2 != d3) {
            d9dVar2 = d9dVar.f(d9dVar.b(), d3, d9dVar.c(), d9dVar.a());
        } else {
            d9dVar2 = d9dVar;
        }
        return knc.i(view, d9dVar2);
    }

    @Override
    public final void q(boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        chatAttachAlertPhotoLayout.a0 = z ? (byte) 1 : (byte) 0;
        chatAttachAlertPhotoLayout.Q.i1(true);
    }

    @Override
    public final float q0() {
        return 0.0f;
    }

    @Override
    public final void s(lj5 lj5Var) {
        bj2 bj2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) bj2Var.b;
        if (handler != null) {
            handler.post(new k40(bj2Var, lj5Var, (byte) 0));
        }
    }

    @Override
    public final boolean s0(int i) {
        ms6 M = ((ChatAttachAlertPhotoLayout) this.b).S.M(i);
        if (M != null && ChatAttachAlertPhotoLayout.L1.containsKey(Integer.valueOf(M.C))) {
            return true;
        }
        return false;
    }

    @Override
    public final void t(boolean z) {
        Runnable runnable = ((kk1) this.b).S0;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final boolean u() {
        return false;
    }

    @Override
    public final boolean v(int i) {
        if (((ChatAttachAlertPhotoLayout) this.b).S.d(i) == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void w(String str) {
        pw0 pw0Var = (pw0) this.b;
        try {
            pw0Var.Q = System.currentTimeMillis();
            pw0Var.v("qr_text_received", new JSONObject().put("data", str));
        } catch (JSONException e2) {
            ve4.g(e2, true);
        }
    }

    @Override
    public final void x() {
        switch (this.a) {
            case 10:
                ((wl0) this.b).h1.N();
                return;
            default:
                return;
        }
    }

    @Override
    public final boolean x0() {
        return true;
    }

    @Override
    public final void z() {
        ((FfmpegAudioRenderer) this.b).h0 = true;
    }

    @Override
    public final void z0(int i, int i2, CharSequence charSequence, boolean z) {
        kc1 kc1Var = ((qc1) this.b).f;
        if (kc1Var == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(kc1Var.getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                tx3.l(spannableStringBuilder, kc1Var.getEditText().getPaint().getFontMetricsInt(), false);
            }
            kc1Var.setText(spannableStringBuilder);
            kc1Var.setSelection(i + charSequence.length());
        } catch (Exception e2) {
            ve4.g(e2, true);
        }
    }

    private final void K0() {
    }

    @Override
    public final void A() {
    }

    @Override
    public final void R() {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void u0() {
    }

    @Override
    public final void y0() {
    }

    @Override
    public final void C0(int i) {
    }

    @Override
    public final void F0(String str) {
    }

    @Override
    public final void H(View view) {
    }

    @Override
    public final void L(View view) {
    }

    @Override
    public final void O(tj8 tj8Var) {
    }

    @Override
    public final void T(float f) {
    }

    @Override
    public final void b0(boolean z) {
    }

    public void c(int i) {
    }

    @Override
    public final void d(long j) {
    }

    public void e(int i) {
    }

    @Override
    public final void l(View view) {
    }

    @Override
    public final void l0(View view) {
    }

    @Override
    public final void r0(boolean z) {
    }

    @Override
    public final void v0(hm7 hm7Var) {
    }

    @Override
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
    }

    @Override
    public final void t0(int i, ArrayList arrayList) {
    }

    @Override
    public final void J(View view, float f, float f2) {
    }

    @Override
    public final void m0(TLRPC.TL_document tL_document, String str, Object obj) {
    }

    @Override
    public final void w0(Canvas canvas, int i, int i2) {
    }

    @Override
    public final void y(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
    }

    public if9(Looper looper) {
        this.a = (byte) 1;
        Handler handler = new Handler(looper);
        Looper.getMainLooper();
        this.b = handler;
    }

    public if9(Set set) {
        this.a = (byte) 0;
        this.b = new HashMap();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            hf9 hf9Var = (hf9) it.next();
            hf9Var.getClass();
            ((HashMap) this.b).put(n73.class, hf9Var.a);
        }
    }

    public if9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public if9(ag4 ag4Var) {
        this.a = (byte) 13;
        this.b = new File((File) ag4Var.c, "com.crashlytics.settings.json");
    }

    public if9(boolean z) {
        this.a = (byte) 6;
        this.b = new AtomicBoolean(z);
    }

    public if9(int i, int i2, int[] iArr) {
        this.a = (byte) 8;
        hv5[] hv5VarArr = new hv5[(iArr.length / 2) + 1];
        this.b = hv5VarArr;
        hv5 hv5Var = new hv5(i, i2);
        int i3 = 0;
        hv5VarArr[0] = hv5Var;
        while (i3 < iArr.length / 2) {
            int i4 = i3 + 1;
            int i5 = i3 << 1;
            ((hv5[]) this.b)[i4] = new hv5(iArr[i5], iArr[i5 + 1]);
            i3 = i4;
        }
    }
}
