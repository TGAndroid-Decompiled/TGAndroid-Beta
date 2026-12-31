package defpackage;

import android.os.Looper;
import java.util.ArrayList;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import org.telegram.messenger.Intro;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.ui.web.HttpGetFileTask;
public final class u65 implements Runnable {
    public final byte a;
    public final Object b;

    public u65(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        n75 n75Var = (n75) this.b;
        synchronized (n75Var) {
            if (n75Var.a) {
                return;
            }
            n75Var.a = true;
            Runnable runnable = n75Var.b;
            if (runnable != null) {
                runnable.run();
                n75Var.b = null;
            }
        }
    }

    @Override
    public final void run() {
        ov5 ov5Var;
        EGLDisplay eGLDisplay;
        EGLSurface eGLSurface;
        switch (this.a) {
            case 0:
                l75 l75Var = (l75) this.b;
                synchronized (l75Var) {
                    if (!l75Var.a) {
                        l75Var.a = true;
                        Runnable runnable = l75Var.b;
                        if (runnable != null) {
                            runnable.run();
                            l75Var.b = null;
                        }
                        return;
                    }
                    return;
                }
            case 1:
                ((v75) this.b).close();
                return;
            case 2:
                a();
                return;
            case 3:
                m75 m75Var = (m75) this.b;
                m75Var.c = true;
                m75Var.a();
                return;
            case 4:
                q85 q85Var = (q85) this.b;
                q85Var.c("AUTH_CANCELED");
                q85Var.e();
                if (syh.b == q85Var) {
                    syh.b = null;
                    return;
                }
                return;
            case 5:
                ((no7) this.b).dismiss();
                return;
            case 6:
                sa5 sa5Var = (sa5) this.b;
                sa5Var.b.j3.O(true);
                sa5Var.e0(true);
                return;
            case 7:
                bb5 bb5Var = (bb5) this.b;
                bb5Var.p = false;
                if (bb5Var.e != 0) {
                    bb5Var.n();
                    if (bb5Var.q) {
                        bb5Var.q = false;
                        bb5Var.c();
                        return;
                    }
                    if (bb5Var.e == 3) {
                        bb5Var.e();
                    } else {
                        bb5Var.d();
                    }
                    bb5Var.a.invalidate();
                    bb5Var.b.l0();
                    return;
                }
                return;
            case 8:
                cd5 cd5Var = (cd5) this.b;
                rd5 rd5Var = cd5Var.f;
                fc5 fc5Var = rd5Var.k1;
                tq5 tq5Var = cd5Var.d;
                if (tq5Var != null) {
                    fc5Var.O0 = tq5Var;
                    fc5Var.u1 = null;
                    fc5Var.v1 = null;
                    cd5Var.d = null;
                }
                iqb O0 = gg7.w1(rd5Var.m1.a).O0(Long.valueOf(-cd5Var.e));
                tq5 a = tq5.a(0, O0);
                tq5 a2 = tq5.a(1, O0);
                if (tq5.e(cd5Var.b) == null) {
                    a2 = tq5.e(cd5Var.c);
                }
                fc5Var.setCreateThumbFromParent(false);
                fc5Var.H(null, a, a2, true);
                cd5Var.c = null;
                cd5Var.b = null;
                pm.a4(rd5Var.I1);
                cd5Var.a(1.0f);
                return;
            case 9:
                wb wbVar = ((fd5) this.b).g;
                if (wbVar != null) {
                    wbVar.invalidate();
                    return;
                }
                return;
            case 10:
                ((zb5) this.b).invalidate();
                return;
            case 11:
                ce5 ce5Var = (ce5) this.b;
                GroupCallMessage groupCallMessage = ce5Var.L;
                if (groupCallMessage != null) {
                    ce5Var.a.a(groupCallMessage.isSendDelayed(), true);
                    ce5Var.b.a(ce5Var.L.isSendError(), true);
                    return;
                }
                return;
            case 12:
                ((qe5) this.b).requestLayout();
                return;
            case 13:
                ((we5) this.b).h(true);
                return;
            case 14:
                ef5 ef5Var = (ef5) this.b;
                int i = ef5.c0;
                xw0 xw0Var = ef5Var.b0;
                cf5 cf5Var = (cf5) xw0Var.c;
                if (cf5Var != null) {
                    if (cf5Var.a.contains(ef5Var) || ((cf5) xw0Var.c).c.contains(ef5Var)) {
                        ((cf5) xw0Var.c).i(false);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                jf5 jf5Var = (jf5) this.b;
                jf5Var.T0 = null;
                jf5Var.setVisibleParticipant(true);
                return;
            case 16:
                qg5 qg5Var = (qg5) this.b;
                qg5Var.x = null;
                qg5Var.y = null;
                qg5Var.H = null;
                qg5Var.I = null;
                qg5Var.K = null;
                qg5Var.J = null;
                qg5Var.L = 0.0d;
                qg5Var.l0(false, true);
                qg5Var.d.n(null, null, qg5Var.r, null);
                qg5Var.f.setAnimation(qg5Var.T);
                qg5Var.T.I(0);
                return;
            case 17:
                os2.v(null, 2131749020, j41.b0((ch5) ((yy) this.b).d), 2131624000, 36);
                return;
            case 18:
                sk3 sk3Var = ((c1a) this.b).i0;
                if (!sk3Var.A0.canScrollVertically(-1)) {
                    sk3Var.z0.g1(0, 0);
                    return;
                }
                return;
            case 19:
                ((tj5) this.b).b.a();
                return;
            case 20:
                wn0 wn0Var = (wn0) this.b;
                Utilities.g.b(new ih4(wn0Var, new ArrayList(((zj5) wn0Var.c).f), ((zj5) wn0Var.c).r, (byte) 25));
                return;
            case 21:
                ((ej4) this.b).f2();
                return;
            case 22:
                HttpGetFileTask.b((HttpGetFileTask) this.b);
                return;
            case 23:
                ((q53) this.b).requestLayout();
                return;
            case 24:
                ((sq5) ((il) this.b).b).e(null);
                return;
            case 25:
                ks5 ks5Var = (ks5) this.b;
                d79 d79Var = ks5Var.o1;
                if (ks5Var.q1) {
                    d79Var.getAnimatedDrawable().G(0);
                    d79Var.setAnimation(ks5Var.r1);
                    d79Var.d();
                    return;
                }
                return;
            case 26:
                pv5 pv5Var = (pv5) this.b;
                ov5 ov5Var2 = pv5Var.M;
                int i2 = ave.X5;
                int v0 = ave.v0(null, i2, false);
                int i3 = ov5.H;
                ov5Var2.a(2131231545, 17, v0, true);
                pv5Var.M.c();
                ov5 ov5Var3 = pv5Var.M;
                ov5Var3.b(ov5Var3.w, 23, true);
                pv5Var.M.d();
                Intro.a(ave.v0(null, i2, false));
                return;
            case 27:
                long currentTimeMillis = System.currentTimeMillis();
                pv5 pv5Var2 = (pv5) ((nv5) this.b).b;
                Intro.setPage(pv5Var2.L);
                Intro.setDate(((float) (currentTimeMillis - pv5Var2.N)) / 1000.0f);
                Intro.onDrawFrame(0);
                ov5 ov5Var4 = pv5Var2.M;
                if (ov5Var4 != null && ov5Var4.isAlive() && (eGLDisplay = (ov5Var = pv5Var2.M).c) != null && (eGLSurface = ov5Var.f) != null) {
                    try {
                        ov5Var.b.eglSwapBuffers(eGLDisplay, eGLSurface);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 28:
                pv5 pv5Var3 = (pv5) ((uv0) this.b).c;
                pv5Var3.presentFragment(new tl6(), true);
                pv5Var3.Q = true;
                return;
            default:
                ((ov5) this.b).finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
        }
    }
}
