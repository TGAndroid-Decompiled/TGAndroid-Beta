package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Intro;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.ui.web.HttpGetFileTask;
public final class s45 implements Runnable {
    public final byte a;
    public final Object b;

    public s45(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        ha5 ha5Var = (ha5) this.b;
        synchronized (ha5Var) {
            if (ha5Var.a) {
                return;
            }
            ha5Var.a = true;
            Runnable runnable = ha5Var.b;
            if (runnable != null) {
                runnable.run();
                ha5Var.b = null;
            }
        }
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ((u45) this.b).invalidateSelf();
                return;
            case 1:
                w45 w45Var = (w45) this.b;
                w9b w9bVar = w45Var.e;
                if (w9bVar != null) {
                    w9bVar.d();
                    w45Var.invalidateSelf();
                    return;
                }
                return;
            case 2:
                ((n75) this.b).k();
                return;
            case 3:
                fa5 fa5Var = (fa5) this.b;
                synchronized (fa5Var) {
                    if (!fa5Var.a) {
                        fa5Var.a = true;
                        Runnable runnable = fa5Var.b;
                        if (runnable != null) {
                            runnable.run();
                            fa5Var.b = null;
                        }
                        return;
                    }
                    return;
                }
            case 4:
                ((pa5) this.b).close();
                return;
            case 5:
                a();
                return;
            case 6:
                ga5 ga5Var = (ga5) this.b;
                ga5Var.c = true;
                ga5Var.a();
                return;
            case 7:
                kb5 kb5Var = (kb5) this.b;
                kb5Var.c("AUTH_CANCELED");
                kb5Var.e();
                if (oqh.b == kb5Var) {
                    oqh.b = null;
                    return;
                }
                return;
            case 8:
                ((ts7) this.b).dismiss();
                return;
            case 9:
                md5 md5Var = (md5) this.b;
                md5Var.b.j3.O(true);
                md5Var.h0(true);
                return;
            case 10:
                vd5 vd5Var = (vd5) this.b;
                vd5Var.p = false;
                if (vd5Var.e != 0) {
                    vd5Var.n();
                    if (vd5Var.q) {
                        vd5Var.q = false;
                        vd5Var.c();
                        return;
                    }
                    if (vd5Var.e == 3) {
                        vd5Var.e();
                    } else {
                        vd5Var.d();
                    }
                    vd5Var.a.invalidate();
                    vd5Var.b.F();
                    return;
                }
                return;
            case 11:
                zf5 zf5Var = (zf5) this.b;
                og5 og5Var = zf5Var.f;
                af5 af5Var = og5Var.k1;
                au5 au5Var = zf5Var.d;
                if (au5Var != null) {
                    af5Var.O0 = au5Var;
                    af5Var.u1 = null;
                    af5Var.v1 = null;
                    zf5Var.d = null;
                }
                bxb O0 = mk7.w1(og5Var.m1.a).O0(Long.valueOf(-zf5Var.e));
                au5 a = au5.a(0, O0);
                au5 a2 = au5.a(1, O0);
                if (au5.e(zf5Var.b) == null) {
                    a2 = au5.e(zf5Var.c);
                }
                af5Var.setCreateThumbFromParent(false);
                af5Var.H(null, a, a2, true);
                zf5Var.c = null;
                zf5Var.b = null;
                nm.a4(og5Var.I1);
                zf5Var.a(1.0f);
                return;
            case 12:
                ub ubVar = ((cg5) this.b).g;
                if (ubVar != null) {
                    ubVar.invalidate();
                    return;
                }
                return;
            case 13:
                ((te5) this.b).invalidate();
                return;
            case 14:
                zg5 zg5Var = (zg5) this.b;
                GroupCallMessage groupCallMessage = zg5Var.L;
                if (groupCallMessage != null) {
                    zg5Var.a.a(groupCallMessage.isSendDelayed(), true);
                    zg5Var.b.a(zg5Var.L.isSendError(), true);
                    return;
                }
                return;
            case 15:
                ((nh5) this.b).requestLayout();
                return;
            case 16:
                ((th5) this.b).h(true);
                return;
            case 17:
                bi5 bi5Var = (bi5) this.b;
                int i = bi5.c0;
                ix0 ix0Var = bi5Var.b0;
                zh5 zh5Var = (zh5) ix0Var.c;
                if (zh5Var != null) {
                    if (zh5Var.a.contains(bi5Var) || ((zh5) ix0Var.c).c.contains(bi5Var)) {
                        ((zh5) ix0Var.c).i(false);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                hi5 hi5Var = (hi5) this.b;
                hi5Var.T0 = null;
                hi5Var.setVisibleParticipant(true);
                return;
            case 19:
                pj5 pj5Var = (pj5) this.b;
                pj5Var.x = null;
                pj5Var.y = null;
                pj5Var.H = null;
                pj5Var.I = null;
                pj5Var.K = null;
                pj5Var.J = null;
                pj5Var.L = 0.0d;
                pj5Var.m0(false, true);
                pj5Var.d.m(null, null, pj5Var.r, null);
                pj5Var.f.setAnimation(pj5Var.T);
                pj5Var.T.I(0);
                return;
            case 20:
                eu2.v(null, 2131749020, v41.b0(((zj5) this.b).c), 2131624000, 36);
                return;
            case 21:
                im3 im3Var = ((c7a) ((ul5) this.b)).i0;
                if (!im3Var.A0.canScrollVertically(-1)) {
                    im3Var.z0.g1(0, 0);
                    return;
                }
                return;
            case 22:
                ((xm5) this.b).b.a();
                return;
            case 23:
                co0 co0Var = (co0) this.b;
                Utilities.g.b(new oj4(co0Var, new ArrayList(((dn5) co0Var.c).f), ((dn5) co0Var.c).r, (byte) 25));
                return;
            case 24:
                ((be3) this.b).F();
                return;
            case 25:
                HttpGetFileTask.b((HttpGetFileTask) this.b);
                return;
            case 26:
                ((g73) this.b).requestLayout();
                return;
            case 27:
                ((zt5) ((gl) this.b).b).e(null);
                return;
            case 28:
                uv5 uv5Var = (uv5) this.b;
                lc9 lc9Var = uv5Var.o1;
                if (uv5Var.q1) {
                    lc9Var.getAnimatedDrawable().G(0);
                    lc9Var.setAnimation(uv5Var.r1);
                    lc9Var.d();
                    return;
                }
                return;
            default:
                bz5 bz5Var = (bz5) this.b;
                az5 az5Var = bz5Var.M;
                int i2 = yle.X5;
                int v0 = yle.v0(null, i2, false);
                int i3 = az5.H;
                az5Var.a(2131231545, 17, v0, true);
                bz5Var.M.c();
                az5 az5Var2 = bz5Var.M;
                az5Var2.b(az5Var2.w, 23, true);
                bz5Var.M.d();
                Intro.a(yle.v0(null, i2, false));
                return;
        }
    }
}
