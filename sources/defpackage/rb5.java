package defpackage;

import java.util.ArrayList;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import org.telegram.messenger.Intro;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.web.HttpGetFileTask;
public final class rb5 implements Runnable {
    public final byte a;
    public final Object b;

    public rb5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        qe5 qe5Var = (qe5) this.b;
        synchronized (qe5Var) {
            if (qe5Var.a) {
                return;
            }
            qe5Var.a = true;
            Runnable runnable = qe5Var.b;
            if (runnable != null) {
                runnable.run();
                qe5Var.b = null;
            }
        }
    }

    @Override
    public final void run() {
        v46 v46Var;
        EGLDisplay eGLDisplay;
        EGLSurface eGLSurface;
        switch (this.a) {
            case 0:
                ((vb5) this.b).k();
                return;
            case 1:
                oe5 oe5Var = (oe5) this.b;
                synchronized (oe5Var) {
                    if (!oe5Var.a) {
                        oe5Var.a = true;
                        Runnable runnable = oe5Var.b;
                        if (runnable != null) {
                            runnable.run();
                            oe5Var.b = null;
                        }
                        return;
                    }
                    return;
                }
            case 2:
                ((ye5) this.b).close();
                return;
            case 3:
                a();
                return;
            case 4:
                pe5 pe5Var = (pe5) this.b;
                pe5Var.c = true;
                pe5Var.a();
                return;
            case 5:
                uf5 uf5Var = (uf5) this.b;
                uf5Var.c("AUTH_CANCELED");
                uf5Var.e();
                if (scf.b == uf5Var) {
                    scf.b = null;
                    return;
                }
                return;
            case 6:
                ((xy7) this.b).dismiss();
                return;
            case 7:
                xh5 xh5Var = (xh5) this.b;
                xh5Var.b.j3.O(true);
                xh5Var.g0(true);
                return;
            case 8:
                gi5 gi5Var = (gi5) this.b;
                gi5Var.p = false;
                if (gi5Var.e != 0) {
                    gi5Var.n();
                    if (gi5Var.q) {
                        gi5Var.q = false;
                        gi5Var.c();
                        return;
                    }
                    if (gi5Var.e == 3) {
                        gi5Var.e();
                    } else {
                        gi5Var.d();
                    }
                    gi5Var.a.invalidate();
                    gi5Var.b.t();
                    return;
                }
                return;
            case 9:
                jl5 jl5Var = (jl5) this.b;
                yl5 yl5Var = jl5Var.f;
                vj5 vj5Var = yl5Var.k1;
                xz5 xz5Var = jl5Var.d;
                if (xz5Var != null) {
                    vj5Var.O0 = xz5Var;
                    vj5Var.u1 = null;
                    vj5Var.v1 = null;
                    jl5Var.d = null;
                }
                TLRPC.Chat N0 = pq7.v1(yl5Var.m1.a).N0(Long.valueOf(-jl5Var.e));
                xz5 a = xz5.a(0, N0);
                xz5 a2 = xz5.a(1, N0);
                if (xz5.e(jl5Var.b) == null) {
                    a2 = xz5.e(jl5Var.c);
                }
                vj5Var.setCreateThumbFromParent(false);
                vj5Var.H(null, a, a2, true);
                jl5Var.c = null;
                jl5Var.b = null;
                cn.Z3(yl5Var.I1);
                jl5Var.a(1.0f);
                return;
            case 10:
                wb wbVar = ((ml5) this.b).g;
                if (wbVar != null) {
                    wbVar.invalidate();
                    return;
                }
                return;
            case 11:
                ((am5) this.b).invalidate();
                return;
            case 12:
                km5 km5Var = (km5) this.b;
                GroupCallMessage groupCallMessage = km5Var.L;
                if (groupCallMessage != null) {
                    km5Var.a.a(groupCallMessage.isSendDelayed(), true);
                    km5Var.b.a(km5Var.L.isSendError(), true);
                    return;
                }
                return;
            case 13:
                ((ym5) this.b).requestLayout();
                return;
            case 14:
                ((fn5) this.b).h(true);
                return;
            case 15:
                on5 on5Var = (on5) this.b;
                int i = on5.c0;
                pn5 pn5Var = on5Var.b0;
                mn5 mn5Var = pn5Var.b;
                if (mn5Var != null) {
                    if (mn5Var.a.contains(on5Var) || pn5Var.b.c.contains(on5Var)) {
                        pn5Var.b.i(false);
                        return;
                    }
                    return;
                }
                return;
            case 16:
                zn5 zn5Var = (zn5) this.b;
                zn5Var.T0 = null;
                zn5Var.setVisibleParticipant(true);
                return;
            case 17:
                jp5 jp5Var = (jp5) this.b;
                jp5Var.x = null;
                jp5Var.y = null;
                jp5Var.H = null;
                jp5Var.I = null;
                jp5Var.K = null;
                jp5Var.J = null;
                jp5Var.L = 0.0d;
                jp5Var.l0(false, true);
                jp5Var.d.m(null, null, jp5Var.r, null);
                jp5Var.f.setAnimation(jp5Var.T);
                jp5Var.T.I(0);
                return;
            case 18:
                ax2.v(null, 2131749017, d61.b0(((tp5) this.b).c), 2131624000, 36);
                return;
            case 19:
                np3 np3Var = ((jfa) ((pr5) this.b)).i0;
                if (!np3Var.A0.canScrollVertically(-1)) {
                    np3Var.z0.g1(0, 0);
                    return;
                }
                return;
            case 20:
                ((ts5) this.b).b.a();
                return;
            case 21:
                cp0 cp0Var = (cp0) this.b;
                Utilities.g.b(new qn4(cp0Var, new ArrayList(((zs5) cp0Var.c).f), ((zs5) cp0Var.c).r, (byte) 24));
                return;
            case 22:
                ((lo4) this.b).O0();
                return;
            case 23:
                HttpGetFileTask.b((HttpGetFileTask) this.b);
                return;
            case 24:
                ((ka3) this.b).requestLayout();
                return;
            case 25:
                ((wz5) ((vl) this.b).b).e(null);
                return;
            case 26:
                q16 q16Var = (q16) this.b;
                yj9 yj9Var = q16Var.o1;
                if (q16Var.q1) {
                    yj9Var.getAnimatedDrawable().G(0);
                    yj9Var.setAnimation(q16Var.r1);
                    yj9Var.d();
                    return;
                }
                return;
            case 27:
                w46 w46Var = (w46) this.b;
                v46 v46Var2 = w46Var.M;
                int i2 = l8c.X5;
                int v0 = l8c.v0(null, i2, false);
                int i3 = v46.H;
                v46Var2.a(2131231545, 17, v0, true);
                w46Var.M.c();
                v46 v46Var3 = w46Var.M;
                v46Var3.b(v46Var3.w, 23, true);
                w46Var.M.d();
                Intro.a(l8c.v0(null, i2, false));
                return;
            case 28:
                long currentTimeMillis = System.currentTimeMillis();
                w46 w46Var2 = (w46) ((t46) this.b).b;
                Intro.setPage(w46Var2.L);
                Intro.setDate(((float) (currentTimeMillis - w46Var2.N)) / 1000.0f);
                Intro.onDrawFrame(0);
                v46 v46Var4 = w46Var2.M;
                if (v46Var4 != null && v46Var4.isAlive() && (eGLDisplay = (v46Var = w46Var2.M).c) != null && (eGLSurface = v46Var.f) != null) {
                    try {
                        v46Var.b.eglSwapBuffers(eGLDisplay, eGLSurface);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            default:
                w46 w46Var3 = (w46) ((kx0) this.b).c;
                w46Var3.presentFragment(new ev6(), true);
                w46Var3.Q = true;
                return;
        }
    }
}
