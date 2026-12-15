package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.text.Editable;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.util.Base64;
import android.util.Log;
import android.view.TextureView;
import android.view.View;
import androidx.media3.decoder.ffmpeg.FfmpegAudioRenderer;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class akd implements yb1, le6, ky2, um8, iz7, y3a, v22, jmb, xd1, sd2, bk, kx3, pr2, a53, v63, d50, o4a, dn8 {
    public static akd b;
    public static final wy4 c = new wy4((byte) 1);
    public static final juf d = new juf((byte) 1);
    public final Object a;

    public akd(byte b2) {
        tvf tvfVar;
        ma7 ma7Var;
        switch (b2) {
            case 2:
                try {
                    tvfVar = (tvf) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    tvfVar = d;
                }
                qvf qvfVar = new qvf(juf.b, tvfVar);
                Charset charset = uuf.a;
                this.a = qvfVar;
                return;
            case 7:
                this.a = new AtomicInteger(0);
                return;
            case 27:
                this.a = new ConcurrentHashMap(16);
                return;
            default:
                t59 t59Var = t59.c;
                try {
                    ma7Var = (ma7) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused2) {
                    ma7Var = c;
                }
                ma7[] ma7VarArr = {wy4.b, ma7Var};
                ?? obj = new Object();
                obj.a = ma7VarArr;
                Charset charset2 = yx5.a;
                this.a = obj;
                return;
        }
    }

    public static akd J2(int i) {
        boolean z;
        Point point = bm.q;
        int i2 = (int) (point.x * 0.5f);
        int i3 = (int) (point.y * 0.5f);
        if (i2 == i3) {
            return new akd(i2, i3, new int[0]);
        }
        if (i == 3) {
            return new akd(i2, i3, i3, i2);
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
            return new akd(i2, i3, new int[0]);
        }
        return new akd(i3, i2, new int[0]);
    }

    public static synchronized akd P2(Context context) {
        akd R2;
        synchronized (akd.class) {
            R2 = R2(context.getApplicationContext());
        }
        return R2;
    }

    public static synchronized akd R2(Context context) {
        akd akdVar;
        synchronized (akd.class) {
            akdVar = b;
            if (akdVar == null) {
                akdVar = new akd(context, (byte) 0);
                b = akdVar;
            }
        }
        return akdVar;
    }

    @Override
    public final void A(p1 p1Var) {
        rv7.f(p51.g0((p51) this.a)).d(p1Var);
    }

    @Override
    public final boolean A1(ab7 ab7Var) {
        return ds1.a(ab7Var);
    }

    @Override
    public final void A2(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        lk0 lk0Var = (lk0) this.a;
        if (charSequence != null) {
            if (lk0Var.S()) {
                lk0Var.X(charSequence);
            }
            wk0 wk0Var = lk0Var.m0;
            cq7 cq7Var = wk0Var.q;
            if (cq7Var == null) {
                cq7Var = new cq7();
                wk0Var.q = cq7Var;
            }
            wk0.f(cq7Var, null);
        }
    }

    @Override
    public final boolean B1(yd2 yd2Var, int i) {
        return false;
    }

    @Override
    public final gwb B2() {
        return null;
    }

    @Override
    public final void C(zl5 zl5Var) {
        vj2 vj2Var = ((FfmpegAudioRenderer) this.a).K;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new v40(vj2Var, zl5Var, (byte) 0));
        }
    }

    @Override
    public final boolean C2() {
        return false;
    }

    @Override
    public final View E0() {
        return ((jy3) this.a).J1;
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final boolean F0(yd2 yd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final void F1() {
        ((FfmpegAudioRenderer) this.a).b0 = true;
    }

    public final void F2(float f, float f2, int i, int i2) {
        int i3;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.a;
        n72 n72Var = chatAttachAlertPhotoLayout.S;
        n72Var.b();
        int i4 = chatAttachAlertPhotoLayout.X0;
        boolean z = n72Var.f;
        chatAttachAlertPhotoLayout.X0 = i;
        n72Var.b();
        boolean z2 = n72Var.f;
        x22 x22Var = chatAttachAlertPhotoLayout.Y0;
        x22Var.b(chatAttachAlertPhotoLayout.j1, bm.M(2.0f), i, chatAttachAlertPhotoLayout.u0(i));
        chatAttachAlertPhotoLayout.W0 = x22Var.c;
        js0 js0Var = chatAttachAlertPhotoLayout.R;
        js0Var.x1(i);
        int i5 = x22Var.d;
        int i6 = x22Var.e;
        x20 x20Var = chatAttachAlertPhotoLayout.Q;
        if (x20Var.getPaddingLeft() != i5 || x20Var.getPaddingRight() != i6) {
            x20Var.setPadding(i5, x20Var.getPaddingTop(), i6, x20Var.getPaddingBottom());
        }
        if (i4 != i) {
            if (z) {
                if (z2) {
                    n72Var.j(i4, i);
                } else {
                    n72Var.s(i4);
                }
            } else if (z2) {
                n72Var.i(i);
            }
        }
        int z0 = chatAttachAlertPhotoLayout.z0(i, chatAttachAlertPhotoLayout.W0, chatAttachAlertPhotoLayout.k1);
        if (z0 != chatAttachAlertPhotoLayout.V) {
            chatAttachAlertPhotoLayout.V = z0;
            n72Var.g(n72Var.b() - 1);
        }
        boolean z3 = n72Var.e;
        if (i2 >= 0) {
            i3 = (z3 ? 1 : 0) + (chatAttachAlertPhotoLayout.H1 ? 1 : 0) + i2;
        } else if (i2 <= -3) {
            i3 = (z3 ? 1 : 0) + ((-3) - i2);
        } else {
            f2 = f - chatAttachAlertPhotoLayout.a1.c.i;
            i3 = 0;
        }
        if (i3 > 0 && z2 && i3 >= i) {
            i3++;
        }
        js0Var.g1(i3, Math.round(f2) - x20Var.getPaddingTop());
    }

    @Override
    public final boolean G(yd2 yd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    public final boolean G2() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.a;
        x20 x20Var = chatAttachAlertPhotoLayout.Q;
        if (chatAttachAlertPhotoLayout.H0 && !chatAttachAlertPhotoLayout.n1 && chatAttachAlertPhotoLayout.r1 != null && chatAttachAlertPhotoLayout.j1 > 0 && !chatAttachAlertPhotoLayout.n0 && !chatAttachAlertPhotoLayout.p0 && !chatAttachAlertPhotoLayout.c0) {
            b32 b32Var = chatAttachAlertPhotoLayout.d;
            if (!b32Var.N && b32Var.H1 == chatAttachAlertPhotoLayout && b32Var.I1 == null && x20Var.getTranslationY() == 0.0f && !x20Var.getFastScroll().n && !x20Var.getFastScroll().m0 && !PhotoViewer.r0().V0()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void H(int i, int i2, boolean z) {
        ((jx1) this.a).a(Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2));
    }

    @Override
    public final boolean H0(yd2 yd2Var) {
        return false;
    }

    public final void H2(hc5 hc5Var) {
        int i;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.a;
        x22 x22Var = chatAttachAlertPhotoLayout.b1;
        n72 n72Var = chatAttachAlertPhotoLayout.S;
        n72Var.b();
        boolean z = n72Var.e;
        boolean z2 = false;
        if (z && chatAttachAlertPhotoLayout.m1) {
            i = bm.M(56.0f);
        } else {
            i = 0;
        }
        boolean z3 = chatAttachAlertPhotoLayout.H1;
        int max = Math.max(0, n72Var.s - n72Var.r);
        if (z && !chatAttachAlertPhotoLayout.m1) {
            z2 = true;
        }
        int paddingBottom = chatAttachAlertPhotoLayout.Q.getPaddingBottom();
        hc5Var.f = z2;
        hc5Var.g = z3;
        hc5Var.h = max;
        hc5Var.i = i;
        hc5Var.j = paddingBottom;
        for (int i2 = 2; i2 <= 6; i2++) {
            x22Var.b(chatAttachAlertPhotoLayout.j1, bm.M(2.0f), i2, chatAttachAlertPhotoLayout.u0(i2));
            int i3 = x22Var.c;
            int i4 = x22Var.b;
            int i5 = x22Var.d;
            int i6 = x22Var.a;
            int l = ds1.l(i6, 1, i4, i3 * i6);
            int z0 = chatAttachAlertPhotoLayout.z0(i2, i3, chatAttachAlertPhotoLayout.k1);
            hc5Var.a[i2] = i3;
            hc5Var.b[i2] = i4;
            hc5Var.c[i2] = i5;
            hc5Var.d[i2] = l;
            hc5Var.e[i2] = z0;
        }
    }

    @Override
    public final void I(String str) {
        x8 x8Var = (x8) this.a;
        x8Var.finishFragment(false);
        u64 u64Var = x8Var.y;
        LaunchActivity launchActivity = (LaunchActivity) u64Var.b;
        String str2 = LaunchActivity.D1;
        de deVar = new de(3, null, launchActivity);
        deVar.j0 = false;
        deVar.show();
        byte[] decode = Base64.decode(str.substring(17), 8);
        TLRPC.TL_auth_acceptLoginToken tL_auth_acceptLoginToken = new TLRPC.TL_auth_acceptLoginToken();
        tL_auth_acceptLoginToken.token = decode;
        ConnectionsManager.getInstance(launchActivity.P).sendRequest(tL_auth_acceptLoginToken, new nz3(deVar, (x8) u64Var.c, (byte) 13));
    }

    @Override
    public final int I0() {
        return 0;
    }

    public final int I2(boolean z) {
        int i;
        int i2;
        String str;
        b32 b32Var = (b32) this.a;
        if (b32Var.o()) {
            i = b32Var.C3;
        } else {
            i = b32Var.B3;
        }
        if (i <= 0) {
            SharedPreferences d1 = lj7.d1();
            if (b32Var.o()) {
                str = "kbd_height_land3";
            } else {
                str = "kbd_height";
            }
            i = d1.getInt(str, bm.M(200.0f));
        }
        int i3 = i + b32Var.T.e;
        if (z) {
            i3 += bm.M(200.0f);
        }
        int i4 = b32Var.h0;
        if (i4 > 0) {
            lx3 j0 = b32Var.j0();
            if (j0 != null) {
                i2 = j0.getMeasuredHeight();
            } else {
                i2 = 0;
            }
            return Math.max(bm.M(100.0f), Math.min(i3, ((i4 - b32Var.T.c) - b32Var.N0()) - i2));
        }
        return i3;
    }

    @Override
    public final boolean J0() {
        return false;
    }

    @Override
    public final void J1(yd2 yd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        v11.u(yd2Var.getContext(), str);
    }

    public final void K2(ud1 ud1Var, Thread thread, Throwable th) {
        o13 o13Var = (o13) this.a;
        synchronized (o13Var) {
            String str = "Handling uncaught exception \"" + th + "\" from thread " + thread.getName();
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
            bqe.a();
            try {
                try {
                    cnc.a(((y23) o13Var.e.b).b(new m13(o13Var, System.currentTimeMillis(), th, thread, ud1Var)));
                } catch (TimeoutException unused) {
                    Log.e("FirebaseCrashlytics", "Cannot send reports. Timed out while fetching settings.", null);
                }
            } catch (Exception e) {
                Log.e("FirebaseCrashlytics", "Error handling uncaught exception", e);
            }
        }
    }

    @Override
    public final void L() {
        ((FfmpegAudioRenderer) this.a).h0 = true;
    }

    @Override
    public final int L0() {
        return 0;
    }

    public final void L2(int i, boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.a;
        b32 b32Var = chatAttachAlertPhotoLayout.d;
        n72 n72Var = chatAttachAlertPhotoLayout.S;
        x20 x20Var = chatAttachAlertPhotoLayout.Q;
        if (z) {
            int i2 = i - chatAttachAlertPhotoLayout.Z0;
            SharedPreferences.Editor edit = lj7.e1().edit();
            if (i2 == 0) {
                edit.remove("attachGridColumnsChange");
            } else {
                edit.putInt("attachGridColumnsChange", i2);
            }
            edit.apply();
        }
        int childCount = x20Var.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = x20Var.getChildAt(i3);
            if ((childAt instanceof tg8) && (childAt.getTag() instanceof Integer)) {
                n72Var.L((tg8) childAt, ((Integer) childAt.getTag()).intValue());
            }
        }
        if (n72Var.b() > 30 && b32Var.S0) {
            chatAttachAlertPhotoLayout.g0(1.0f);
        }
        chatAttachAlertPhotoLayout.X0();
        chatAttachAlertPhotoLayout.m0();
        b32Var.q1(chatAttachAlertPhotoLayout, 0);
        chatAttachAlertPhotoLayout.i0();
        x20Var.invalidate();
        chatAttachAlertPhotoLayout.o();
        chatAttachAlertPhotoLayout.U0();
    }

    @Override
    public final void M(Object obj) {
        o33 o33Var = (o33) obj;
        o33Var.getClass();
        jc1 jc1Var = (jc1) this.a;
        if (jc1Var.r() instanceof zu7) {
            jc1Var.resumeWith(new an9(o33Var));
        }
    }

    @Override
    public final boolean M1() {
        return false;
    }

    public final void M2() {
        ((vy0) this.a).n0 = false;
    }

    @Override
    public final boolean N0(long j) {
        return false;
    }

    public final void N2(rm1 rm1Var) {
        ((vy0) this.a).G0 = rm1Var;
    }

    @Override
    public final void O0() {
        ((l63) this.a).e.invalidate();
    }

    @Override
    public final void O1() {
        ((jy3) this.a).A0();
    }

    public final void O2() {
        ((vy0) this.a).show();
    }

    @Override
    public final boolean P() {
        return false;
    }

    public final synchronized void Q2() {
        yeb yebVar = (yeb) this.a;
        ReentrantLock reentrantLock = yebVar.a;
        reentrantLock.lock();
        yebVar.b.edit().clear().apply();
        reentrantLock.unlock();
    }

    @Override
    public final boolean R() {
        return false;
    }

    @Override
    public final int R1() {
        return ((jy3) this.a).L1;
    }

    @Override
    public final boolean S() {
        jy3 jy3Var = (jy3) this.a;
        if (jy3Var.J1 == jy3Var.h1 && jy3Var.t1 && "inapp".equals(lj7.s1(jy3Var.a).n4.R0.f)) {
            return false;
        }
        return true;
    }

    @Override
    public final to6 S0() {
        return null;
    }

    @Override
    public final boolean S1(bn bnVar) {
        return false;
    }

    @Override
    public final boolean T(boolean z, float f, a8a a8aVar) {
        return false;
    }

    @Override
    public final boolean T1(int i) {
        if (i == ((c6a) this.a).e0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean U() {
        return false;
    }

    @Override
    public final int U0() {
        return ((jy3) this.a).K1;
    }

    @Override
    public final boolean U1() {
        return false;
    }

    @Override
    public final boolean V() {
        return false;
    }

    @Override
    public final int W() {
        return 0;
    }

    @Override
    public final boolean X0(yd2 yd2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final int Y(yd2 yd2Var) {
        return 0;
    }

    @Override
    public final void Y0() {
        boolean z;
        tq2 tq2Var = (tq2) this.a;
        on0 on0Var = tq2Var.a;
        qr2 qr2Var = tq2Var.w;
        if (qr2Var.n && qr2Var.l == 0) {
            z = true;
        } else {
            z = false;
        }
        on0Var.a(z, true);
        tq2Var.d.h3.O(true);
    }

    @Override
    public final xm8 Y1() {
        return null;
    }

    @Override
    public final float Z1() {
        return 0.0f;
    }

    @Override
    public final qw1 a0() {
        return null;
    }

    @Override
    public final boolean b() {
        return false;
    }

    @Override
    public final boolean b2(long j) {
        return false;
    }

    @Override
    public final void c(int i, boolean z) {
        up0 up0Var = ((np0) this.a).d;
        up0Var.e0 = i;
        up0Var.K0(true);
    }

    @Override
    public final String c1() {
        return null;
    }

    @Override
    public final void close() {
        ((tq2) this.a).finishFragment();
    }

    @Override
    public final boolean d1() {
        return false;
    }

    @Override
    public final void e(int i) {
        vj2 vj2Var = ((FfmpegAudioRenderer) this.a).K;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new be(vj2Var, i, (byte) 5));
        }
    }

    @Override
    public final String e1(yd2 yd2Var) {
        return null;
    }

    @Override
    public final void e2(int i, int i2) {
        ((ig9) this.a).n(i, i2, null);
    }

    @Override
    public final void f() {
        k9d k9dVar = ((jy3) this.a).i1;
        if (k9dVar != null && k9dVar.x) {
            k9dVar.a.f0();
            k9dVar.n();
            k9dVar.g0.d(true, true);
        }
    }

    @Override
    public final boolean f0() {
        return false;
    }

    @Override
    public final boolean f2(ab7 ab7Var) {
        return true;
    }

    @Override
    public final CharacterStyle g0(yd2 yd2Var) {
        return null;
    }

    @Override
    public final boolean g1() {
        return false;
    }

    @Override
    public final long getDuration() {
        return 0L;
    }

    @Override
    public final void h(ab7 ab7Var) {
        m mVar = ((o) this.a).v0[0];
        if (mVar != null) {
            mVar.b.O0(true);
        }
    }

    @Override
    public final boolean h0(String str, rb1 rb1Var) {
        return false;
    }

    @Override
    public final void h1() {
        ((FfmpegAudioRenderer) this.a).u();
    }

    @Override
    public final void i0(long j) {
        ((tq2) this.a).presentFragment(gw1.da(j));
    }

    @Override
    public final void j(boolean z) {
        vj2 vj2Var = ((FfmpegAudioRenderer) this.a).K;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new clc((byte) 3, vj2Var, z));
        }
    }

    @Override
    public final void j0(long j, int i, ne8 ne8Var) {
        y91 y91Var = (y91) this.a;
        if (y91Var.b == null) {
            ne8Var.run();
        }
        y91Var.b.post(ne8Var);
    }

    @Override
    public final boolean j1(yd2 yd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean j2(yd2 yd2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final boolean k0() {
        return false;
    }

    @Override
    public final boolean k2(yd2 yd2Var) {
        return false;
    }

    @Override
    public final void l1(int i, int i2) {
        ((ig9) this.a).q(i, i2);
    }

    @Override
    public final void l2(ArrayList arrayList) {
        boolean z;
        c6a c6aVar = (c6a) this.a;
        for (int i = 0; i < arrayList.size(); i++) {
            c6aVar.K.add(((n4a) arrayList.get(i)).a);
        }
        xl3 xl3Var = c6aVar.V;
        if (xl3Var != null) {
            if (c6aVar.E0 > 0) {
                z = true;
            } else {
                z = false;
            }
            xl3Var.d(z, false);
        }
        c6aVar.f();
    }

    @Override
    public final boolean m() {
        return true;
    }

    @Override
    public final TextureView m0() {
        return null;
    }

    @Override
    public final xo8 m1() {
        return null;
    }

    @Override
    public final long n() {
        return 0L;
    }

    @Override
    public final boolean o2(int i, View view) {
        return false;
    }

    @Override
    public final void onResult(Object obj) {
        w33 w33Var = (w33) obj;
        w33Var.getClass();
        jc1 jc1Var = (jc1) this.a;
        if (jc1Var.r() instanceof zu7) {
            jc1Var.resumeWith(w33Var);
        }
    }

    @Override
    public final void p(long j) {
        FfmpegAudioRenderer ffmpegAudioRenderer = (FfmpegAudioRenderer) this.a;
        ffmpegAudioRenderer.i0 = true;
        vj2 vj2Var = ffmpegAudioRenderer.K;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new hu(vj2Var, j, (byte) 2));
        }
    }

    @Override
    public final void p0(Rect rect) {
        rect.setEmpty();
    }

    @Override
    public final void q() {
        a.t();
        boolean z = o21.a;
        a.q();
        v11.u(((fh1) this.a).n.getParentActivity(), o21.g);
    }

    @Override
    public final void q0(int i, int i2) {
        ((ig9) this.a).p(i, i2);
    }

    @Override
    public final View r0(LaunchActivity launchActivity) {
        return null;
    }

    @Override
    public final boolean r1() {
        return false;
    }

    @Override
    public final void s(int i) {
        boolean z;
        c6a c6aVar = (c6a) this.a;
        c6aVar.E0--;
        c6aVar.f0 = i;
        if (c6aVar.g0 != i) {
            c6aVar.s.clear();
        }
        if (c6aVar.h0 != i) {
            c6aVar.J.clear();
        }
        c6aVar.O = true;
        xl3 xl3Var = c6aVar.V;
        if (xl3Var != null) {
            if (c6aVar.E0 > 0) {
                z = true;
            } else {
                z = false;
            }
            xl3Var.d(z, true);
        }
        c6aVar.f();
        xl3 xl3Var2 = c6aVar.V;
        if (xl3Var2 != null) {
            xl3Var2.c();
        }
    }

    @Override
    public final boolean u0(yd2 yd2Var, boolean z) {
        return false;
    }

    @Override
    public final to6 u1() {
        return null;
    }

    @Override
    public final int v() {
        return 0;
    }

    @Override
    public final void v0(zl5 zl5Var) {
        vj2 vj2Var = ((FfmpegAudioRenderer) this.a).K;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new v40(vj2Var, zl5Var, (byte) 1));
        }
    }

    @Override
    public final void v1() {
        jy3 jy3Var = (jy3) this.a;
        jy3Var.I1 = null;
        jy3Var.z0();
    }

    @Override
    public final boolean v2() {
        return true;
    }

    @Override
    public final boolean w(long j, int i, int i2, int i3, kmb kmbVar) {
        y91 y91Var = (y91) this.a;
        if (y91Var.b != null) {
            int i4 = 0;
            while (true) {
                if (i4 >= y91Var.b.getChildCount()) {
                    break;
                }
                View childAt = y91Var.b.getChildAt(i4);
                if (childAt instanceof v91) {
                    v91 v91Var = (v91) childAt;
                    if (v91Var.n != null) {
                        for (int i5 = 0; i5 < v91Var.n.size(); i5++) {
                            ArrayList arrayList = ((w91) v91Var.n.valueAt(i5)).b;
                            if (arrayList != null && arrayList.contains(Integer.valueOf(i2))) {
                                int keyAt = v91Var.n.keyAt(i5);
                                y91Var.i0 = keyAt;
                                ImageReceiver imageReceiver = (ImageReceiver) v91Var.r.get(keyAt);
                                if (imageReceiver != null) {
                                    kmbVar.c = imageReceiver;
                                    mh0 mh0Var = y91Var.j0;
                                    if (mh0Var == null) {
                                        mh0Var = new mh0(this, (byte) 25);
                                        y91Var.j0 = mh0Var;
                                    }
                                    kmbVar.e = mh0Var;
                                    kmbVar.a = v91Var;
                                    kmbVar.g = y91Var.fragmentView;
                                    kmbVar.h = bm.M(36.0f);
                                    kmbVar.i = y91Var.fragmentView.getBottom();
                                    kmbVar.b = null;
                                    return true;
                                }
                            }
                        }
                        continue;
                    } else {
                        continue;
                    }
                }
                i4++;
            }
        }
        return false;
    }

    @Override
    public final boolean w2(int i) {
        return false;
    }

    @Override
    public final String x(long j) {
        return null;
    }

    @Override
    public final void x1(Exception exc) {
        jqd.d("DecoderAudioRenderer", "Audio sink error", exc);
        vj2 vj2Var = ((FfmpegAudioRenderer) this.a).K;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new s40(vj2Var, exc, (byte) 1));
        }
    }

    @Override
    public final void x2(long j, int i, long j2) {
        vj2 vj2Var = ((FfmpegAudioRenderer) this.a).K;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new u40(vj2Var, i, j, j2, (byte) 0));
        }
    }

    @Override
    public final boolean y2(yd2 yd2Var, ab7 ab7Var) {
        return false;
    }

    @Override
    public final void z(int i, int i2) {
        ((ig9) this.a).j(i, i2);
    }

    @Override
    public final boolean z0(yd2 yd2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final boolean z1() {
        return false;
    }

    @Override
    public final void B0() {
    }

    @Override
    public final void D0() {
    }

    @Override
    public final void M0() {
    }

    @Override
    public final void O() {
    }

    @Override
    public final void P0() {
    }

    @Override
    public final void Q1() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void k1() {
    }

    @Override
    public final void l() {
    }

    @Override
    public final void n2() {
    }

    @Override
    public final void onDismiss() {
    }

    @Override
    public final void r2() {
    }

    @Override
    public final void s2() {
    }

    @Override
    public final void u() {
    }

    @Override
    public final void z2() {
    }

    @Override
    public final void A0(View view) {
    }

    @Override
    public final void D2(int i) {
    }

    @Override
    public final void E(yd2 yd2Var) {
    }

    @Override
    public final void E1(xa7 xa7Var) {
    }

    @Override
    public final void E2(yd2 yd2Var) {
    }

    @Override
    public final void K(yd2 yd2Var) {
    }

    @Override
    public final void K0(hn8 hn8Var) {
    }

    @Override
    public final void K1(View view) {
    }

    @Override
    public final void L1(yd2 yd2Var) {
    }

    @Override
    public final void P1(ro7 ro7Var) {
    }

    @Override
    public final void R0(yd2 yd2Var) {
    }

    @Override
    public final void T0(Object obj) {
    }

    @Override
    public final void W0(float f) {
    }

    @Override
    public final void W1(yd2 yd2Var) {
    }

    @Override
    public final void X(yd2 yd2Var) {
    }

    @Override
    public final void X1(yd2 yd2Var) {
    }

    @Override
    public final void Z(yd2 yd2Var) {
    }

    @Override
    public final void a(float f) {
    }

    @Override
    public final void a1(yd2 yd2Var) {
    }

    @Override
    public final void b0(ab7 ab7Var) {
    }

    @Override
    public final void d2(yd2 yd2Var) {
    }

    @Override
    public final void e0(int i) {
    }

    @Override
    public final void f1(yd2 yd2Var) {
    }

    @Override
    public final void g(long j) {
    }

    @Override
    public final void g2(boolean z) {
    }

    @Override
    public final void i(boolean z) {
    }

    @Override
    public final void i1(TLRPC.User user) {
    }

    @Override
    public final void l0(ab7 ab7Var) {
    }

    @Override
    public final void n0(String str) {
    }

    @Override
    public final void n1(yd2 yd2Var) {
    }

    @Override
    public final void o(View view) {
    }

    @Override
    public final void p1(yd2 yd2Var) {
    }

    @Override
    public final void q1(boolean z) {
    }

    @Override
    public final void r(yd2 yd2Var) {
    }

    @Override
    public final void s0(View view) {
    }

    @Override
    public final void s1(yd2 yd2Var) {
    }

    @Override
    public final void t0(yd2 yd2Var) {
    }

    @Override
    public final void t2(yd2 yd2Var) {
    }

    @Override
    public final void w0(ab7 ab7Var) {
    }

    @Override
    public final void y1(yd2 yd2Var) {
    }

    @Override
    public final void D1(yd2 yd2Var, boolean z) {
    }

    @Override
    public final void G0(yd2 yd2Var, long j) {
    }

    @Override
    public final void G1(yd2 yd2Var, int i) {
    }

    @Override
    public final void N1(yd2 yd2Var, rr0 rr0Var) {
    }

    @Override
    public final void Q0(yd2 yd2Var, boolean z) {
    }

    @Override
    public final void Z0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void a2(String str, String str2) {
    }

    @Override
    public final void c0(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void c2(yd2 yd2Var, hc8 hc8Var) {
    }

    @Override
    public final void i2(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void m2(int i, ArrayList arrayList) {
    }

    @Override
    public final void o0(yd2 yd2Var, int i) {
    }

    @Override
    public final void x0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void y(SurfaceTexture surfaceTexture, Bitmap bitmap) {
    }

    @Override
    public final void B(yd2 yd2Var, float f, float f2) {
    }

    @Override
    public final void H1(yd2 yd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void J(yd2 yd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void Q(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void V1(yd2 yd2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void b1(yd2 yd2Var, float f, float f2) {
    }

    @Override
    public final void p2(Canvas canvas, int i, int i2) {
    }

    @Override
    public final void q2(yd2 yd2Var, float f, float f2) {
    }

    @Override
    public final void u2(yd2 yd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void w1(yd2 yd2Var, float f, float f2) {
    }

    @Override
    public final void y0(yd2 yd2Var, int i, int i2) {
    }

    public akd(Context context, byte b2) {
        this(context, (yxb) null);
        String e;
        switch (b2) {
            case 12:
                return;
            default:
                yeb a = yeb.a(context);
                this.a = a;
                a.b();
                String e2 = a.e("defaultGoogleSignInAccount");
                if (TextUtils.isEmpty(e2) || (e = a.e(yeb.f("googleSignInOptions", e2))) == null) {
                    return;
                }
                try {
                    GoogleSignInOptions.b(e);
                    return;
                } catch (JSONException unused) {
                    return;
                }
        }
    }

    public akd(int i, int i2, int... iArr) {
        ux5[] ux5VarArr = new ux5[(iArr.length / 2) + 1];
        this.a = ux5VarArr;
        ux5 ux5Var = new ux5(i, i2);
        int i3 = 0;
        ux5VarArr[0] = ux5Var;
        while (i3 < iArr.length / 2) {
            int i4 = i3 + 1;
            int i5 = i3 << 1;
            ((ux5[]) this.a)[i4] = new ux5(iArr[i5], iArr[i5 + 1]);
            i3 = i4;
        }
    }

    public akd(Object obj) {
        this.a = obj;
    }

    public akd(Context context, yxb yxbVar) {
        vy0 vy0Var = new vy0(1, yxbVar, context, false);
        this.a = vy0Var;
        vy0Var.G();
    }

    @Override
    public final void C0(yd2 yd2Var, float f, float f2, boolean z) {
    }

    @Override
    public final void D(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void d0(yd2 yd2Var, TLRPC.User user, float f, float f2) {
    }

    @Override
    public final void t(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void N(yd2 yd2Var, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void o1(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void t1(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void h2(yd2 yd2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void V0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override
    public final void I1(ab7 ab7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    @Override
    public final void C1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
