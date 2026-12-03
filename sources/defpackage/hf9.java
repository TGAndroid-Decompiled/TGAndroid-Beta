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
public class hf9 implements kw7, cr, zv7, d4a, kb1, v57, ac9, jqa, uu5, rd9, uq2, e43, z53, r40, a1a, nj8 {
    public static hf9 d;
    public final byte a;
    public final Object b;
    public static final Object c = new Object();
    public static final xye e = new xye((byte) 1);

    public hf9(byte b) {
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

    public static hf9 I0() {
        hf9 hf9Var;
        synchronized (c) {
            hf9Var = d;
            if (hf9Var == null) {
                HandlerThread handlerThread = new HandlerThread("MLHandler", 9);
                handlerThread.start();
                hf9 hf9Var2 = new hf9(handlerThread.getLooper());
                d = hf9Var2;
                hf9Var = hf9Var2;
            }
        }
        return hf9Var;
    }

    public static hf9 J0(int i) {
        boolean z;
        Point point = ol.q;
        int i2 = (int) (point.x * 0.5f);
        int i3 = (int) (point.y * 0.5f);
        if (i2 == i3) {
            return new hf9(i2, i3, new int[0]);
        }
        if (i == 3) {
            return new hf9(i2, i3, new int[]{i3, i2});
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
            return new hf9(i2, i3, new int[0]);
        }
        return new hf9(i3, i2, new int[0]);
    }

    public static Task O0(Callable callable) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        ttb.c(1, new cxd(callable, taskCompletionSource, (byte) 18));
        return taskCompletionSource.getTask();
    }

