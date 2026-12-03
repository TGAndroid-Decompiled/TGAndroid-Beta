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
public final class qc5 implements Runnable {
    public final byte a;
    public final Object b;

    public qc5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        rv5 rv5Var;
        EGLDisplay eGLDisplay;
        EGLSurface eGLSurface;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                tb tbVar = ((rc5) obj).g;
                if (tbVar != null) {
                    tbVar.invalidate();
                    return;
                }
                return;
            case 1:
                ((fd5) obj).invalidate();
                return;
            case 2:
                pd5 pd5Var = (pd5) obj;
                GroupCallMessage groupCallMessage = pd5Var.I;
                if (groupCallMessage != null) {
                    pd5Var.a.a(groupCallMessage.isSendDelayed(), true);
                    pd5Var.b.a(pd5Var.I.isSendError(), true);
                    return;
                }
                return;
            case 3:
                ((ee5) obj).requestLayout();
                return;
            case 4:
                ((le5) obj).h(true);
                return;
            case 5:
                ve5 ve5Var = (ve5) obj;
                int i = ve5.W;
                we5 we5Var = ve5Var.V;
                te5 te5Var = we5Var.b;
                if (te5Var != null) {
                    if (te5Var.a.contains(ve5Var) || we5Var.b.c.contains(ve5Var)) {
                        we5Var.b.i(false);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                gf5 gf5Var = (gf5) obj;
                gf5Var.Q0 = null;
                gf5Var.setVisibleParticipant(true);
                return;
            case 7:
                rg5 rg5Var = (rg5) obj;
                rg5Var.E = null;
                rg5Var.F = null;
                rg5Var.G = null;
                rg5Var.H = null;
                rg5Var.J = null;
                rg5Var.I = null;
                rg5Var.K = 0.0d;
                rg5Var.e0(false, true);
                rg5Var.d.n(null, null, rg5Var.r, null);
                rg5Var.f.setAnimation(rg5Var.S);
                rg5Var.S.I(0);
                return;
            case 8:
                wt2.v(null, 2131749124, b41.b0(((bh5) obj).c), 2131624000, 36);
                return;
            case 9:
                yk3 yk3Var = ((p2a) ((xi5) obj)).f0;
                if (!yk3Var.x0.canScrollVertically(-1)) {
                    yk3Var.w0.g1(0, 0);
                    return;
                }
                return;
            case 10:
                ((bk5) obj).b.a();
                return;
            case 11:
                zm0 zm0Var = (zm0) obj;
                Utilities.g.c(new oh4(zm0Var, new ArrayList(((hk5) zm0Var.c).f), ((hk5) zm0Var.c).r, (byte) 24));
                return;
            case 12:
                ((bo4) obj).T();
                return;
            case 13:
                HttpGetFileTask.b((HttpGetFileTask) obj);
                return;
            case 14:
                ((br5) ((hk) obj).b).e(null);
                return;
            case 15:
                ((ImageReceiver) obj).invalidate();
                return;
            case 16:
                xs5 xs5Var = (xs5) obj;
                n79 n79Var = xs5Var.l1;
                if (xs5Var.n1) {
                    n79Var.getAnimatedDrawable().G(0);
                    n79Var.setAnimation(xs5Var.o1);
                    n79Var.d();
                    return;
                }
                return;
            case 17:
                sv5 sv5Var = (sv5) obj;
                rv5 rv5Var2 = sv5Var.J;
                int i2 = wtb.d6;
                int w0 = wtb.w0(null, i2, false);
                int i3 = rv5.E;
                rv5Var2.a(2131231542, 17, w0, true);
                sv5Var.J.c();
                rv5 rv5Var3 = sv5Var.J;
                rv5Var3.b(rv5Var3.w, 23, true);
                sv5Var.J.d();
                Intro.a(wtb.w0(null, i2, false));
                return;
            case 18:
                long currentTimeMillis = System.currentTimeMillis();
                sv5 sv5Var2 = (sv5) ((qv5) obj).b;
                Intro.setPage(sv5Var2.I);
                Intro.setDate(((float) (currentTimeMillis - sv5Var2.K)) / 1000.0f);
                Intro.onDrawFrame(0);
                rv5 rv5Var4 = sv5Var2.J;
                if (rv5Var4 != null && rv5Var4.isAlive() && (eGLDisplay = (rv5Var = sv5Var2.J).c) != null && (eGLSurface = rv5Var.f) != null) {
                    try {
                        rv5Var.b.eglSwapBuffers(eGLDisplay, eGLSurface);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 19:
                sv5 sv5Var3 = (sv5) ((mv0) obj).c;
                sv5Var3.presentFragment(new rl6(), true);
                sv5Var3.N = true;
                return;
            case 20:
                ((rv5) obj).finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            case 21:
                bw5 bw5Var = (bw5) obj;
                bw5Var.f.e.smoothScrollTo(0, bw5Var.getHeight());
                return;
            case 22:
                ((VideoFrame.I420Buffer) obj).release();
                return;
            case 23:
                jm4 jm4Var = (jm4) obj;
                n16 n16Var = (n16) jm4Var.c;
                if (n16Var == n16.b) {
                    jm4Var.a(n16.a, true);
                    return;
                } else if (n16Var == n16.c) {
                    jm4Var.a(n16.d, true);
                    return;
                } else {
                    return;
                }
            case 24:
                g26 g26Var = ((jh8) obj).U1;
                if (g26Var != null) {
                    g26Var.D0();
                    return;
                }
                return;
            case 25:
                ((j11) obj).b();
                return;
            case 26:
                ((n56) obj).a.B0.setVisibility(8);
                return;
            case 27:
                y56 y56Var = (y56) obj;
                LaunchActivity launchActivity = y56Var.c;
                launchActivity.O0 = false;
                boolean z = launchActivity.N0;
                launchActivity.G();
                if (z != launchActivity.N0) {
                    y56Var.requestLayout();
                    return;
                }
                return;
            case 28:
                i86 i86Var = ((a86) obj).c;
                i86Var.n1.presentFragment(o7b.e0(i86Var.Z0(), true));
                return;
            default:
                z96 z96Var = (z96) obj;
                p59 p59Var = z96Var.d;
                if (p59Var != null) {
                    z96Var.i0(p59Var.getCurrentLink());
                    return;
                }
                return;
        }
    }
}
