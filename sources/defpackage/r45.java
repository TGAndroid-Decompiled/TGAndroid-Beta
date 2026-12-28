package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Intro;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.ui.web.HttpGetFileTask;
public final class r45 implements Runnable {
    public final byte a;
    public final Object b;

    public r45(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        ga5 ga5Var = (ga5) this.b;
        synchronized (ga5Var) {
            if (ga5Var.a) {
                return;
            }
            ga5Var.a = true;
            Runnable runnable = ga5Var.b;
            if (runnable != null) {
                runnable.run();
                ga5Var.b = null;
            }
        }
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ((t45) this.b).invalidateSelf();
                return;
            case 1:
                v45 v45Var = (v45) this.b;
                d8b d8bVar = v45Var.e;
                if (d8bVar != null) {
                    d8bVar.d();
                    v45Var.invalidateSelf();
                    return;
                }
                return;
            case 2:
                ((m75) this.b).k();
                return;
            case 3:
                ea5 ea5Var = (ea5) this.b;
                synchronized (ea5Var) {
                    if (!ea5Var.a) {
                        ea5Var.a = true;
                        Runnable runnable = ea5Var.b;
                        if (runnable != null) {
                            runnable.run();
                            ea5Var.b = null;
                        }
                        return;
                    }
                    return;
                }
            case 4:
                ((oa5) this.b).close();
                return;
            case 5:
                a();
                return;
            case 6:
                fa5 fa5Var = (fa5) this.b;
                fa5Var.c = true;
                fa5Var.a();
                return;
            case 7:
                ib5 ib5Var = (ib5) this.b;
                ib5Var.c("AUTH_CANCELED");
                ib5Var.e();
                if (zmh.b == ib5Var) {
                    zmh.b = null;
                    return;
                }
                return;
            case 8:
                ((or7) this.b).dismiss();
                return;
            case 9:
                kd5 kd5Var = (kd5) this.b;
                kd5Var.b.j3.O(true);
                kd5Var.h0(true);
                return;
            case 10:
                td5 td5Var = (td5) this.b;
                td5Var.p = false;
                if (td5Var.e != 0) {
                    td5Var.n();
                    if (td5Var.q) {
                        td5Var.q = false;
                        td5Var.c();
                        return;
                    }
                    if (td5Var.e == 3) {
                        td5Var.e();
                    } else {
                        td5Var.d();
                    }
                    td5Var.a.invalidate();
                    td5Var.b.F();
                    return;
                }
                return;
            case 11:
                xf5 xf5Var = (xf5) this.b;
                mg5 mg5Var = xf5Var.f;
                ye5 ye5Var = mg5Var.k1;
                yt5 yt5Var = xf5Var.d;
                if (yt5Var != null) {
                    ye5Var.O0 = yt5Var;
                    ye5Var.u1 = null;
                    ye5Var.v1 = null;
                    xf5Var.d = null;
                }
                tub O0 = gj7.w1(mg5Var.m1.a).O0(Long.valueOf(-xf5Var.e));
                yt5 a = yt5.a(0, O0);
                yt5 a2 = yt5.a(1, O0);
                if (yt5.e(xf5Var.b) == null) {
                    a2 = yt5.e(xf5Var.c);
                }
                ye5Var.setCreateThumbFromParent(false);
                ye5Var.H(null, a, a2, true);
                xf5Var.c = null;
                xf5Var.b = null;
                nm.a4(mg5Var.I1);
                xf5Var.a(1.0f);
                return;
            case 12:
                ub ubVar = ((ag5) this.b).g;
                if (ubVar != null) {
                    ubVar.invalidate();
                    return;
                }
                return;
            case 13:
                ((re5) this.b).invalidate();
                return;
            case 14:
                xg5 xg5Var = (xg5) this.b;
                GroupCallMessage groupCallMessage = xg5Var.L;
                if (groupCallMessage != null) {
                    xg5Var.a.a(groupCallMessage.isSendDelayed(), true);
                    xg5Var.b.a(xg5Var.L.isSendError(), true);
                    return;
                }
                return;
            case 15:
                ((lh5) this.b).requestLayout();
                return;
            case 16:
                ((rh5) this.b).h(true);
                return;
            case 17:
                zh5 zh5Var = (zh5) this.b;
                int i = zh5.c0;
                ix0 ix0Var = zh5Var.b0;
                xh5 xh5Var = (xh5) ix0Var.c;
                if (xh5Var != null) {
                    if (xh5Var.a.contains(zh5Var) || ((xh5) ix0Var.c).c.contains(zh5Var)) {
                        ((xh5) ix0Var.c).i(false);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                fi5 fi5Var = (fi5) this.b;
                fi5Var.T0 = null;
                fi5Var.setVisibleParticipant(true);
                return;
            case 19:
                nj5 nj5Var = (nj5) this.b;
                nj5Var.x = null;
                nj5Var.y = null;
                nj5Var.H = null;
                nj5Var.I = null;
                nj5Var.K = null;
                nj5Var.J = null;
                nj5Var.L = 0.0d;
                nj5Var.m0(false, true);
                nj5Var.d.m(null, null, nj5Var.r, null);
                nj5Var.f.setAnimation(nj5Var.T);
                nj5Var.T.I(0);
                return;
            case 20:
                du2.v(null, 2131749020, u41.b0(((xj5) this.b).c), 2131624000, 36);
                return;
            case 21:
                hm3 hm3Var = ((g5a) ((sl5) this.b)).i0;
                if (!hm3Var.A0.canScrollVertically(-1)) {
                    hm3Var.z0.g1(0, 0);
                    return;
                }
                return;
            case 22:
                ((vm5) this.b).b.a();
                return;
            case 23:
                co0 co0Var = (co0) this.b;
                Utilities.g.b(new rj4(co0Var, new ArrayList(((bn5) co0Var.c).f), ((bn5) co0Var.c).r, (byte) 24));
                return;
            case 24:
                ((ae3) this.b).F();
                return;
            case 25:
                HttpGetFileTask.b((HttpGetFileTask) this.b);
                return;
            case 26:
                ((f73) this.b).requestLayout();
                return;
            case 27:
                ((xt5) ((gl) this.b).b).e(null);
                return;
            case 28:
                sv5 sv5Var = (sv5) this.b;
                sa9 sa9Var = sv5Var.o1;
                if (sv5Var.q1) {
                    sa9Var.getAnimatedDrawable().G(0);
                    sa9Var.setAnimation(sv5Var.r1);
                    sa9Var.d();
                    return;
                }
                return;
            default:
                az5 az5Var = (az5) this.b;
                zy5 zy5Var = az5Var.M;
                int i2 = aje.X5;
                int v0 = aje.v0(null, i2, false);
                int i3 = zy5.H;
                zy5Var.a(2131231545, 17, v0, true);
                az5Var.M.c();
                zy5 zy5Var2 = az5Var.M;
                zy5Var2.b(zy5Var2.w, 23, true);
                az5Var.M.d();
                Intro.a(aje.v0(null, i2, false));
                return;
        }
    }
}
