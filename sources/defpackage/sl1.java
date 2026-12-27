package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stats;
public final class sl1 implements RequestDelegate {
    public final byte a;
    public final jm1 b;

    public sl1(jm1 jm1Var, byte b) {
        this.a = b;
        this.b = jm1Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final jm1 jm1Var = this.b;
        switch (b) {
            case 0:
                if (tL_error != null) {
                    an.h3(new ul1(tL_error, (byte) 0));
                    return;
                } else if (tLObject instanceof TLRPC.Updates) {
                    an.h3(new ol1(jm1Var, (byte) 3));
                    kq7.w1(jm1Var.r0).f4((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    return;
                }
            case 1:
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        jm1 jm1Var2 = jm1Var;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    TLRPC.TL_payments_starsRevenueStats tL_payments_starsRevenueStats = (TLRPC.TL_payments_starsRevenueStats) tLObject2;
                                    jm1Var2.o1 = elb.o0(tL_payments_starsRevenueStats.top_hours_graph, qo6.M0(2131748036, null), 0, false);
                                    TL_stats.StatsGraph statsGraph = tL_payments_starsRevenueStats.revenue_graph;
                                    if (statsGraph != null) {
                                        statsGraph.rate = (float) (1.0E7d / tL_payments_starsRevenueStats.usd_rate);
                                    }
                                    jm1Var2.p1 = elb.o0(statsGraph, qo6.M0(2131748035, null), 2, false);
                                    rkb rkbVar = jm1Var2.o1;
                                    if (rkbVar != null) {
                                        rkbVar.n = true;
                                    }
                                    jm1Var2.j1 = tL_payments_starsRevenueStats.usd_rate;
                                    jm1Var2.M(true, tL_payments_starsRevenueStats.status);
                                    jm1Var2.b1.animate().alpha(0.0f).setDuration(380L).setInterpolator(d93.h).withEndAction(new ol1(jm1Var2, (byte) 5)).start();
                                    jm1Var2.F();
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    jm1Var2.E((TLRPC.TL_payments_starsRevenueStats) tLObject2);
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        jm1 jm1Var2 = jm1Var;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    TLRPC.TL_payments_starsRevenueStats tL_payments_starsRevenueStats = (TLRPC.TL_payments_starsRevenueStats) tLObject2;
                                    jm1Var2.o1 = elb.o0(tL_payments_starsRevenueStats.top_hours_graph, qo6.M0(2131748036, null), 0, false);
                                    TL_stats.StatsGraph statsGraph = tL_payments_starsRevenueStats.revenue_graph;
                                    if (statsGraph != null) {
                                        statsGraph.rate = (float) (1.0E7d / tL_payments_starsRevenueStats.usd_rate);
                                    }
                                    jm1Var2.p1 = elb.o0(statsGraph, qo6.M0(2131748035, null), 2, false);
                                    rkb rkbVar = jm1Var2.o1;
                                    if (rkbVar != null) {
                                        rkbVar.n = true;
                                    }
                                    jm1Var2.j1 = tL_payments_starsRevenueStats.usd_rate;
                                    jm1Var2.M(true, tL_payments_starsRevenueStats.status);
                                    jm1Var2.b1.animate().alpha(0.0f).setDuration(380L).setInterpolator(d93.h).withEndAction(new ol1(jm1Var2, (byte) 5)).start();
                                    jm1Var2.F();
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    jm1Var2.E((TLRPC.TL_payments_starsRevenueStats) tLObject2);
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
        }
    }
}
