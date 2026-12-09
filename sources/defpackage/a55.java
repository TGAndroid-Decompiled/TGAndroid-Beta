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
public final class a55 implements w77, r87, q6a, qc6, vb1, r77, we9, zsa, nw5, lg9, er2, p43, j63, c50, o3a, km8, ye9, jnc {
    public static volatile a55 c;
    public static final kpd d = new kpd((byte) 2);
    public final byte a;
    public final Object b;

    public a55(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                eoe eoeVar = eoe.c;
                ehd ehdVar = new ehd(new gme[]{xsf.h, d}, (byte) 7);
                Charset charset = dhe.a;
                this.b = ehdVar;
                return;
            default:
                this.b = new HashSet();
                return;
        }
    }

    @Override
    public final boolean A(y77 y77Var, MenuItem menuItem) {
        g9 g9Var = ((ActionMenuView) this.b).Q;
        if (g9Var != null) {
            Iterator it = ((CopyOnWriteArrayList) ((Toolbar) ((wl8) g9Var).b).a0.c).iterator();
            while (it.hasNext()) {
                if (((nt4) it.next()).a.p()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean A0(int i) {
        hu6 M = ((ChatAttachAlertPhotoLayout) this.b).S.M(i);
        if (M != null && ChatAttachAlertPhotoLayout.L1.containsKey(Integer.valueOf(M.C))) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean B() {
        return false;
    }

    @Override
    public final void C(String str) {
        zw0 zw0Var = (zw0) this.b;
        try {
            zw0Var.Q = System.currentTimeMillis();
            zw0Var.v("qr_text_received", new JSONObject().put("data", str));
        } catch (JSONException e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final boolean D(int i) {
        if (((ChatAttachAlertPhotoLayout) this.b).S.d(i) == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean D1(int i) {
        if (i == ((d5a) this.b).e0) {
            return true;
        }
        return false;
    }

    @Override
    public final void E() {
        ((FfmpegAudioRenderer) this.b).h0 = true;
    }

    @Override
    public final wn6 E0() {
        return null;
    }

    @Override
    public final void F(Object obj) {
        d33 d33Var = (d33) obj;
        d33Var.getClass();
        gc1 gc1Var = (gc1) this.b;
        if (gc1Var.r() instanceof mu7) {
            gc1Var.resumeWith(new cm9(d33Var));
        }
    }

    @Override
    public final void G0(int i, int i2, CharSequence charSequence, boolean z) {
        uc1 uc1Var = ((ad1) this.b).f;
        if (uc1Var == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(uc1Var.getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                dy3.l(spannableStringBuilder, uc1Var.getEditText().getPaint().getFontMetricsInt(), false);
            }
            uc1Var.setText(spannableStringBuilder);
            uc1Var.setSelection(i + charSequence.length());
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final boolean H0() {
        return true;
    }

    @Override
    public final boolean I() {
        wx3 wx3Var = (wx3) this.b;
        if (wx3Var.J1 == wx3Var.h1 && wx3Var.t1 && "inapp".equals(xi7.s1(wx3Var.a).n4.T0.f)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean I0(y77 y77Var) {
        Window.Callback callback;
        aq aqVar = (aq) this.b;
        if (y77Var == y77Var.k() && aqVar.P && (callback = aqVar.f.getCallback()) != null && !aqVar.a0) {
            callback.onMenuOpened(108, y77Var);
            return true;
        }
        return true;
    }

    @Override
    public final boolean J(boolean z, float f, z6a z6aVar) {
        return false;
    }

    @Override
    public final void J0(long j, int i, long j2) {
        jj2 jj2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) jj2Var.b;
        if (handler != null) {
            handler.post(new t40(jj2Var, i, j, j2, (byte) 0));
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
    public final boolean L(String str, ob1 ob1Var) {
        return false;
    }

    @Override
    public final void M(long j) {
        ((iq2) this.b).presentFragment(kw1.ga(j));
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
        ((ss4) this.b).d.R();
    }

    @Override
    public final void R(dl5 dl5Var) {
        jj2 jj2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) jj2Var.b;
        if (handler != null) {
            handler.post(new u40(jj2Var, dl5Var, (byte) 1));
        }
    }

    public final void R0(rd1 rd1Var, Thread thread, Throwable th) {
        e13 e13Var = (e13) this.b;
        synchronized (e13Var) {
            String str = "Handling uncaught exception \"" + th + "\" from thread " + thread.getName();
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
            aoe.a();
            try {
                try {
                    llc.a(((o23) e13Var.e.b).b(new c13(e13Var, System.currentTimeMillis(), th, thread, rd1Var)));
                } catch (TimeoutException unused) {
                    Log.e("FirebaseCrashlytics", "Cannot send reports. Timed out while fetching settings.", null);
                }
            } catch (Exception e) {
                Log.e("FirebaseCrashlytics", "Error handling uncaught exception", e);
            }
        }
    }

    @Override
    public final void R1(y77 y77Var) {
        n19 n19Var = ((ActionMenuView) this.b).L;
        if (n19Var != null) {
            n19Var.R1(y77Var);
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
    public final View T() {
        return ((wx3) this.b).J1;
    }

    @Override
    public final boolean U() {
        return false;
    }

    @Override
    public final int W() {
        return 0;
    }

    @Override
    public final void X() {
        ((z53) this.b).e.invalidate();
    }

    @Override
    public final void Y1(ArrayList arrayList) {
        boolean z;
        d5a d5aVar = (d5a) this.b;
        for (int i = 0; i < arrayList.size(); i++) {
            d5aVar.K.add(((n3a) arrayList.get(i)).a);
        }
        kl3 kl3Var = d5aVar.V;
        if (kl3Var != null) {
            if (d5aVar.E0 > 0) {
                z = true;
            } else {
                z = false;
            }
            kl3Var.d(z, false);
        }
        d5aVar.f();
    }

    @Override
    public final int Z() {
        return ((wx3) this.b).K1;
    }

    @Override
    public final wn6 Z0() {
        return null;
    }

    @Override
    public final void b() {
        p7d p7dVar = ((wx3) this.b).i1;
        if (p7dVar != null && p7dVar.x) {
            p7dVar.a.f0();
            p7dVar.n();
            p7dVar.g0.d(true, true);
        }
    }

    @Override
    public final void b0() {
        boolean z;
        iq2 iq2Var = (iq2) this.b;
        nn0 nn0Var = iq2Var.a;
        fr2 fr2Var = iq2Var.w;
        if (fr2Var.n && fr2Var.l == 0) {
            z = true;
        } else {
            z = false;
        }
        nn0Var.a(z, true);
        iq2Var.d.h3.O(true);
    }

    @Override
    public final boolean mo0c(float f, float f2, int i, View view) {
        kk4 kk4Var = (kk4) this.b;
        if (view instanceof dna) {
            kk4Var.f(((dna) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof gna) {
            kk4Var.f(((gna) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof yma) {
            kk4Var.f(((yma) view).getMessage(), view, 0);
            return true;
        } else if (view instanceof cz2) {
            kk4Var.f(((cz2) view).getMessageObject(), view, 0);
            return true;
        } else {
            if (view instanceof yh3) {
                if (!kk4Var.p0.x()) {
                    yh3 yh3Var = (yh3) view;
                    if (yh3Var.Y(f)) {
                        kk4Var.j0.o(yh3Var);
                        return true;
                    }
                }
                kk4Var.f(((yh3) view).getMessage(), view, 0);
            }
            return true;
        }
    }

    @Override
    public final String c0() {
        return ((zw0) this.b).j0;
    }

    @Override
    public final void close() {
        ((iq2) this.b).finishFragment();
    }

    @Override
    public final void d(int i) {
        jj2 jj2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) jj2Var.b;
        if (handler != null) {
            handler.post(new be(jj2Var, i, (byte) 5));
        }
    }

    @Override
    public final boolean d0() {
        return false;
    }

    @Override
    public final void e(y77 y77Var, boolean z) {
        boolean z2;
        int i;
        zp zpVar;
        aq aqVar = (aq) this.b;
        y77 k = y77Var.k();
        int i2 = 0;
        if (k != y77Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            y77Var = k;
        }
        zp[] zpVarArr = aqVar.V;
        if (zpVarArr != null) {
            i = zpVarArr.length;
        } else {
            i = 0;
        }
        while (true) {
            if (i2 < i) {
                zpVar = zpVarArr[i2];
                if (zpVar != null && zpVar.h == y77Var) {
                    break;
                }
                i2++;
            } else {
                zpVar = null;
                break;
            }
        }
        if (zpVar != null) {
            if (z2) {
                aqVar.f(zpVar.a, zpVar, k);
                aqVar.h(zpVar, true);
                return;
            }
            aqVar.h(zpVar, z);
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
        return ((ad1) this.b).f.getEditText().getPaint().getFontMetricsInt();
    }

    @Override
    public final CharSequence getContentDescription() {
        switch (this.a) {
            case 6:
                yx yxVar = (yx) this.b;
                byte b = yxVar.b;
                return String.valueOf(Math.round((yxVar.a.getProgress() * (yxVar.c - b)) + b));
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
        jj2 jj2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) jj2Var.b;
        if (handler != null) {
            handler.post(new mjc((byte) 3, jj2Var, z));
        }
    }

    @Override
    public final eo8 h0() {
        return null;
    }

    @Override
    public final int i0() {
        switch (this.a) {
            case 6:
                yx yxVar = (yx) this.b;
                return yxVar.c - yxVar.b;
            default:
                return 0;
        }
    }

    @Override
    public final void invalidate() {
        ((gp4) this.b).o.invalidate();
    }

    @Override
    public final void j() {
        ((kk4) this.b).j0.finish();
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
        return k10.d(9.66f, nh0.h(((vk1) this.b).U0), 0);
    }

    @Override
    public final void m(long j) {
        FfmpegAudioRenderer ffmpegAudioRenderer = (FfmpegAudioRenderer) this.b;
        ffmpegAudioRenderer.i0 = true;
        jj2 jj2Var = ffmpegAudioRenderer.K;
        Handler handler = (Handler) jj2Var.b;
        if (handler != null) {
            handler.post(new gu(jj2Var, j, (byte) 2));
        }
    }

    @Override
    public final void m0() {
        wx3 wx3Var = (wx3) this.b;
        wx3Var.I1 = null;
        wx3Var.z0();
    }

    @Override
    public final void n(boolean z, float f) {
        byte b;
        switch (this.a) {
            case 6:
                yx yxVar = (yx) this.b;
                int round = Math.round(((yxVar.c - b) * f) + yxVar.b);
                if (round != bna.U0) {
                    bna.U0 = round;
                    SharedPreferences.Editor edit = xi7.e1().edit();
                    edit.putInt("iv_font_size", bna.U0);
                    edit.commit();
                    yxVar.f.v0[0].getAdapter().E.clear();
                    o oVar = yxVar.f;
                    for (int i = 0; i < 2; i++) {
                        oVar.v0[i].c.f();
                        ay ayVar = oVar.v0[i].c;
                        ArrayList arrayList = ayVar.d;
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList.get(i2);
                            if (pageBlock != null) {
                                pageBlock.cachedWidth = 0;
                                pageBlock.cachedHeight = 0;
                            }
                        }
                        Utilities.e.a(ayVar.M);
                        Utilities.e.c(ayVar.M, 100L);
                    }
                    yxVar.invalidate();
                    return;
                }
                return;
            default:
                axb axbVar = (axb) ((l01) this.b);
                int i3 = (int) (nwb.q * 100.0f);
                int i4 = (int) (f * 100.0f);
                nwb.q = f;
                if (i3 != i4) {
                    ThemeActivity themeActivity = axbVar.f.e;
                    re9 re9Var = (re9) themeActivity.b.L(themeActivity.g0);
                    if (re9Var != null) {
                        ((wtb) re9Var.a).setText(kh6.a0("AutoNightBrightnessInfo", null, 2131753779, Integer.valueOf((int) (nwb.q * 100.0f))));
                    }
                    nwb.E(true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void n0(Exception exc) {
        ood.d("DecoderAudioRenderer", "Audio sink error", exc);
        jj2 jj2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) jj2Var.b;
        if (handler != null) {
            handler.post(new r40(jj2Var, exc, (byte) 1));
        }
    }

    @Override
    public final void o(float f) {
        ((kk4) this.b).j0.h(f);
    }

    @Override
    public final int o0() {
        vk1 vk1Var = (vk1) this.b;
        return vk1Var.V0 + vk1Var.W0;
    }

    @Override
    public final void onDismiss() {
        zw0 zw0Var = (zw0) this.b;
        zw0Var.v("scan_qr_popup_closed", null);
        zw0Var.i0 = false;
    }

    @Override
    public final void onResult(Object obj) {
        l33 l33Var = (l33) obj;
        l33Var.getClass();
        gc1 gc1Var = (gc1) this.b;
        if (gc1Var.r() instanceof mu7) {
            gc1Var.resumeWith(l33Var);
        }
    }

    @Override
    public final void p(int i) {
        boolean z;
        d5a d5aVar = (d5a) this.b;
        d5aVar.E0--;
        d5aVar.f0 = i;
        if (d5aVar.g0 != i) {
            d5aVar.s.clear();
        }
        if (d5aVar.h0 != i) {
            d5aVar.J.clear();
        }
        d5aVar.O = true;
        kl3 kl3Var = d5aVar.V;
        if (kl3Var != null) {
            if (d5aVar.E0 > 0) {
                z = true;
            } else {
                z = false;
            }
            kl3Var.d(z, true);
        }
        d5aVar.f();
        kl3 kl3Var2 = d5aVar.V;
        if (kl3Var2 != null) {
            kl3Var2.c();
        }
    }

    @Override
    public final boolean p0(View view) {
        return false;
    }

    @Override
    public final int q() {
        return 0;
    }

    @Override
    public final void q0() {
        ((td0) this.b).a.invalidate();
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
        if (z == ((ChatAttachAlertPhotoLayout) this.b).W && (view instanceof xf8)) {
            xf8 xf8Var = (xf8) view;
            xf8Var.y.c(xf8Var);
        }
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
        ((wx3) this.b).A0();
    }

    @Override
    public final void w() {
        byte b = this.a;
    }

    @Override
    public final void x(boolean z) {
        Runnable runnable = ((vk1) this.b).S0;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final int x0() {
        return ((wx3) this.b).L1;
    }

    @Override
    public final void y(dl5 dl5Var) {
        jj2 jj2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) jj2Var.b;
        if (handler != null) {
            handler.post(new u40(jj2Var, dl5Var, (byte) 0));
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
    public final void C0() {
    }

    @Override
    public final void F0() {
    }

    @Override
    public final void H() {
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
    public final void V(om8 om8Var) {
    }

    @Override
    public final void Y() {
    }

    @Override
    public final void a() {
    }

    @Override
    public final void a0(float f) {
    }

    @Override
    public final void f(long j) {
    }

    @Override
    public final void i() {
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
    public final void w0(eo7 eo7Var) {
    }

    @Override
    public final void z() {
    }

    @Override
    public final void z0(boolean z) {
    }

    public a55(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public a55(rg4 rg4Var) {
        this.a = (byte) 11;
        this.b = new File((File) rg4Var.c, "com.crashlytics.settings.json");
    }

    @Override
    public final void B0(int i, ArrayList arrayList) {
    }

    @Override
    public final void t(SurfaceTexture surfaceTexture, Bitmap bitmap) {
    }

    @Override
    public final void D0(Canvas canvas, int i, int i2) {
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
        pa7 messageObject;
        hh1 hh1Var = (hh1) this.b;
        HashSet hashSet = hh1Var.r0;
        if ((view instanceof pm1) && (messageObject = ((pm1) view).getMessageObject()) != null) {
            long j = messageObject.J0;
            if (j != -1) {
                if (hashSet.contains(Long.valueOf(j))) {
                    hashSet.remove(Long.valueOf(messageObject.J0));
                } else {
                    hashSet.add(Long.valueOf(messageObject.J0));
                }
                hh1Var.a1(true);
                hh1Var.O0();
                hh1Var.F.f();
                return;
            }
        }
        hh1Var.M0(view, f, f2);
    }
}
