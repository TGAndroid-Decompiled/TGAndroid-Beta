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
public final class dd5 implements Runnable {
    public final byte a;
    public final Object b;

    public dd5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        gw5 gw5Var;
        EGLDisplay eGLDisplay;
        EGLSurface eGLSurface;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ed5 ed5Var = (ed5) obj;
                td5 td5Var = ed5Var.f;
                qb5 qb5Var = td5Var.h1;
                sr5 sr5Var = ed5Var.d;
                if (sr5Var != null) {
                    qb5Var.L0 = sr5Var;
                    qb5Var.r1 = null;
                    qb5Var.s1 = null;
                    ed5Var.d = null;
                }
                TLRPC.Chat M0 = qh7.s1(td5Var.j1.a).M0(Long.valueOf(-ed5Var.e));
                sr5 a = sr5.a(0, M0);
                sr5 a2 = sr5.a(1, M0);
                if (sr5.e(ed5Var.b) == null) {
                    a2 = sr5.e(ed5Var.c);
                }
                qb5Var.setCreateThumbFromParent(false);
                qb5Var.H(null, a, a2, true);
                ed5Var.c = null;
                ed5Var.b = null;
                ul.X3(td5Var.F1);
                ed5Var.a(1.0f);
                return;
            case 1:
                vb vbVar = ((hd5) obj).g;
                if (vbVar != null) {
                    vbVar.invalidate();
                    return;
                }
                return;
            case 2:
                ((vd5) obj).invalidate();
                return;
            case 3:
                fe5 fe5Var = (fe5) obj;
                GroupCallMessage groupCallMessage = fe5Var.I;
                if (groupCallMessage != null) {
                    fe5Var.a.a(groupCallMessage.isSendDelayed(), true);
                    fe5Var.b.a(fe5Var.I.isSendError(), true);
                    return;
                }
                return;
            case 4:
                ((te5) obj).requestLayout();
                return;
            case 5:
                ((af5) obj).h(true);
                return;
            case 6:
                kf5 kf5Var = (kf5) obj;
                int i = kf5.W;
                lf5 lf5Var = kf5Var.V;
                if5 if5Var = lf5Var.b;
                if (if5Var != null) {
                    if (if5Var.a.contains(kf5Var) || lf5Var.b.c.contains(kf5Var)) {
                        lf5Var.b.i(false);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                vf5 vf5Var = (vf5) obj;
                vf5Var.Q0 = null;
                vf5Var.setVisibleParticipant(true);
                return;
            case 8:
                gh5 gh5Var = (gh5) obj;
                gh5Var.E = null;
                gh5Var.F = null;
                gh5Var.G = null;
                gh5Var.H = null;
                gh5Var.J = null;
                gh5Var.I = null;
                gh5Var.K = 0.0d;
                gh5Var.e0(false, true);
                gh5Var.d.n(null, null, gh5Var.r, null);
                gh5Var.f.setAnimation(gh5Var.S);
                gh5Var.S.I(0);
                return;
            case 9:
                gu2.u(null, 2131749125, h41.b0(((qh5) obj).c), 2131624000, 36);
                return;
            case 10:
                el3 el3Var = ((h4a) ((nj5) obj)).f0;
                if (!el3Var.x0.canScrollVertically(-1)) {
                    el3Var.w0.g1(0, 0);
                    return;
                }
                return;
            case 11:
                ((rk5) obj).b.a();
                return;
            case 12:
                fn0 fn0Var = (fn0) obj;
                Utilities.g.b(new ei4(fn0Var, new ArrayList(((xk5) fn0Var.c).f), ((xk5) fn0Var.c).r, (byte) 24));
                return;
            case 13:
                ((kt4) obj).F();
                return;
            case 14:
                HttpGetFileTask.b((HttpGetFileTask) obj);
                return;
            case 15:
                ((rr5) ((ok) obj).b).e(null);
                return;
            case 16:
                ((ImageReceiver) obj).invalidate();
                return;
            case 17:
                nt5 nt5Var = (nt5) obj;
                g99 g99Var = nt5Var.l1;
                if (nt5Var.n1) {
                    g99Var.getAnimatedDrawable().G(0);
                    g99Var.setAnimation(nt5Var.o1);
                    g99Var.d();
                    return;
                }
                return;
            case 18:
                hw5 hw5Var = (hw5) obj;
                gw5 gw5Var2 = hw5Var.J;
                int i2 = svb.d6;
                int x0 = svb.x0(null, i2, false);
                int i3 = gw5.E;
                gw5Var2.a(2131231542, 17, x0, true);
                hw5Var.J.c();
                gw5 gw5Var3 = hw5Var.J;
                gw5Var3.b(gw5Var3.w, 23, true);
                hw5Var.J.d();
                Intro.a(svb.x0(null, i2, false));
                return;
            case 19:
                long currentTimeMillis = System.currentTimeMillis();
                hw5 hw5Var2 = (hw5) ((fw5) obj).b;
                Intro.setPage(hw5Var2.I);
                Intro.setDate(((float) (currentTimeMillis - hw5Var2.K)) / 1000.0f);
                Intro.onDrawFrame(0);
                gw5 gw5Var4 = hw5Var2.J;
                if (gw5Var4 != null && gw5Var4.isAlive() && (eGLDisplay = (gw5Var = hw5Var2.J).c) != null && (eGLSurface = gw5Var.f) != null) {
                    try {
                        gw5Var.b.eglSwapBuffers(eGLDisplay, eGLSurface);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 20:
                hw5 hw5Var3 = (hw5) ((sv0) obj).c;
                hw5Var3.presentFragment(new im6(), true);
                hw5Var3.N = true;
                return;
            case 21:
                ((gw5) obj).finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            case 22:
                qw5 qw5Var = (qw5) obj;
                qw5Var.f.e.smoothScrollTo(0, qw5Var.getHeight());
                return;
            case 23:
                ((VideoFrame.I420Buffer) obj).release();
                return;
            case 24:
                vm4 vm4Var = (vm4) obj;
                d26 d26Var = (d26) vm4Var.c;
                if (d26Var == d26.b) {
                    vm4Var.a(d26.a, true);
                    return;
                } else if (d26Var == d26.c) {
                    vm4Var.a(d26.d, true);
                    return;
                } else {
                    return;
                }
            case 25:
                w26 w26Var = ((zi8) obj).A1;
                if (w26Var != null) {
                    w26Var.D0();
                    return;
                }
                return;
            case 26:
                ((p11) obj).b();
                return;
            case 27:
                ((d66) obj).a.B0.setVisibility(8);
                return;
            case 28:
                o66 o66Var = (o66) obj;
                LaunchActivity launchActivity = o66Var.c;
                launchActivity.O0 = false;
                boolean z = launchActivity.N0;
                launchActivity.G();
                if (z != launchActivity.N0) {
                    o66Var.requestLayout();
                    return;
                }
                return;
            default:
                z86 z86Var = ((r86) obj).c;
                z86Var.n1.presentFragment(l9b.e0(z86Var.Z0(), true));
                return;
        }
    }
}
