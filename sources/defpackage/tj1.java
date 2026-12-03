package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stats;
public final class tj1 implements RequestDelegate {
    public final byte a;
    public final kk1 b;

    public tj1(kk1 kk1Var, byte b) {
        this.a = b;
        this.b = kk1Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final kk1 kk1Var = this.b;
        switch (b) {
            case 0:
                if (tL_error != null) {
                    pl.e3(new vj1(tL_error, (byte) 0));
                    return;
                } else if (tLObject instanceof TLRPC.Updates) {
                    pl.e3(new pj1(kk1Var, (byte) 3));
                    ah7.s1(kk1Var.o0).Z3((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    return;
                }
            case 1:
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        kk1 kk1Var2 = kk1Var;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    TLRPC.TL_payments_starsRevenueStats tL_payments_starsRevenueStats = (TLRPC.TL_payments_starsRevenueStats) tLObject2;
                                    kk1Var2.l1 = p7b.g0(tL_payments_starsRevenueStats.top_hours_graph, qf6.M0(2131748145, null), 0, false);
                                    TL_stats.StatsGraph statsGraph = tL_payments_starsRevenueStats.revenue_graph;
                                    if (statsGraph != null) {
                                        statsGraph.rate = (float) (1.0E7d / tL_payments_starsRevenueStats.usd_rate);
                                    }
                                    kk1Var2.m1 = p7b.g0(statsGraph, qf6.M0(2131748144, null), 2, false);
                                    b7b b7bVar = kk1Var2.l1;
                                    if (b7bVar != null) {
                                        b7bVar.n = true;
                                    }
                                    kk1Var2.g1 = tL_payments_starsRevenueStats.usd_rate;
                                    kk1Var2.M(true, tL_payments_starsRevenueStats.status);
                                    kk1Var2.Y0.animate().alpha(0.0f).setDuration(380L).setInterpolator(k63.h).withEndAction(new pj1(kk1Var2, (byte) 5)).start();
                                    kk1Var2.F();
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    kk1Var2.E((TLRPC.TL_payments_starsRevenueStats) tLObject2);
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        kk1 kk1Var2 = kk1Var;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    TLRPC.TL_payments_starsRevenueStats tL_payments_starsRevenueStats = (TLRPC.TL_payments_starsRevenueStats) tLObject2;
                                    kk1Var2.l1 = p7b.g0(tL_payments_starsRevenueStats.top_hours_graph, qf6.M0(2131748145, null), 0, false);
                                    TL_stats.StatsGraph statsGraph = tL_payments_starsRevenueStats.revenue_graph;
                                    if (statsGraph != null) {
                                        statsGraph.rate = (float) (1.0E7d / tL_payments_starsRevenueStats.usd_rate);
                                    }
                                    kk1Var2.m1 = p7b.g0(statsGraph, qf6.M0(2131748144, null), 2, false);
                                    b7b b7bVar = kk1Var2.l1;
                                    if (b7bVar != null) {
                                        b7bVar.n = true;
                                    }
                                    kk1Var2.g1 = tL_payments_starsRevenueStats.usd_rate;
                                    kk1Var2.M(true, tL_payments_starsRevenueStats.status);
                                    kk1Var2.Y0.animate().alpha(0.0f).setDuration(380L).setInterpolator(k63.h).withEndAction(new pj1(kk1Var2, (byte) 5)).start();
                                    kk1Var2.F();
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    kk1Var2.E((TLRPC.TL_payments_starsRevenueStats) tLObject2);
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
