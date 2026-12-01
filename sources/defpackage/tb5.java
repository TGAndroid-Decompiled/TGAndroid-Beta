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
public final class tb5 implements Runnable {
    public final byte a;
    public final Object b;

    public tb5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        xu5 xu5Var;
        EGLDisplay eGLDisplay;
        EGLSurface eGLSurface;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ub5 ub5Var = (ub5) obj;
                jc5 jc5Var = ub5Var.f;
                ga5 ga5Var = jc5Var.h1;
                iq5 iq5Var = ub5Var.d;
                if (iq5Var != null) {
                    ga5Var.L0 = iq5Var;
                    ga5Var.r1 = null;
                    ga5Var.s1 = null;
                    ub5Var.d = null;
                }
                TLRPC.Chat M0 = fg7.s1(jc5Var.j1.a).M0(Long.valueOf(-ub5Var.e));
                iq5 a = iq5.a(0, M0);
                iq5 a2 = iq5.a(1, M0);
                if (iq5.e(ub5Var.b) == null) {
                    a2 = iq5.e(ub5Var.c);
                }
                ga5Var.setCreateThumbFromParent(false);
                ga5Var.H(null, a, a2, true);
                ub5Var.c = null;
                ub5Var.b = null;
                gl.W3(jc5Var.F1);
                ub5Var.a(1.0f);
                return;
            case 1:
                sb sbVar = ((xb5) obj).g;
                if (sbVar != null) {
                    sbVar.invalidate();
                    return;
                }
                return;
            case 2:
                ((lc5) obj).invalidate();
                return;
            case 3:
                vc5 vc5Var = (vc5) obj;
                GroupCallMessage groupCallMessage = vc5Var.I;
                if (groupCallMessage != null) {
                    vc5Var.a.a(groupCallMessage.isSendDelayed(), true);
                    vc5Var.b.a(vc5Var.I.isSendError(), true);
                    return;
                }
                return;
            case 4:
                ((kd5) obj).requestLayout();
                return;
            case 5:
                ((rd5) obj).h(true);
                return;
            case 6:
                be5 be5Var = (be5) obj;
                int i = be5.W;
                ce5 ce5Var = be5Var.V;
                zd5 zd5Var = ce5Var.b;
                if (zd5Var != null) {
                    if (zd5Var.a.contains(be5Var) || ce5Var.b.c.contains(be5Var)) {
                        ce5Var.b.i(false);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                me5 me5Var = (me5) obj;
                me5Var.Q0 = null;
                me5Var.setVisibleParticipant(true);
                return;
            case 8:
                xf5 xf5Var = (xf5) obj;
                xf5Var.E = null;
                xf5Var.F = null;
                xf5Var.G = null;
                xf5Var.H = null;
                xf5Var.J = null;
                xf5Var.I = null;
                xf5Var.K = 0.0d;
                xf5Var.e0(false, true);
                xf5Var.d.n(null, null, xf5Var.r, null);
                xf5Var.f.setAnimation(xf5Var.S);
                xf5Var.S.H(0);
                return;
            case 9:
                et2.u(null, 2131749124, p31.b0(((hg5) obj).c), 2131624000, 36);
                return;
            case 10:
                fk3 fk3Var = ((a2a) ((di5) obj)).f0;
                if (!fk3Var.x0.canScrollVertically(-1)) {
                    fk3Var.w0.g1(0, 0);
                    return;
                }
                return;
            case 11:
                ((hj5) obj).b.a();
                return;
            case 12:
                nm0 nm0Var = (nm0) obj;
                Utilities.g.c(new tg4(nm0Var, new ArrayList(((nj5) nm0Var.c).f), ((nj5) nm0Var.c).r, (byte) 24));
                return;
            case 13:
                ((th4) obj).S();
                return;
            case 14:
                HttpGetFileTask.b((HttpGetFileTask) obj);
                return;
            case 15:
                ((hq5) ((zj) obj).b).e(null);
                return;
            case 16:
                ((ImageReceiver) obj).invalidate();
                return;
            case 17:
                ds5 ds5Var = (ds5) obj;
                w69 w69Var = ds5Var.l1;
                if (ds5Var.n1) {
                    w69Var.getAnimatedDrawable().F(0);
                    w69Var.setAnimation(ds5Var.o1);
                    w69Var.d();
                    return;
                }
                return;
            case 18:
                yu5 yu5Var = (yu5) obj;
                xu5 xu5Var2 = yu5Var.J;
                int i2 = etb.d6;
                int w0 = etb.w0(null, i2, false);
                int i3 = xu5.E;
                xu5Var2.a(2131231542, 17, w0, true);
                yu5Var.J.c();
                xu5 xu5Var3 = yu5Var.J;
                xu5Var3.b(xu5Var3.w, 23, true);
                yu5Var.J.d();
                Intro.a(etb.w0(null, i2, false));
                return;
            case 19:
                long currentTimeMillis = System.currentTimeMillis();
                yu5 yu5Var2 = (yu5) ((wu5) obj).b;
                Intro.setPage(yu5Var2.I);
                Intro.setDate(((float) (currentTimeMillis - yu5Var2.K)) / 1000.0f);
                Intro.onDrawFrame(0);
                xu5 xu5Var4 = yu5Var2.J;
                if (xu5Var4 != null && xu5Var4.isAlive() && (eGLDisplay = (xu5Var = yu5Var2.J).c) != null && (eGLSurface = xu5Var.f) != null) {
                    try {
                        xu5Var.b.eglSwapBuffers(eGLDisplay, eGLSurface);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 20:
                yu5 yu5Var3 = (yu5) ((av0) obj).c;
                yu5Var3.presentFragment(new xk6(), true);
                yu5Var3.N = true;
                return;
            case 21:
                ((xu5) obj).finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            case 22:
                hv5 hv5Var = (hv5) obj;
                hv5Var.f.e.smoothScrollTo(0, hv5Var.getHeight());
                return;
            case 23:
                ((VideoFrame.I420Buffer) obj).release();
                return;
            case 24:
                pl4 pl4Var = (pl4) obj;
                t06 t06Var = (t06) pl4Var.c;
                if (t06Var == t06.b) {
                    pl4Var.a(t06.a, true);
                    return;
                } else if (t06Var == t06.c) {
                    pl4Var.a(t06.d, true);
                    return;
                } else {
                    return;
                }
            case 25:
                m16 m16Var = ((ug8) obj).Q1;
                if (m16Var != null) {
                    m16Var.D0();
                    return;
                }
                return;
            case 26:
                ((x01) obj).b();
                return;
            case 27:
                ((t46) obj).a.B0.setVisibility(8);
                return;
            case 28:
                e56 e56Var = (e56) obj;
                LaunchActivity launchActivity = e56Var.c;
                launchActivity.O0 = false;
                boolean z = launchActivity.N0;
                launchActivity.G();
                if (z != launchActivity.N0) {
                    e56Var.requestLayout();
                    return;
                }
                return;
            default:
                o76 o76Var = ((g76) obj).c;
                o76Var.n1.presentFragment(w6b.e0(o76Var.Z0(), true));
                return;
        }
    }
}
