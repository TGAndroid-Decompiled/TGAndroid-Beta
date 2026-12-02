package defpackage;

import android.os.Looper;
import java.util.ArrayList;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Intro;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.web.HttpGetFileTask;
import org.webrtc.VideoFrame;
public final class rc5 implements Runnable {
    public final byte a;
    public final Object b;

    public rc5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        sv5 sv5Var;
        EGLDisplay eGLDisplay;
        EGLSurface eGLSurface;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                tb tbVar = ((sc5) obj).g;
                if (tbVar != null) {
                    tbVar.invalidate();
                    return;
                }
                return;
            case 1:
                ((gd5) obj).invalidate();
                return;
            case 2:
                qd5 qd5Var = (qd5) obj;
                GroupCallMessage groupCallMessage = qd5Var.I;
                if (groupCallMessage != null) {
                    qd5Var.a.a(groupCallMessage.isSendDelayed(), true);
                    qd5Var.b.a(qd5Var.I.isSendError(), true);
                    return;
                }
                return;
            case 3:
                ((fe5) obj).requestLayout();
                return;
            case 4:
                ((me5) obj).h(true);
                return;
            case 5:
                we5 we5Var = (we5) obj;
                int i = we5.W;
                xe5 xe5Var = we5Var.V;
                ue5 ue5Var = xe5Var.b;
                if (ue5Var != null) {
                    if (ue5Var.a.contains(we5Var) || xe5Var.b.c.contains(we5Var)) {
                        xe5Var.b.i(false);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                hf5 hf5Var = (hf5) obj;
                hf5Var.Q0 = null;
                hf5Var.setVisibleParticipant(true);
                return;
            case 7:
                sg5 sg5Var = (sg5) obj;
                sg5Var.E = null;
                sg5Var.F = null;
                sg5Var.G = null;
                sg5Var.H = null;
                sg5Var.J = null;
                sg5Var.I = null;
                sg5Var.K = 0.0d;
                sg5Var.e0(false, true);
                sg5Var.d.n(null, null, sg5Var.r, null);
                sg5Var.f.setAnimation(sg5Var.S);
                sg5Var.S.H(0);
                return;
            case 8:
                wt2.v(null, 2131749124, b41.b0(((ch5) obj).c), 2131624000, 36);
                return;
            case 9:
                yk3 yk3Var = ((q2a) ((yi5) obj)).f0;
                if (!yk3Var.x0.canScrollVertically(-1)) {
                    yk3Var.w0.g1(0, 0);
                    return;
                }
                return;
            case 10:
                ((ck5) obj).b.a();
                return;
            case 11:
                zm0 zm0Var = (zm0) obj;
                Utilities.g.c(new ph4(zm0Var, new ArrayList(((ik5) zm0Var.c).f), ((ik5) zm0Var.c).r, (byte) 24));
                return;
            case 12:
                ((co4) obj).T();
                return;
            case 13:
                HttpGetFileTask.b((HttpGetFileTask) obj);
                return;
            case 14:
                ((cr5) ((hk) obj).b).e(null);
                return;
            case 15:
                ((ImageReceiver) obj).invalidate();
                return;
            case 16:
                ys5 ys5Var = (ys5) obj;
                o79 o79Var = ys5Var.l1;
                if (ys5Var.n1) {
                    o79Var.getAnimatedDrawable().F(0);
                    o79Var.setAnimation(ys5Var.o1);
                    o79Var.d();
                    return;
                }
                return;
            case 17:
                tv5 tv5Var = (tv5) obj;
                sv5 sv5Var2 = tv5Var.J;
                int i2 = xtb.d6;
                int w0 = xtb.w0(null, i2, false);
                int i3 = sv5.E;
                sv5Var2.a(2131231542, 17, w0, true);
                tv5Var.J.c();
                sv5 sv5Var3 = tv5Var.J;
                sv5Var3.b(sv5Var3.w, 23, true);
                tv5Var.J.d();
                Intro.a(xtb.w0(null, i2, false));
                return;
            case 18:
                long currentTimeMillis = System.currentTimeMillis();
                tv5 tv5Var2 = (tv5) ((rv5) obj).b;
                Intro.setPage(tv5Var2.I);
                Intro.setDate(((float) (currentTimeMillis - tv5Var2.K)) / 1000.0f);
                Intro.onDrawFrame(0);
                sv5 sv5Var4 = tv5Var2.J;
                if (sv5Var4 != null && sv5Var4.isAlive() && (eGLDisplay = (sv5Var = tv5Var2.J).c) != null && (eGLSurface = sv5Var.f) != null) {
                    try {
                        sv5Var.b.eglSwapBuffers(eGLDisplay, eGLSurface);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 19:
                tv5 tv5Var3 = (tv5) ((mv0) obj).c;
                tv5Var3.presentFragment(new sl6(), true);
                tv5Var3.N = true;
                return;
            case 20:
                ((sv5) obj).finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            case 21:
                cw5 cw5Var = (cw5) obj;
                cw5Var.f.e.smoothScrollTo(0, cw5Var.getHeight());
                return;
            case 22:
                ((VideoFrame.I420Buffer) obj).release();
                return;
            case 23:
                km4 km4Var = (km4) obj;
                o16 o16Var = (o16) km4Var.c;
                if (o16Var == o16.b) {
                    km4Var.a(o16.a, true);
                    return;
                } else if (o16Var == o16.c) {
                    km4Var.a(o16.d, true);
                    return;
                } else {
                    return;
                }
            case 24:
                h26 h26Var = ((kh8) obj).U1;
                if (h26Var != null) {
                    h26Var.D0();
                    return;
                }
                return;
            case 25:
                ((j11) obj).b();
                return;
            case 26:
                ((o56) obj).a.B0.setVisibility(8);
                return;
            case 27:
                z56 z56Var = (z56) obj;
                LaunchActivity launchActivity = z56Var.c;
                launchActivity.O0 = false;
                boolean z = launchActivity.N0;
                launchActivity.G();
                if (z != launchActivity.N0) {
                    z56Var.requestLayout();
                    return;
                }
                return;
            case 28:
                j86 j86Var = ((b86) obj).c;
                j86Var.n1.presentFragment(p7b.e0(j86Var.Z0(), true));
                return;
            default:
                aa6 aa6Var = (aa6) obj;
                q59 q59Var = aa6Var.d;
                if (q59Var != null) {
                    aa6Var.i0(q59Var.getCurrentLink());
                    return;
                }
                return;
        }
    }
}
