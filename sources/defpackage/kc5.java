package defpackage;

import android.os.Looper;
import java.util.ArrayList;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Intro;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.web.HttpGetFileTask;
import org.webrtc.VideoFrame;
public final class kc5 implements Runnable {
    public final byte a;
    public final Object b;

    public kc5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        yu5 yu5Var;
        EGLDisplay eGLDisplay;
        EGLSurface eGLSurface;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((mc5) obj).invalidate();
                return;
            case 1:
                wc5 wc5Var = (wc5) obj;
                GroupCallMessage groupCallMessage = wc5Var.I;
                if (groupCallMessage != null) {
                    wc5Var.a.a(groupCallMessage.isSendDelayed(), true);
                    wc5Var.b.a(wc5Var.I.isSendError(), true);
                    return;
                }
                return;
            case 2:
                ((ld5) obj).requestLayout();
                return;
            case 3:
                ((sd5) obj).h(true);
                return;
            case 4:
                ce5 ce5Var = (ce5) obj;
                int i = ce5.W;
                de5 de5Var = ce5Var.V;
                ae5 ae5Var = de5Var.b;
                if (ae5Var != null) {
                    if (ae5Var.a.contains(ce5Var) || de5Var.b.c.contains(ce5Var)) {
                        de5Var.b.i(false);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ne5 ne5Var = (ne5) obj;
                ne5Var.Q0 = null;
                ne5Var.setVisibleParticipant(true);
                return;
            case 6:
                yf5 yf5Var = (yf5) obj;
                yf5Var.E = null;
                yf5Var.F = null;
                yf5Var.G = null;
                yf5Var.H = null;
                yf5Var.J = null;
                yf5Var.I = null;
                yf5Var.K = 0.0d;
                yf5Var.d0(false, true);
                yf5Var.d.n(null, null, yf5Var.r, null);
                yf5Var.f.setAnimation(yf5Var.S);
                yf5Var.S.H(0);
                return;
            case 7:
                et2.u(null, 2131749124, p31.b0(((ig5) obj).c), 2131624000, 36);
                return;
            case 8:
                fk3 fk3Var = ((z1a) ((ei5) obj)).f0;
                if (!fk3Var.x0.canScrollVertically(-1)) {
                    fk3Var.w0.g1(0, 0);
                    return;
                }
                return;
            case 9:
                ((ij5) obj).b.a();
                return;
            case 10:
                nm0 nm0Var = (nm0) obj;
                Utilities.g.c(new ug4(nm0Var, new ArrayList(((oj5) nm0Var.c).f), ((oj5) nm0Var.c).r, (byte) 24));
                return;
            case 11:
                ((uh4) obj).S();
                return;
            case 12:
                HttpGetFileTask.b((HttpGetFileTask) obj);
                return;
            case 13:
                ((iq5) ((zj) obj).b).e(null);
                return;
            case 14:
                ((ImageReceiver) obj).invalidate();
                return;
            case 15:
                es5 es5Var = (es5) obj;
                u69 u69Var = es5Var.l1;
                if (es5Var.n1) {
                    u69Var.getAnimatedDrawable().F(0);
                    u69Var.setAnimation(es5Var.o1);
                    u69Var.d();
                    return;
                }
                return;
            case 16:
                zu5 zu5Var = (zu5) obj;
                yu5 yu5Var2 = zu5Var.J;
                int i2 = ctb.d6;
                int w0 = ctb.w0(null, i2, false);
                int i3 = yu5.E;
                yu5Var2.a(2131231542, 17, w0, true);
                zu5Var.J.c();
                yu5 yu5Var3 = zu5Var.J;
                yu5Var3.b(yu5Var3.w, 23, true);
                zu5Var.J.d();
                Intro.a(ctb.w0(null, i2, false));
                return;
            case 17:
                long currentTimeMillis = System.currentTimeMillis();
                zu5 zu5Var2 = (zu5) ((xu5) obj).b;
                Intro.setPage(zu5Var2.I);
                Intro.setDate(((float) (currentTimeMillis - zu5Var2.K)) / 1000.0f);
                Intro.onDrawFrame(0);
                yu5 yu5Var4 = zu5Var2.J;
                if (yu5Var4 != null && yu5Var4.isAlive() && (eGLDisplay = (yu5Var = zu5Var2.J).c) != null && (eGLSurface = yu5Var.f) != null) {
                    try {
                        yu5Var.b.eglSwapBuffers(eGLDisplay, eGLSurface);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 18:
                zu5 zu5Var3 = (zu5) ((av0) obj).c;
                zu5Var3.presentFragment(new yk6(), true);
                zu5Var3.N = true;
                return;
            case 19:
                ((yu5) obj).finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            case 20:
                iv5 iv5Var = (iv5) obj;
                iv5Var.f.e.smoothScrollTo(0, iv5Var.getHeight());
                return;
            case 21:
                ((VideoFrame.I420Buffer) obj).release();
                return;
            case 22:
                pl4 pl4Var = (pl4) obj;
                u06 u06Var = (u06) pl4Var.c;
                if (u06Var == u06.b) {
                    pl4Var.a(u06.a, true);
                    return;
                } else if (u06Var == u06.c) {
                    pl4Var.a(u06.d, true);
                    return;
                } else {
                    return;
                }
            case 23:
                n16 n16Var = ((tg8) obj).Q1;
                if (n16Var != null) {
                    n16Var.D0();
                    return;
                }
                return;
            case 24:
                ((x01) obj).b();
                return;
            case 25:
                ((u46) obj).a.B0.setVisibility(8);
                return;
            case 26:
                f56 f56Var = (f56) obj;
                LaunchActivity launchActivity = f56Var.c;
                launchActivity.O0 = false;
                boolean z = launchActivity.N0;
                launchActivity.G();
                if (z != launchActivity.N0) {
                    f56Var.requestLayout();
                    return;
                }
                return;
            case 27:
                p76 p76Var = ((h76) obj).c;
                p76Var.n1.presentFragment(v6b.d0(p76Var.Z0(), true));
                return;
            case 28:
                g96 g96Var = (g96) obj;
                x49 x49Var = g96Var.d;
                if (x49Var != null) {
                    g96Var.h0(x49Var.getCurrentLink());
                    return;
                }
                return;
            default:
                DictationAsr.l0((tn3) ((vn3) obj).b, false, new Object());
                return;
        }
    }
}
