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
public class ng9 implements ux7, dr, jx7, m5a, lb1, h67, id9, qra, ev5, xe9, vq2, z53, s40, i2a, wk8 {
    public static ng9 d;
    public final byte a;
    public final Object b;
    public static final Object c = new Object();
    public static final o0f e = new o0f((byte) 1);

    public ng9(byte b) {
        b7f b7fVar;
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
                    b7fVar = (b7f) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    b7fVar = e;
                }
                b7f[] b7fVarArr = {o0f.b, b7fVar};
                ?? obj = new Object();
                obj.a = b7fVarArr;
                Charset charset = e1f.a;
                this.b = obj;
                return;
        }
    }

    public static ng9 H0() {
        ng9 ng9Var;
        synchronized (c) {
            ng9Var = d;
            if (ng9Var == null) {
                HandlerThread handlerThread = new HandlerThread("MLHandler", 9);
                handlerThread.start();
                ng9 ng9Var2 = new ng9(handlerThread.getLooper());
                d = ng9Var2;
                ng9Var = ng9Var2;
            }
        }
        return ng9Var;
    }

    public static ng9 I0(int i) {
        boolean z;
        Point point = pl.q;
        int i2 = (int) (point.x * 0.5f);
        int i3 = (int) (point.y * 0.5f);
        if (i2 == i3) {
            return new ng9(i2, i3, new int[0]);
        }
        if (i == 3) {
            return new ng9(i2, i3, new int[]{i3, i2});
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
            return new ng9(i2, i3, new int[0]);
        }
        return new ng9(i3, i2, new int[0]);
    }

    public static Task N0(Callable callable) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        wub.c(1, new syd(callable, taskCompletionSource, (byte) 18));
        return taskCompletionSource.getTask();
    }

    @Override
    public final boolean A(boolean z, float f, v5a v5aVar) {
        return false;
    }

    @Override
    public final tad A0(View view, tad tadVar) {
        boolean z;
        tad tadVar2;
        int b;
        int c2;
        boolean z2;
        int color;
        int d2 = tadVar.d();
        op opVar = (op) this.b;
        Context context = opVar.e;
        int d3 = tadVar.d();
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
                rect.set(tadVar.b(), tadVar.d(), tadVar.c(), tadVar.a());
                ViewGroup viewGroup = opVar.K;
                Method method = wqc.a;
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
                WeakHashMap weakHashMap = zoc.a;
                tad a = soc.a(viewGroup2);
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
            tadVar2 = tadVar.f(tadVar.b(), d3, tadVar.c(), tadVar.a());
        } else {
            tadVar2 = tadVar;
        }
        return zoc.i(view, tadVar2);
    }

    @Override
    public final boolean B() {
        return false;
    }

    @Override
    public final boolean B0() {
        return false;
    }

    @Override
    public final boolean C(String str, eb1 eb1Var) {
        return false;
    }

    @Override
    public final void C0(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        ak0 ak0Var = (ak0) this.b;
        if (charSequence != null) {
            if (ak0Var.S()) {
                ak0Var.X(charSequence);
            }
            lk0 lk0Var = ak0Var.m0;
            do7 do7Var = lk0Var.q;
            if (do7Var == null) {
                do7Var = new do7();
                lk0Var.q = do7Var;
            }
            lk0.f(do7Var, null);
        }
    }

    @Override
    public final void D(long j) {
        ((zp2) this.b).presentFragment(bw1.ga(j));
    }

    @Override
    public final boolean D1(int i) {
        if (i == ((z3a) this.b).e0) {
            return true;
        }
        return false;
    }

    @Override
    public final void E(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final lm6 E0() {
        return null;
    }

    @Override
    public final View F(LaunchActivity launchActivity) {
        return null;
    }

    public v4 G0(int i) {
        return null;
    }

    @Override
    public final void I(tj5 tj5Var) {
        aj2 aj2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new k40(aj2Var, tj5Var, (byte) 1));
        }
    }

    @Override
    public final View K() {
        return ((nx3) this.b).J1;
    }

    public final void K0(hd1 hd1Var, Thread thread, Throwable th) {
        u03 u03Var = (u03) this.b;
        synchronized (u03Var) {
            String str = "Handling uncaught exception \"" + th + "\" from thread " + thread.getName();
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
            bne.a();
            try {
                try {
                    kkc.a(((e23) u03Var.e.b).b(new s03(u03Var, System.currentTimeMillis(), th, thread, hd1Var)));
                } catch (TimeoutException unused) {
                    Log.e("FirebaseCrashlytics", "Cannot send reports. Timed out while fetching settings.", null);
                }
            } catch (Exception e2) {
                Log.e("FirebaseCrashlytics", "Error handling uncaught exception", e2);
            }
        }
    }

    @Override
    public final boolean L() {
        return false;
    }

    public boolean L0(int i, int i2, Bundle bundle) {
        return false;
    }

    public final JSONObject M0() {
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
    public final int N() {
        return 0;
    }

    @Override
    public final void O() {
        ((p53) this.b).e.invalidate();
    }

    @Override
    public final int Q() {
        return ((nx3) this.b).K1;
    }

    @Override
    public final void S() {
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
    public final boolean T() {
        return false;
    }

    @Override
    public final boolean U() {
        return false;
    }

    @Override
    public final String V() {
        return ((pw0) this.b).j0;
    }

    @Override
    public final void W() {
        ((FfmpegAudioRenderer) this.b).u();
    }

    @Override
    public final Paint.FontMetricsInt X() {
        return ((qc1) this.b).f.getEditText().getPaint().getFontMetricsInt();
    }

    @Override
    public final qm8 Y() {
        return null;
    }

    @Override
    public final void Y1(ArrayList arrayList) {
        boolean z;
        z3a z3aVar = (z3a) this.b;
        for (int i = 0; i < arrayList.size(); i++) {
            z3aVar.K.add(((h2a) arrayList.get(i)).a);
        }
        al3 al3Var = z3aVar.V;
        if (al3Var != null) {
            if (z3aVar.E0 > 0) {
                z = true;
            } else {
                z = false;
            }
            al3Var.d(z, false);
        }
        z3aVar.f();
    }

    @Override
    public final boolean a0() {
        return false;
    }

    @Override
    public final void b() {
        o6d o6dVar = ((nx3) this.b).i1;
        if (o6dVar != null && o6dVar.x) {
            o6dVar.a.f0();
            o6dVar.n();
            o6dVar.g0.d(true, true);
        }
    }

    @Override
    public final float b0() {
        return a10.d(9.66f, dh0.h(((jk1) this.b).U0), 0);
    }

    @Override
    public final void c(boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        chatAttachAlertPhotoLayout.a0 = z ? (byte) 1 : (byte) 0;
        chatAttachAlertPhotoLayout.Q.h1(true);
    }

    @Override
    public final void c0() {
        nx3 nx3Var = (nx3) this.b;
        nx3Var.I1 = null;
        nx3Var.z0();
    }

    @Override
    public final lm6 c1() {
        return null;
    }

    @Override
    public final void close() {
        ((zp2) this.b).finishFragment();
    }

    @Override
    public final void d0(Exception exc) {
        qnd.d("DecoderAudioRenderer", "Audio sink error", exc);
        aj2 aj2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new h40(aj2Var, exc, (byte) 1));
        }
    }

    @Override
    public final void e(int i) {
        aj2 aj2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new he(aj2Var, i, (byte) 4));
        }
    }

    @Override
    public final boolean e0(View view) {
        return false;
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        e97 messageObject;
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
    public final void f0() {
        ((FfmpegAudioRenderer) this.b).b0 = true;
    }

    @Override
    public final boolean g() {
        return false;
    }

    @Override
    public final int g0() {
        jk1 jk1Var = (jk1) this.b;
        return jk1Var.V0 + jk1Var.W0;
    }

    @Override
    public final CharSequence getContentDescription() {
        switch (this.a) {
            case 11:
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
    public final boolean h(int i) {
        if (((ChatAttachAlertPhotoLayout) this.b).S.d(i) == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void h0(View view, boolean z) {
        if (z == ((ChatAttachAlertPhotoLayout) this.b).W && (view instanceof le8)) {
            le8 le8Var = (le8) view;
            le8Var.y.d(le8Var);
        }
    }

    @Override
    public final void i(boolean z) {
        aj2 aj2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new mic((byte) 3, aj2Var, z));
        }
    }

    @Override
    public final int i0() {
        byte b = this.a;
        return 0;
    }

    @Override
    public final long k() {
        return 0L;
    }

    @Override
    public final void l0() {
        ((nx3) this.b).A0();
    }

    @Override
    public final void m(long j) {
        FfmpegAudioRenderer ffmpegAudioRenderer = (FfmpegAudioRenderer) this.b;
        ffmpegAudioRenderer.i0 = true;
        aj2 aj2Var = ffmpegAudioRenderer.K;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new wt(aj2Var, j, (byte) 2));
        }
    }

    @Override
    public final void n(boolean z, float f) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                wl0.j1 = f;
                bua buaVar = ((wl0) obj).h1;
                buaVar.L();
                buaVar.N();
                return;
            default:
                yvb yvbVar = (yvb) ((b01) obj);
                int i = (int) (lvb.q * 100.0f);
                int i2 = (int) (f * 100.0f);
                lvb.q = f;
                if (i != i2) {
                    ThemeActivity themeActivity = yvbVar.f.e;
                    dd9 dd9Var = (dd9) themeActivity.b.L(themeActivity.g0);
                    if (dd9Var != null) {
                        ((tsb) dd9Var.a).setText(ag6.a0("AutoNightBrightnessInfo", null, 2131753779, Integer.valueOf((int) (lvb.q * 100.0f))));
                    }
                    lvb.E(true);
                    return;
                }
                return;
        }
    }

    @Override
    public final int n0() {
        return ((nx3) this.b).L1;
    }

    @Override
    public final void o(int i) {
        boolean z;
        z3a z3aVar = (z3a) this.b;
        z3aVar.E0--;
        z3aVar.f0 = i;
        if (z3aVar.g0 != i) {
            z3aVar.s.clear();
        }
        if (z3aVar.h0 != i) {
            z3aVar.J.clear();
        }
        z3aVar.O = true;
        al3 al3Var = z3aVar.V;
        if (al3Var != null) {
            if (z3aVar.E0 > 0) {
                z = true;
            } else {
                z = false;
            }
            al3Var.d(z, true);
        }
        z3aVar.f();
        al3 al3Var2 = z3aVar.V;
        if (al3Var2 != null) {
            al3Var2.c();
        }
    }

    @Override
    public final float o0() {
        return 0.0f;
    }

    @Override
    public final void onDismiss() {
        pw0 pw0Var = (pw0) this.b;
        pw0Var.v("scan_qr_popup_closed", null);
        pw0Var.i0 = false;
    }

    @Override
    public final int p() {
        return 0;
    }

    @Override
    public final void r(tj5 tj5Var) {
        aj2 aj2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new k40(aj2Var, tj5Var, (byte) 0));
        }
    }

    @Override
    public final boolean r0(int i) {
        ws6 M = ((ChatAttachAlertPhotoLayout) this.b).S.M(i);
        if (M != null && ChatAttachAlertPhotoLayout.L1.containsKey(Integer.valueOf(M.C))) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean s() {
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
    public final void u() {
        ((FfmpegAudioRenderer) this.b).h0 = true;
    }

    @Override
    public final void v(String str) {
        pw0 pw0Var = (pw0) this.b;
        try {
            pw0Var.Q = System.currentTimeMillis();
            pw0Var.v("qr_text_received", new JSONObject().put("data", str));
        } catch (JSONException e2) {
            ef4.g(e2, true);
        }
    }

    @Override
    public final boolean w0() {
        return true;
    }

    @Override
    public final void x() {
        switch (this.a) {
            case 11:
                ((wl0) this.b).h1.N();
                return;
            default:
                return;
        }
    }

    public v4 x0(int i) {
        return null;
    }

    @Override
    public final void y0(int i, int i2, CharSequence charSequence, boolean z) {
        kc1 kc1Var = ((qc1) this.b).f;
        if (kc1Var == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(kc1Var.getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                ux3.l(spannableStringBuilder, kc1Var.getEditText().getPaint().getFontMetricsInt(), false);
            }
            kc1Var.setText(spannableStringBuilder);
            kc1Var.setSelection(i + charSequence.length());
        } catch (Exception e2) {
            ef4.g(e2, true);
        }
    }

    @Override
    public final boolean z() {
        nx3 nx3Var = (nx3) this.b;
        if (nx3Var.J1 == nx3Var.h1 && nx3Var.t1 && "inapp".equals(kh7.s1(nx3Var.a).n4.T0.f)) {
            return false;
        }
        return true;
    }

    @Override
    public final void z0(long j, int i, long j2) {
        aj2 aj2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) aj2Var.b;
        if (handler != null) {
            handler.post(new j40(aj2Var, i, j, j2, (byte) 0));
        }
    }

    private final void J0() {
    }

    @Override
    public final void P() {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void t0() {
    }

    @Override
    public final void v0() {
    }

    @Override
    public final void y() {
    }

    @Override
    public final void D0(int i) {
    }

    @Override
    public final void F0(String str) {
    }

    @Override
    public final void G(View view) {
    }

    @Override
    public final void J(View view) {
    }

    @Override
    public final void M(al8 al8Var) {
    }

    @Override
    public final void R(float f) {
    }

    @Override
    public final void Z(boolean z) {
    }

    public void a(int i) {
    }

    @Override
    public final void d(long j) {
    }

    @Override
    public final void j0(View view) {
    }

    @Override
    public final void l(View view) {
    }

    @Override
    public final void m0(sm7 sm7Var) {
    }

    public void p0(int i) {
    }

    @Override
    public final void q0(boolean z) {
    }

    @Override
    public final void q(SurfaceTexture surfaceTexture, Bitmap bitmap) {
    }

    @Override
    public final void s0(int i, ArrayList arrayList) {
    }

    @Override
    public final void H(View view, float f, float f2) {
    }

    @Override
    public final void k0(TLRPC.TL_document tL_document, String str, Object obj) {
    }

    @Override
    public final void u0(Canvas canvas, int i, int i2) {
    }

    @Override
    public final void w(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
    }

    public ng9(Looper looper) {
        this.a = (byte) 1;
        Handler handler = new Handler(looper);
        Looper.getMainLooper();
        this.b = handler;
    }

    public ng9(Set set) {
        this.a = (byte) 0;
        this.b = new HashMap();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            mg9 mg9Var = (mg9) it.next();
            mg9Var.getClass();
            ((HashMap) this.b).put(m73.class, mg9Var.a);
        }
    }

    public ng9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public ng9(jg4 jg4Var) {
        this.a = (byte) 14;
        this.b = new File((File) jg4Var.c, "com.crashlytics.settings.json");
    }

    public ng9(boolean z) {
        this.a = (byte) 7;
        this.b = new AtomicBoolean(z);
    }

    public ng9(int i, int i2, int[] iArr) {
        this.a = (byte) 9;
        pv5[] pv5VarArr = new pv5[(iArr.length / 2) + 1];
        this.b = pv5VarArr;
        pv5 pv5Var = new pv5(i, i2);
        int i3 = 0;
        pv5VarArr[0] = pv5Var;
        while (i3 < iArr.length / 2) {
            int i4 = i3 + 1;
            int i5 = i3 << 1;
            ((pv5[]) this.b)[i4] = new pv5(iArr[i5], iArr[i5 + 1]);
            i3 = i4;
        }
    }
}
