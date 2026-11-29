package defpackage;

import android.os.Looper;
import java.util.ArrayList;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Intro;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.web.HttpGetFileTask;
import org.webrtc.VideoFrame;
public final class na5 implements Runnable {
    public final byte a;
    public final Object b;

    public na5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        st5 st5Var;
        EGLDisplay eGLDisplay;
        EGLSurface eGLSurface;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                oa5 oa5Var = (oa5) obj;
                db5 db5Var = oa5Var.f;
                a95 a95Var = db5Var.l1;
                ep5 ep5Var = oa5Var.d;
                if (ep5Var != null) {
                    a95Var.L0 = ep5Var;
                    a95Var.r1 = null;
                    a95Var.s1 = null;
                    oa5Var.d = null;
                }
                TLRPC.Chat N0 = ye7.t1(db5Var.n1.a).N0(Long.valueOf(-oa5Var.e));
                ep5 a = ep5.a(0, N0);
                ep5 a2 = ep5.a(1, N0);
                if (ep5.e(oa5Var.b) == null) {
                    a2 = ep5.e(oa5Var.c);
                }
                a95Var.setCreateThumbFromParent(false);
                a95Var.H(null, a, a2, true);
                oa5Var.c = null;
                oa5Var.b = null;
                hm.V3(db5Var.J1);
                oa5Var.a(1.0f);
                return;
            case 1:
                tb tbVar = ((ra5) obj).g;
                if (tbVar != null) {
                    tbVar.invalidate();
                    return;
                }
                return;
            case 2:
                ((fb5) obj).invalidate();
                return;
            case 3:
                pb5 pb5Var = (pb5) obj;
                GroupCallMessage groupCallMessage = pb5Var.I;
                if (groupCallMessage != null) {
                    pb5Var.a.a(groupCallMessage.isSendDelayed(), true);
                    pb5Var.b.a(pb5Var.I.isSendError(), true);
                    return;
                }
                return;
            case 4:
                ((ec5) obj).requestLayout();
                return;
            case 5:
                ((mc5) obj).h(true);
                return;
            case 6:
                vc5 vc5Var = (vc5) obj;
                int i = vc5.W;
                wc5 wc5Var = vc5Var.V;
                tc5 tc5Var = wc5Var.b;
                if (tc5Var != null) {
                    if (tc5Var.a.contains(vc5Var) || wc5Var.b.c.contains(vc5Var)) {
                        wc5Var.b.i(false);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                gd5 gd5Var = (gd5) obj;
                gd5Var.Q0 = null;
                gd5Var.setVisibleParticipant(true);
                return;
            case 8:
                re5 re5Var = (re5) obj;
                re5Var.E = null;
                re5Var.F = null;
                re5Var.G = null;
                re5Var.H = null;
                re5Var.J = null;
                re5Var.I = null;
                re5Var.K = 0.0d;
                re5Var.e0(false, true);
                re5Var.d.n(null, null, re5Var.r, null);
                re5Var.f.setAnimation(re5Var.S);
                re5Var.S.H(0);
                return;
            case 9:
                ht2.v(null, 2131749100, d41.b0(((bf5) obj).c), 2131624000, 36);
                return;
            case 10:
                hk3 hk3Var = ((yz9) ((xg5) obj)).f0;
                if (!hk3Var.x0.canScrollVertically(-1)) {
                    hk3Var.w0.g1(0, 0);
                    return;
                }
                return;
            case 11:
                ((bi5) obj).b.a();
                return;
            case 12:
                cn0 cn0Var = (cn0) obj;
                Utilities.g.c(new wf4(cn0Var, new ArrayList(((ii5) cn0Var.c).f), ((ii5) cn0Var.c).r, (byte) 25));
                return;
            case 13:
                ((dj4) obj).W();
                return;
            case 14:
                HttpGetFileTask.b((HttpGetFileTask) obj);
                return;
            case 15:
                ((dp5) ((al) obj).b).e(null);
                return;
            case 16:
                ((ImageReceiver) obj).invalidate();
                return;
            case 17:
                zq5 zq5Var = (zq5) obj;
                t49 t49Var = zq5Var.p1;
                if (zq5Var.r1) {
                    t49Var.getAnimatedDrawable().F(0);
                    t49Var.setAnimation(zq5Var.s1);
                    t49Var.d();
                    return;
                }
                return;
            case 18:
                tt5 tt5Var = (tt5) obj;
                st5 st5Var2 = tt5Var.J;
                int i2 = brb.d6;
                int w0 = brb.w0(null, i2, false);
                int i3 = st5.E;
                st5Var2.a(2131231540, 17, w0, true);
                tt5Var.J.c();
                st5 st5Var3 = tt5Var.J;
                st5Var3.b(st5Var3.w, 23, true);
                tt5Var.J.d();
                Intro.a(brb.w0(null, i2, false));
                return;
            case 19:
                long currentTimeMillis = System.currentTimeMillis();
                tt5 tt5Var2 = (tt5) ((rt5) obj).b;
                Intro.setPage(tt5Var2.I);
                Intro.setDate(((float) (currentTimeMillis - tt5Var2.K)) / 1000.0f);
                Intro.onDrawFrame(0);
                st5 st5Var4 = tt5Var2.J;
                if (st5Var4 != null && st5Var4.isAlive() && (eGLDisplay = (st5Var = tt5Var2.J).c) != null && (eGLSurface = st5Var.f) != null) {
                    try {
                        st5Var.b.eglSwapBuffers(eGLDisplay, eGLSurface);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 20:
                tt5 tt5Var3 = (tt5) ((ov0) obj).c;
                tt5Var3.presentFragment(new rj6(), true);
                tt5Var3.N = true;
                return;
            case 21:
                ((st5) obj).finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            case 22:
                bu5 bu5Var = (bu5) obj;
                bu5Var.f.e.smoothScrollTo(0, bu5Var.getHeight());
                return;
            case 23:
                ((VideoFrame.I420Buffer) obj).release();
                return;
            case 24:
                vk4 vk4Var = (vk4) obj;
                oz5 oz5Var = (oz5) vk4Var.c;
                if (oz5Var == oz5.b) {
                    vk4Var.a(oz5.a, true);
                    return;
                } else if (oz5Var == oz5.c) {
                    vk4Var.a(oz5.d, true);
                    return;
                } else {
                    return;
                }
            case 25:
                h06 h06Var = ((re8) obj).Q1;
                if (h06Var != null) {
                    h06Var.J0();
                    return;
                }
                return;
            case 26:
                ((l11) obj).b();
                return;
            case 27:
                ((o36) obj).a.B0.setVisibility(8);
                return;
            case 28:
                z36 z36Var = (z36) obj;
                LaunchActivity launchActivity = z36Var.c;
                launchActivity.O0 = false;
                boolean z = launchActivity.N0;
                launchActivity.G();
                if (z != launchActivity.N0) {
                    z36Var.requestLayout();
                    return;
                }
                return;
            default:
                j66 j66Var = ((b66) obj).c;
                j66Var.r1.presentFragment(q4b.e0(j66Var.f1(), true));
                return;
        }
    }
}