    @Override
    public final void A0(long j, int i, long j2) {
        aj2 aj2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new i40(aj2Var, i, j, j2, (byte) 0));
        }
    }

    @Override
    public final boolean B() {
        lx3 lx3Var = (lx3) this.b;
        if (lx3Var.J1 == lx3Var.h1 && lx3Var.t1 && "inapp".equals(yg7.s1(lx3Var.a).l4.S0.f)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean B0() {
        return false;
    }

    @Override
    public final boolean C(boolean z, float f, m4a m4aVar) {
        return false;
    }

    @Override
    public final boolean C1(int i) {
        if (i == ((r2a) this.b).e0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean D() {
        return false;
    }

    @Override
    public final zl6 D0() {
        return null;
    }

    @Override
    public final void E(long j) {
        ((yp2) this.b).presentFragment(bw1.ga(j));
    }

    @Override
    public final void E0(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        zj0 zj0Var = (zj0) this.b;
        if (charSequence != null) {
            if (zj0Var.S()) {
                zj0Var.X(charSequence);
            }
            kk0 kk0Var = zj0Var.m0;
            rn7 rn7Var = kk0Var.q;
            if (rn7Var == null) {
                rn7Var = new rn7();
                kk0Var.q = rn7Var;
            }
            kk0.f(rn7Var, null);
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
    public final boolean I(String str, db1 db1Var) {
        return false;
    }

    @Override
    public final void K(jj5 jj5Var) {
        aj2 aj2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new j40(aj2Var, jj5Var, (byte) 1));
        }
    }

    public final void L0(gd1 gd1Var, Thread thread, Throwable th) {
        u03 u03Var = (u03) this.b;
        synchronized (u03Var) {
            String str = "Handling uncaught exception \"" + th + "\" from thread " + thread.getName();
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
            mle.a();
            try {
                try {
                    uic.a(((e23) u03Var.e.b).b(new s03(u03Var, System.currentTimeMillis(), th, thread, gd1Var)));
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
        return ((lx3) this.b).J1;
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
                        jSONObject = new JSONObject(yo2.l(fileInputStream));
                        fileInputStream2 = fileInputStream;
                    } catch (Exception e2) {
                        e = e2;
                        Log.e("FirebaseCrashlytics", "Failed to fetch cached settings", e);
                        yo2.b(fileInputStream, "Error while closing settings cache file.");
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileInputStream2 = fileInputStream;
                    yo2.b(fileInputStream2, "Error while closing settings cache file.");
                    throw th;
                }
            } else {
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", "Settings file does not exist.", null);
                }
                jSONObject = null;
            }
            yo2.b(fileInputStream2, "Error while closing settings cache file.");
            return jSONObject;
        } catch (Exception e3) {
            e = e3;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            yo2.b(fileInputStream2, "Error while closing settings cache file.");
            throw th;
        }
    }

    @Override
    public final int P() {
        return 0;
    }

    @Override
    public final void Q() {
        ((p53) this.b).e.invalidate();
    }

    @Override
    public final int S() {
        return ((lx3) this.b).K1;
    }

    @Override
    public final void U() {
        boolean z;
        yp2 yp2Var = (yp2) this.b;
        cn0 cn0Var = yp2Var.a;
        vq2 vq2Var = yp2Var.w;
        if (vq2Var.n && vq2Var.l == 0) {
            z = true;
        } else {
            z = false;
        }
        cn0Var.a(z, true);
        yp2Var.d.g3.O(true);
    }

    @Override
    public final String V() {
        return ((ow0) this.b).j0;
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
        r2a r2aVar = (r2a) this.b;
        for (int i = 0; i < arrayList.size(); i++) {
            r2aVar.K.add(((z0a) arrayList.get(i)).a);
        }
        al3 al3Var = r2aVar.V;
        if (al3Var != null) {
            if (r2aVar.E0 > 0) {
                z = true;
            } else {
                z = false;
            }
            al3Var.d(z, false);
        }
        r2aVar.f();
    }

    @Override
    public final void Y() {
        ((FfmpegAudioRenderer) this.b).u();
    }

    @Override
    public final Paint.FontMetricsInt Z() {
        return ((pc1) this.b).f.getEditText().getPaint().getFontMetricsInt();
    }

    @Override
    public final void a(Object obj) {
        s23 s23Var = (s23) obj;
        s23Var.getClass();
        vb1 vb1Var = (vb1) this.b;
        if (vb1Var.r() instanceof mr7) {
            vb1Var.resumeWith(new qj9(s23Var));
        }
    }

    @Override
    public final il8 a0() {
        return null;
    }

    @Override
    public final zl6 a1() {
        return null;
    }

    @Override
    public final void b() {
        y4d y4dVar = ((lx3) this.b).i1;
        if (y4dVar != null && y4dVar.x) {
            y4dVar.a.f0();
            y4dVar.n();
            y4dVar.g0.d(true, true);
        }
    }

    @Override
    public final boolean c0() {
        return false;
    }

    @Override
    public final void close() {
        ((yp2) this.b).finishFragment();
    }

    @Override
    public final float d0() {
        return z00.d(9.66f, ch0.h(((jk1) this.b).U0), 0);
    }

    @Override
    public final void e0() {
        lx3 lx3Var = (lx3) this.b;
        lx3Var.I1 = null;
        lx3Var.z0();
    }

    @Override
    public final void f(int i) {
        aj2 aj2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new ge(aj2Var, i, (byte) 4));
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
        aj2 aj2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new g40(aj2Var, exc, (byte) 1));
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
        s87 messageObject;
        xg1 xg1Var = (xg1) this.b;
        HashSet hashSet = xg1Var.r0;
        if ((view instanceof em1) && (messageObject = ((em1) view).getMessageObject()) != null) {
            long j = messageObject.J0;
            if (j != -1) {
                if (hashSet.contains(Long.valueOf(j))) {
                    hashSet.remove(Long.valueOf(messageObject.J0));
                } else {
                    hashSet.add(Long.valueOf(messageObject.J0));
                }
                xg1Var.a1(true);
                xg1Var.O0();
                xg1Var.F.f();
                return;
            }
        }
        xg1Var.M0(view, f, f2);
    }

    @Override
    public final int h0() {
        jk1 jk1Var = (jk1) this.b;
        return jk1Var.V0 + jk1Var.W0;
    }

    @Override
    public final void i(boolean z) {
        aj2 aj2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new wgc((byte) 3, aj2Var, z));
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
        if (z == ((ChatAttachAlertPhotoLayout) this.b).W && (view instanceof cd8)) {
            cd8 cd8Var = (cd8) view;
            cd8Var.y.d(cd8Var);
        }
    }

    @Override
    public final void m(long j) {
        FfmpegAudioRenderer ffmpegAudioRenderer = (FfmpegAudioRenderer) this.b;
        ffmpegAudioRenderer.i0 = true;
        aj2 aj2Var = ffmpegAudioRenderer.K;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new vt(aj2Var, j, (byte) 2));
        }
    }

    @Override
    public final void n(boolean z, float f) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                vl0.j1 = f;
                osa osaVar = ((vl0) obj).h1;
                osaVar.L();
                osaVar.N();
                return;
            default:
                jub jubVar = (jub) ((a01) obj);
                int i = (int) (wtb.q * 100.0f);
                int i2 = (int) (f * 100.0f);
                wtb.q = f;
                if (i != i2) {
                    ThemeActivity themeActivity = jubVar.f.e;
                    vb9 vb9Var = (vb9) themeActivity.b.L(themeActivity.g0);
                    if (vb9Var != null) {
                        ((frb) vb9Var.a).setText(of6.a0("AutoNightBrightnessInfo", null, 2131753779, Integer.valueOf((int) (wtb.q * 100.0f))));
                    }
                    wtb.E(true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void n0() {
        ((lx3) this.b).A0();
    }

    @Override
    public final void o(int i) {
        boolean z;
        r2a r2aVar = (r2a) this.b;
        r2aVar.E0--;
        r2aVar.f0 = i;
        if (r2aVar.g0 != i) {
            r2aVar.s.clear();
        }
        if (r2aVar.h0 != i) {
            r2aVar.J.clear();
        }
        r2aVar.O = true;
        al3 al3Var = r2aVar.V;
        if (al3Var != null) {
            if (r2aVar.E0 > 0) {
                z = true;
            } else {
                z = false;
            }
            al3Var.d(z, true);
        }
        r2aVar.f();
        al3 al3Var2 = r2aVar.V;
        if (al3Var2 != null) {
            al3Var2.c();
        }
    }

    @Override
    public final int o0() {
        return ((lx3) this.b).L1;
    }

    @Override
    public final void onDismiss() {
        ow0 ow0Var = (ow0) this.b;
        ow0Var.v("scan_qr_popup_closed", null);
        ow0Var.i0 = false;
    }

    @Override
    public final void onResult(Object obj) {
        a33 a33Var = (a33) obj;
        a33Var.getClass();
        vb1 vb1Var = (vb1) this.b;
        if (vb1Var.r() instanceof mr7) {
            vb1Var.resumeWith(a33Var);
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
        np npVar = (np) this.b;
        Context context = npVar.e;
        int d3 = d9dVar.d();
        ActionBarContextView actionBarContextView = npVar.E;
        int i = 8;
        if (actionBarContextView != null && (actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) npVar.E.getLayoutParams();
            boolean z3 = true;
            if (npVar.E.isShown()) {
                if (npVar.m0 == null) {
                    npVar.m0 = new Rect();
                    npVar.n0 = new Rect();
                }
                Rect rect = npVar.m0;
                Rect rect2 = npVar.n0;
                rect.set(d9dVar.b(), d9dVar.d(), d9dVar.c(), d9dVar.a());
                ViewGroup viewGroup = npVar.K;
                Method method = gpc.a;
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
                ViewGroup viewGroup2 = npVar.K;
                WeakHashMap weakHashMap = jnc.a;
                d9d a = cnc.a(viewGroup2);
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
                if (i2 > 0 && npVar.M == null) {
                    View view2 = new View(context);
                    npVar.M = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = b;
                    layoutParams.rightMargin = c2;
                    npVar.K.addView(npVar.M, -1, layoutParams);
                } else {
                    View view3 = npVar.M;
                    if (view3 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view3.getLayoutParams();
                        int i5 = marginLayoutParams2.height;
                        int i6 = marginLayoutParams.topMargin;
                        if (i5 != i6 || marginLayoutParams2.leftMargin != b || marginLayoutParams2.rightMargin != c2) {
                            marginLayoutParams2.height = i6;
                            marginLayoutParams2.leftMargin = b;
                            marginLayoutParams2.rightMargin = c2;
                            npVar.M.setLayoutParams(marginLayoutParams2);
                        }
                    }
                }
                View view4 = npVar.M;
                if (view4 == null) {
                    z3 = false;
                }
                if (z3 && view4.getVisibility() != 0) {
                    View view5 = npVar.M;
                    if ((view5.getWindowSystemUiVisibility() & 8192) != 0) {
                        color = context.getColor(2131099654);
                    } else {
                        color = context.getColor(2131099653);
                    }
                    view5.setBackgroundColor(color);
                }
                if (!npVar.R && z3) {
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
                npVar.E.setLayoutParams(marginLayoutParams);
            }
        } else {
            z = false;
        }
        View view6 = npVar.M;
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
        return jnc.i(view, d9dVar2);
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
    public final void s(jj5 jj5Var) {
        aj2 aj2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new j40(aj2Var, jj5Var, (byte) 0));
        }
    }

    @Override
    public final boolean s0(int i) {
        ks6 M = ((ChatAttachAlertPhotoLayout) this.b).S.M(i);
        if (M != null && ChatAttachAlertPhotoLayout.L1.containsKey(Integer.valueOf(M.C))) {
            return true;
        }
        return false;
    }

    @Override
    public final void t(boolean z) {
        Runnable runnable = ((jk1) this.b).S0;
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
        ow0 ow0Var = (ow0) this.b;
        try {
            ow0Var.Q = System.currentTimeMillis();
            ow0Var.v("qr_text_received", new JSONObject().put("data", str));
        } catch (JSONException e2) {
            ue4.g(e2, true);
        }
    }

    @Override
    public final void x() {
        switch (this.a) {
            case 10:
                ((vl0) this.b).h1.N();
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
        jc1 jc1Var = ((pc1) this.b).f;
        if (jc1Var == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(jc1Var.getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                sx3.l(spannableStringBuilder, jc1Var.getEditText().getPaint().getFontMetricsInt(), false);
            }
            jc1Var.setText(spannableStringBuilder);
            jc1Var.setSelection(i + charSequence.length());
        } catch (Exception e2) {
            ue4.g(e2, true);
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
    public final void O(sj8 sj8Var) {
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
    public final void v0(gm7 gm7Var) {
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

    public hf9(Looper looper) {
        this.a = (byte) 1;
        Handler handler = new Handler(looper);
        Looper.getMainLooper();
        this.b = handler;
    }

    public hf9(Set set) {
        this.a = (byte) 0;
        this.b = new HashMap();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            gf9 gf9Var = (gf9) it.next();
            gf9Var.getClass();
            ((HashMap) this.b).put(m73.class, gf9Var.a);
        }
    }

    public hf9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public hf9(yf4 yf4Var) {
        this.a = (byte) 13;
        this.b = new File((File) yf4Var.c, "com.crashlytics.settings.json");
    }

    public hf9(boolean z) {
        this.a = (byte) 6;
        this.b = new AtomicBoolean(z);
    }

    public hf9(int i, int i2, int[] iArr) {
        this.a = (byte) 8;
        fv5[] fv5VarArr = new fv5[(iArr.length / 2) + 1];
        this.b = fv5VarArr;
        fv5 fv5Var = new fv5(i, i2);
        int i3 = 0;
        fv5VarArr[0] = fv5Var;
        while (i3 < iArr.length / 2) {
            int i4 = i3 + 1;
            int i5 = i3 << 1;
            ((fv5[]) this.b)[i4] = new fv5(iArr[i5], iArr[i5 + 1]);
            i3 = i4;
        }
    }
}
