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
import org.telegram.ui.web.HttpGetFileTask;
import org.webrtc.VideoFrame;
public final class k75 implements Runnable {
    public final byte a;
    public final Object b;

    public k75(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        lx5 lx5Var;
        EGLDisplay eGLDisplay;
        EGLSurface eGLSurface;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                z75 z75Var = (z75) obj;
                synchronized (z75Var) {
                    if (!z75Var.a) {
                        z75Var.a = true;
                        Runnable runnable = z75Var.b;
                        if (runnable != null) {
                            runnable.run();
                            z75Var.b = null;
                        }
                        return;
                    }
                    return;
                }
            case 1:
                c95 c95Var = (c95) obj;
                c95Var.c("AUTH_CANCELED");
                c95Var.e();
                if (mxe.b == c95Var) {
                    mxe.b = null;
                    return;
                }
                return;
            case 2:
                ((uq7) obj).dismiss();
                return;
            case 3:
                db5 db5Var = (db5) obj;
                db5Var.b.h3.O(true);
                db5Var.Z(true);
                return;
            case 4:
                ie5 ie5Var = (ie5) obj;
                xe5 xe5Var = ie5Var.f;
                vc5 vc5Var = xe5Var.h1;
                ws5 ws5Var = ie5Var.d;
                if (ws5Var != null) {
                    vc5Var.L0 = ws5Var;
                    vc5Var.r1 = null;
                    vc5Var.s1 = null;
                    ie5Var.d = null;
                }
                TLRPC.Chat M0 = xi7.s1(xe5Var.j1.a).M0(Long.valueOf(-ie5Var.e));
                ws5 a = ws5.a(0, M0);
                ws5 a2 = ws5.a(1, M0);
                if (ws5.e(ie5Var.b) == null) {
                    a2 = ws5.e(ie5Var.c);
                }
                vc5Var.setCreateThumbFromParent(false);
                vc5Var.H(null, a, a2, true);
                ie5Var.c = null;
                ie5Var.b = null;
                bm.Y3(xe5Var.F1);
                ie5Var.a(1.0f);
                return;
            case 5:
                wb wbVar = ((le5) obj).g;
                if (wbVar != null) {
                    wbVar.invalidate();
                    return;
                }
                return;
            case 6:
                ((ze5) obj).invalidate();
                return;
            case 7:
                jf5 jf5Var = (jf5) obj;
                GroupCallMessage groupCallMessage = jf5Var.I;
                if (groupCallMessage != null) {
                    jf5Var.a.a(groupCallMessage.isSendDelayed(), true);
                    jf5Var.b.a(jf5Var.I.isSendError(), true);
                    return;
                }
                return;
            case 8:
                ((yf5) obj).requestLayout();
                return;
            case 9:
                ((fg5) obj).h(true);
                return;
            case 10:
                og5 og5Var = (og5) obj;
                int i = og5.W;
                pg5 pg5Var = og5Var.V;
                mg5 mg5Var = pg5Var.b;
                if (mg5Var != null) {
                    if (mg5Var.a.contains(og5Var) || pg5Var.b.c.contains(og5Var)) {
                        pg5Var.b.i(false);
                        return;
                    }
                    return;
                }
                return;
            case 11:
                zg5 zg5Var = (zg5) obj;
                zg5Var.Q0 = null;
                zg5Var.setVisibleParticipant(true);
                return;
            case 12:
                ki5 ki5Var = (ki5) obj;
                ki5Var.E = null;
                ki5Var.F = null;
                ki5Var.G = null;
                ki5Var.H = null;
                ki5Var.J = null;
                ki5Var.I = null;
                ki5Var.K = 0.0d;
                ki5Var.e0(false, true);
                ki5Var.d.n(null, null, ki5Var.r, null);
                ki5Var.f.setAnimation(ki5Var.S);
                ki5Var.S.I(0);
                return;
            case 13:
                lu2.u(null, 2131749116, m41.b0(((vi5) obj).c), 2131624000, 36);
                return;
            case 14:
                il3 il3Var = ((b5a) ((rk5) obj)).f0;
                if (!il3Var.x0.canScrollVertically(-1)) {
                    il3Var.w0.g1(0, 0);
                    return;
                }
                return;
            case 15:
                ((vl5) obj).b.a();
                return;
            case 16:
                kn0 kn0Var = (kn0) obj;
                Utilities.g.b(new ii4(kn0Var, new ArrayList(((bm5) kn0Var.c).f), ((bm5) kn0Var.c).r, (byte) 23));
                return;
            case 17:
                ((wr3) obj).A();
                return;
            case 18:
                HttpGetFileTask.b((HttpGetFileTask) obj);
                return;
            case 19:
                ((vs5) ((uk) obj).b).e(null);
                return;
            case 20:
                ((ImageReceiver) obj).invalidate();
                return;
            case 21:
                ru5 ru5Var = (ru5) obj;
                la9 la9Var = ru5Var.l1;
                if (ru5Var.n1) {
                    la9Var.getAnimatedDrawable().G(0);
                    la9Var.setAnimation(ru5Var.o1);
                    la9Var.d();
                    return;
                }
                return;
            case 22:
                mx5 mx5Var = (mx5) obj;
                lx5 lx5Var2 = mx5Var.J;
                int i2 = nwb.d6;
                int x0 = nwb.x0(null, i2, false);
                int i3 = lx5.E;
                lx5Var2.a(2131231542, 17, x0, true);
                mx5Var.J.c();
                lx5 lx5Var3 = mx5Var.J;
                lx5Var3.b(lx5Var3.w, 23, true);
                mx5Var.J.d();
                Intro.a(nwb.x0(null, i2, false));
                return;
            case 23:
                long currentTimeMillis = System.currentTimeMillis();
                mx5 mx5Var2 = (mx5) ((kx5) obj).b;
                Intro.setPage(mx5Var2.I);
                Intro.setDate(((float) (currentTimeMillis - mx5Var2.K)) / 1000.0f);
                Intro.onDrawFrame(0);
                lx5 lx5Var4 = mx5Var2.J;
                if (lx5Var4 != null && lx5Var4.isAlive() && (eGLDisplay = (lx5Var = mx5Var2.J).c) != null && (eGLSurface = lx5Var.f) != null) {
                    try {
                        lx5Var.b.eglSwapBuffers(eGLDisplay, eGLSurface);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 24:
                mx5 mx5Var3 = (mx5) ((xv0) obj).c;
                mx5Var3.presentFragment(new nn6(), true);
                mx5Var3.N = true;
                return;
            case 25:
                ((lx5) obj).finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            case 26:
                vx5 vx5Var = (vx5) obj;
                vx5Var.f.e.smoothScrollTo(0, vx5Var.getHeight());
                return;
            case 27:
                ((VideoFrame.I420Buffer) obj).release();
                return;
            case 28:
                zm4 zm4Var = (zm4) obj;
                i36 i36Var = (i36) zm4Var.c;
                if (i36Var == i36.b) {
                    zm4Var.a(i36.a, true);
                    return;
                } else if (i36Var == i36.c) {
                    zm4Var.a(i36.d, true);
                    return;
                } else {
                    return;
                }
            default:
                b46 b46Var = ((ek8) obj).A1;
                if (b46Var != null) {
                    b46Var.D0();
                    return;
                }
                return;
        }
    }
}
