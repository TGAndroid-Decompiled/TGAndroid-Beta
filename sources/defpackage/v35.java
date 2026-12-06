package defpackage;

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.text.SpannableStringBuilder;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.media3.decoder.ffmpeg.FfmpegAudioRenderer;
import j$.util.DesugarCollections;
import java.io.File;
import java.io.FileInputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.o;
public final class v35 implements s67, n77, w5a, lb6, qb1, n67, rd9, dsa, jv5, hf9, zq2, j43, d63, x40, t2a, dl8, td9, nmc {
    public static volatile v35 c;
    public static final rod d = new rod((byte) 2);
    public final byte a;
    public final Object b;

    public v35(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                lne lneVar = lne.c;
                crd crdVar = new crd(new nle[]{esf.h, d});
                Charset charset = kge.a;
                this.b = crdVar;
                return;
            default:
                this.b = new HashSet();
                return;
        }
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final boolean B(u67 u67Var, MenuItem menuItem) {
        g9 g9Var = ((ActionMenuView) this.b).Q;
        if (g9Var != null) {
            Iterator it = ((CopyOnWriteArrayList) ((Toolbar) ((n59) g9Var).b).a0.c).iterator();
            while (it.hasNext()) {
                if (((ht4) it.next()).a.p()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean B0(int i) {
        ct6 M = ((ChatAttachAlertPhotoLayout) this.b).S.M(i);
        if (M != null && ChatAttachAlertPhotoLayout.L1.containsKey(Integer.valueOf(M.C))) {
            return true;
        }
        return false;
    }

    @Override
    public final void C(String str) {
        uw0 uw0Var = (uw0) this.b;
        try {
            uw0Var.Q = System.currentTimeMillis();
            uw0Var.v("qr_text_received", new JSONObject().put("data", str));
        } catch (JSONException e) {
            if4.g(e, true);
        }
    }

    @Override
    public final qm6 C0() {
        return null;
    }

    @Override
    public final boolean D(int i) {
        if (((ChatAttachAlertPhotoLayout) this.b).S.d(i) == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void E() {
        ((FfmpegAudioRenderer) this.b).h0 = true;
    }

    @Override
    public final void F(Object obj) {
        x23 x23Var = (x23) obj;
        x23Var.getClass();
        bc1 bc1Var = (bc1) this.b;
        if (bc1Var.r() instanceof ht7) {
            bc1Var.resumeWith(new il9(x23Var));
        }
    }

    @Override
    public final void G0(int i, int i2, CharSequence charSequence, boolean z) {
        pc1 pc1Var = ((vc1) this.b).f;
        if (pc1Var == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(pc1Var.getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                yx3.l(spannableStringBuilder, pc1Var.getEditText().getPaint().getFontMetricsInt(), false);
            }
            pc1Var.setText(spannableStringBuilder);
            pc1Var.setSelection(i + charSequence.length());
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final boolean H0() {
        return true;
    }

    @Override
    public final boolean I() {
        rx3 rx3Var = (rx3) this.b;
        if (rx3Var.J1 == rx3Var.h1 && rx3Var.t1 && "inapp".equals(qh7.s1(rx3Var.a).n4.T0.f)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean I0(u67 u67Var) {
        Window.Callback callback;
        tp tpVar = (tp) this.b;
        if (u67Var == u67Var.k() && tpVar.P && (callback = tpVar.f.getCallback()) != null && !tpVar.a0) {
            callback.onMenuOpened(108, u67Var);
            return true;
        }
        return true;
    }

    @Override
    public final boolean J(boolean z, float f, f6a f6aVar) {
        return false;
    }

    @Override
    public final void J0(long j, int i, long j2) {
        fj2 fj2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) fj2Var.b;
        if (handler != null) {
            handler.post(new o40(fj2Var, i, j, j2, (byte) 0));
        }
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final boolean K0() {
        return false;
    }

    @Override
    public final boolean L(String str, jb1 jb1Var) {
        return false;
    }

    @Override
    public final void M(long j) {
        ((dq2) this.b).presentFragment(gw1.ga(j));
    }

    @Override
    public final void N(Rect rect) {
        rect.setEmpty();
    }

    public final Set N0() {
        Set unmodifiableSet;
        synchronized (((HashSet) this.b)) {
            unmodifiableSet = DesugarCollections.unmodifiableSet((HashSet) this.b);
        }
        return unmodifiableSet;
    }

    @Override
    public final View O(LaunchActivity launchActivity) {
        return null;
    }

    public final void O0() {
        ((ms4) this.b).d.R();
    }

    @Override
    public final void P1(u67 u67Var) {
        he9 he9Var = ((ActionMenuView) this.b).L;
        if (he9Var != null) {
            he9Var.P1(u67Var);
        }
    }

    @Override
    public final void R(zj5 zj5Var) {
        fj2 fj2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) fj2Var.b;
        if (handler != null) {
            handler.post(new p40(fj2Var, zj5Var, (byte) 1));
        }
    }

    public final void R0(md1 md1Var, Thread thread, Throwable th) {
        z03 z03Var = (z03) this.b;
        synchronized (z03Var) {
            String str = "Handling uncaught exception \"" + th + "\" from thread " + thread.getName();
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
            hne.a();
            try {
                try {
                    rkc.a(((j23) z03Var.e.b).b(new x03(z03Var, System.currentTimeMillis(), th, thread, md1Var)));
                } catch (TimeoutException unused) {
                    Log.e("FirebaseCrashlytics", "Cannot send reports. Timed out while fetching settings.", null);
                }
            } catch (Exception e) {
                Log.e("FirebaseCrashlytics", "Error handling uncaught exception", e);
            }
        }
    }

    public final JSONObject S0() {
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
                        jSONObject = new JSONObject(dp2.l(fileInputStream));
                        fileInputStream2 = fileInputStream;
                    } catch (Exception e) {
                        e = e;
                        Log.e("FirebaseCrashlytics", "Failed to fetch cached settings", e);
                        dp2.b(fileInputStream, "Error while closing settings cache file.");
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileInputStream2 = fileInputStream;
                    dp2.b(fileInputStream2, "Error while closing settings cache file.");
                    throw th;
                }
            } else {
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", "Settings file does not exist.", null);
                }
                jSONObject = null;
            }
            dp2.b(fileInputStream2, "Error while closing settings cache file.");
            return jSONObject;
        } catch (Exception e2) {
            e = e2;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            dp2.b(fileInputStream2, "Error while closing settings cache file.");
            throw th;
        }
    }

    @Override
    public final View T() {
        return ((rx3) this.b).J1;
    }

    @Override
    public final boolean U() {
        return false;
    }

    @Override
    public final qm6 V0() {
        return null;
    }

    @Override
    public final int W() {
        return 0;
    }

    @Override
    public final void W1(ArrayList arrayList) {
        boolean z;
        j4a j4aVar = (j4a) this.b;
        for (int i = 0; i < arrayList.size(); i++) {
            j4aVar.K.add(((s2a) arrayList.get(i)).a);
        }
        gl3 gl3Var = j4aVar.V;
        if (gl3Var != null) {
            if (j4aVar.E0 > 0) {
                z = true;
            } else {
                z = false;
            }
            gl3Var.d(z, false);
        }
        j4aVar.f();
    }

    @Override
    public final void X() {
        ((t53) this.b).e.invalidate();
    }

    @Override
    public final int Z() {
        return ((rx3) this.b).K1;
    }

    @Override
    public final void b() {
        v6d v6dVar = ((rx3) this.b).i1;
        if (v6dVar != null && v6dVar.x) {
            v6dVar.a.f0();
            v6dVar.n();
            v6dVar.g0.d(true, true);
        }
    }

    @Override
    public final void b0() {
        boolean z;
        dq2 dq2Var = (dq2) this.b;
        in0 in0Var = dq2Var.a;
        ar2 ar2Var = dq2Var.w;
        if (ar2Var.n && ar2Var.l == 0) {
            z = true;
        } else {
            z = false;
        }
        in0Var.a(z, true);
        dq2Var.d.h3.O(true);
    }

    @Override
    public final boolean mo5c(float f, float f2, int i, View view) {
        gk4 gk4Var = (gk4) this.b;
        if (view instanceof hma) {
            gk4Var.f(((hma) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof kma) {
            gk4Var.f(((kma) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof cma) {
            gk4Var.f(((cma) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof xy2) {
            gk4Var.f(((xy2) view).getMessageObject(), view, 0);
            return true;
        } else {
            if (view instanceof sh3) {
                if (!gk4Var.p0.v()) {
                    sh3 sh3Var = (sh3) view;
                    if (sh3Var.a0(f)) {
                        gk4Var.j0.w(sh3Var);
                        return true;
                    }
                }
                gk4Var.f(((sh3) view).getMessage(), view, 0);
            }
            return true;
        }
    }

    @Override
    public final String c0() {
        return ((uw0) this.b).j0;
    }

    @Override
    public final void close() {
        ((dq2) this.b).finishFragment();
    }

    @Override
    public final void d(int i) {
        fj2 fj2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) fj2Var.b;
        if (handler != null) {
            handler.post(new ne(fj2Var, i, (byte) 4));
        }
    }

    @Override
    public final boolean d0() {
        return false;
    }

    @Override
    public final void e(u67 u67Var, boolean z) {
        boolean z2;
        int i;
        sp spVar;
        tp tpVar = (tp) this.b;
        u67 k = u67Var.k();
        int i2 = 0;
        if (k != u67Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            u67Var = k;
        }
        sp[] spVarArr = tpVar.V;
        if (spVarArr != null) {
            i = spVarArr.length;
        } else {
            i = 0;
        }
        while (true) {
            if (i2 < i) {
                spVar = spVarArr[i2];
                if (spVar != null && spVar.h == u67Var) {
                    break;
                }
                i2++;
            } else {
                spVar = null;
                break;
            }
        }
        if (spVar != null) {
            if (z2) {
                tpVar.f(spVar.a, spVar, k);
                tpVar.h(spVar, true);
                return;
            }
            tpVar.h(spVar, z);
        }
    }

    @Override
    public final boolean e0() {
        return false;
    }

    @Override
    public final void f0() {
        ((FfmpegAudioRenderer) this.b).u();
    }

    @Override
    public final boolean g() {
        return false;
    }

    @Override
    public final Paint.FontMetricsInt g0() {
        return ((vc1) this.b).f.getEditText().getPaint().getFontMetricsInt();
    }

    @Override
    public final CharSequence getContentDescription() {
        switch (this.a) {
            case 6:
                tx txVar = (tx) this.b;
                byte b = txVar.b;
                return String.valueOf(Math.round((txVar.a.getProgress() * (txVar.c - b)) + b));
            default:
                return " ";
        }
    }

    @Override
    public final long getDuration() {
        return 0L;
    }

    @Override
    public final void h(boolean z) {
        fj2 fj2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) fj2Var.b;
        if (handler != null) {
            handler.post(new tic((byte) 3, fj2Var, z));
        }
    }

    @Override
    public final int h0() {
        switch (this.a) {
            case 6:
                tx txVar = (tx) this.b;
                return txVar.c - txVar.b;
            default:
                return 0;
        }
    }

    @Override
    public final xm8 i0() {
        return null;
    }

    @Override
    public final void invalidate() {
        ((ap4) this.b).o.invalidate();
    }

    @Override
    public final void j() {
        ((gk4) this.b).j0.finish();
    }

    @Override
    public final long k() {
        return 0L;
    }

    @Override
    public final boolean k0() {
        return false;
    }

    @Override
    public final float l0() {
        return f10.d(9.66f, hh0.h(((pk1) this.b).U0), 0);
    }

    @Override
    public final void m(long j) {
        FfmpegAudioRenderer ffmpegAudioRenderer = (FfmpegAudioRenderer) this.b;
        ffmpegAudioRenderer.i0 = true;
        fj2 fj2Var = ffmpegAudioRenderer.K;
        Handler handler = (Handler) fj2Var.b;
        if (handler != null) {
            handler.post(new bu(fj2Var, j, (byte) 2));
        }
    }

    @Override
    public final void m0() {
        rx3 rx3Var = (rx3) this.b;
        rx3Var.I1 = null;
        rx3Var.z0();
    }

    @Override
    public final void n(boolean z, float f) {
        byte b;
        switch (this.a) {
            case 6:
                tx txVar = (tx) this.b;
                int round = Math.round(((txVar.c - b) * f) + txVar.b);
                if (round != fma.U0) {
                    fma.U0 = round;
                    SharedPreferences.Editor edit = qh7.e1().edit();
                    edit.putInt("iv_font_size", fma.U0);
                    edit.commit();
                    txVar.f.v0[0].getAdapter().E.clear();
                    o oVar = txVar.f;
                    for (int i = 0; i < 2; i++) {
                        oVar.v0[i].c.f();
                        vx vxVar = oVar.v0[i].c;
                        ArrayList arrayList = vxVar.d;
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList.get(i2);
                            if (pageBlock != null) {
                                pageBlock.cachedWidth = 0;
                                pageBlock.cachedHeight = 0;
                            }
                        }
                        Utilities.e.a(vxVar.M);
                        Utilities.e.c(vxVar.M, 100L);
                    }
                    txVar.invalidate();
                    return;
                }
                return;
            default:
                fwb fwbVar = (fwb) ((g01) this.b);
                int i3 = (int) (svb.q * 100.0f);
                int i4 = (int) (f * 100.0f);
                svb.q = f;
                if (i3 != i4) {
                    ThemeActivity themeActivity = fwbVar.f.e;
                    md9 md9Var = (md9) themeActivity.b.L(themeActivity.g0);
                    if (md9Var != null) {
                        ((atb) md9Var.a).setText(fg6.a0("AutoNightBrightnessInfo", null, 2131753779, Integer.valueOf((int) (svb.q * 100.0f))));
                    }
                    svb.E(true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void n0(Exception exc) {
        vnd.d("DecoderAudioRenderer", "Audio sink error", exc);
        fj2 fj2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) fj2Var.b;
        if (handler != null) {
            handler.post(new m40(fj2Var, exc, (byte) 1));
        }
    }

    @Override
    public final void o(float f) {
        ((gk4) this.b).j0.o(f);
    }

    @Override
    public final boolean o0(View view) {
        return false;
    }

    @Override
    public final void onDismiss() {
        uw0 uw0Var = (uw0) this.b;
        uw0Var.v("scan_qr_popup_closed", null);
        uw0Var.i0 = false;
    }

    @Override
    public final void onResult(Object obj) {
        f33 f33Var = (f33) obj;
        f33Var.getClass();
        bc1 bc1Var = (bc1) this.b;
        if (bc1Var.r() instanceof ht7) {
            bc1Var.resumeWith(f33Var);
        }
    }

    @Override
    public final void p(int i) {
        boolean z;
        j4a j4aVar = (j4a) this.b;
        j4aVar.E0--;
        j4aVar.f0 = i;
        if (j4aVar.g0 != i) {
            j4aVar.s.clear();
        }
        if (j4aVar.h0 != i) {
            j4aVar.J.clear();
        }
        j4aVar.O = true;
        gl3 gl3Var = j4aVar.V;
        if (gl3Var != null) {
            if (j4aVar.E0 > 0) {
                z = true;
            } else {
                z = false;
            }
            gl3Var.d(z, true);
        }
        j4aVar.f();
        gl3 gl3Var2 = j4aVar.V;
        if (gl3Var2 != null) {
            gl3Var2.c();
        }
    }

    @Override
    public final int p0() {
        pk1 pk1Var = (pk1) this.b;
        return pk1Var.V0 + pk1Var.W0;
    }

    @Override
    public final int q() {
        return 0;
    }

    @Override
    public final void q0() {
        ((od0) this.b).a.invalidate();
    }

    @Override
    public final void r(boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        chatAttachAlertPhotoLayout.a0 = z ? (byte) 1 : (byte) 0;
        chatAttachAlertPhotoLayout.Q.i1(true);
    }

    @Override
    public final void r0() {
        ((FfmpegAudioRenderer) this.b).b0 = true;
    }

    @Override
    public final void s0(View view, boolean z) {
        if (z == ((ChatAttachAlertPhotoLayout) this.b).W && (view instanceof se8)) {
            se8 se8Var = (se8) view;
            se8Var.y.c(se8Var);
        }
    }

    @Override
    public final boolean s1(int i) {
        if (i == ((j4a) this.b).e0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean u() {
        return false;
    }

    @Override
    public final boolean v(float f) {
        return false;
    }

    @Override
    public final void v0() {
        ((rx3) this.b).A0();
    }

    @Override
    public final void w(zj5 zj5Var) {
        fj2 fj2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) fj2Var.b;
        if (handler != null) {
            handler.post(new p40(fj2Var, zj5Var, (byte) 0));
        }
    }

    @Override
    public final void x() {
        byte b = this.a;
    }

    @Override
    public final int x0() {
        return ((rx3) this.b).L1;
    }

    @Override
    public final void y(boolean z) {
        Runnable runnable = ((pk1) this.b).S0;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final float y0() {
        return 0.0f;
    }

    private final void P0() {
    }

    private final void Q0() {
    }

    @Override
    public final void D0() {
    }

    @Override
    public final void F0() {
    }

    @Override
    public final void H() {
    }

    @Override
    public final void Y() {
    }

    @Override
    public final void a() {
    }

    @Override
    public final void i() {
    }

    @Override
    public final void z() {
    }

    @Override
    public final void L0(int i) {
    }

    @Override
    public final void M0(String str) {
    }

    @Override
    public final void P(View view) {
    }

    @Override
    public final void S(View view) {
    }

    @Override
    public final void V(hl8 hl8Var) {
    }

    @Override
    public final void a0(float f) {
    }

    @Override
    public final void f(long j) {
    }

    @Override
    public final void j0(boolean z) {
    }

    @Override
    public final void l(View view) {
    }

    @Override
    public final void s(boolean z) {
    }

    @Override
    public final void t0(View view) {
    }

    @Override
    public final void w0(ym7 ym7Var) {
    }

    @Override
    public final void z0(boolean z) {
    }

    @Override
    public final void A0(int i, ArrayList arrayList) {
    }

    @Override
    public final void t(SurfaceTexture surfaceTexture, Bitmap bitmap) {
    }

    public v35(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public v35(ng4 ng4Var) {
        this.a = (byte) 11;
        this.b = new File((File) ng4Var.c, "com.crashlytics.settings.json");
    }

    @Override
    public final void E0(Canvas canvas, int i, int i2) {
    }

    @Override
    public final void G(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
    }

    @Override
    public final void Q(View view, float f, float f2) {
    }

    @Override
    public final void u0(TLRPC.TL_document tL_document, String str, Object obj) {
    }

    @Override
    public final void c(float f, float f2, int i, View view) {
        k97 messageObject;
        dh1 dh1Var = (dh1) this.b;
        HashSet hashSet = dh1Var.r0;
        if ((view instanceof km1) && (messageObject = ((km1) view).getMessageObject()) != null) {
            long j = messageObject.J0;
            if (j != -1) {
                if (hashSet.contains(Long.valueOf(j))) {
                    hashSet.remove(Long.valueOf(messageObject.J0));
                } else {
                    hashSet.add(Long.valueOf(messageObject.J0));
                }
                dh1Var.a1(true);
                dh1Var.O0();
                dh1Var.F.f();
                return;
            }
        }
        dh1Var.M0(view, f, f2);
    }
}
