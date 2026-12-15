package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stats;
public final class dk1 implements RequestDelegate {
    public final byte a;
    public final vk1 b;

    public dk1(vk1 vk1Var, byte b) {
        this.a = b;
        this.b = vk1Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final vk1 vk1Var = this.b;
        switch (b) {
            case 0:
                if (tL_error != null) {
                    bm.f3(new fk1(tL_error, (byte) 0));
                    return;
                } else if (tLObject instanceof TLRPC.Updates) {
                    bm.f3(new zj1(vk1Var, (byte) 3));
                    mj7.s1(vk1Var.o0).Z3((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    return;
                }
            case 1:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        vk1 vk1Var2 = vk1Var;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    TLRPC.TL_payments_starsRevenueStats tL_payments_starsRevenueStats = (TLRPC.TL_payments_starsRevenueStats) tLObject2;
                                    vk1Var2.l1 = tbb.h0(tL_payments_starsRevenueStats.top_hours_graph, ii6.M0(2131748113, null), 0, false);
                                    TL_stats.StatsGraph statsGraph = tL_payments_starsRevenueStats.revenue_graph;
                                    if (statsGraph != null) {
                                        statsGraph.rate = (float) (1.0E7d / tL_payments_starsRevenueStats.usd_rate);
                                    }
                                    vk1Var2.m1 = tbb.h0(statsGraph, ii6.M0(2131748112, null), 2, false);
                                    fbb fbbVar = vk1Var2.l1;
                                    if (fbbVar != null) {
                                        fbbVar.n = true;
                                    }
                                    vk1Var2.g1 = tL_payments_starsRevenueStats.usd_rate;
                                    vk1Var2.M(true, tL_payments_starsRevenueStats.status);
                                    vk1Var2.Y0.animate().alpha(0.0f).setDuration(380L).setInterpolator(f73.h).withEndAction(new zj1(vk1Var2, (byte) 5)).start();
                                    vk1Var2.F();
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    vk1Var2.E((TLRPC.TL_payments_starsRevenueStats) tLObject2);
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        vk1 vk1Var2 = vk1Var;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    TLRPC.TL_payments_starsRevenueStats tL_payments_starsRevenueStats = (TLRPC.TL_payments_starsRevenueStats) tLObject2;
                                    vk1Var2.l1 = tbb.h0(tL_payments_starsRevenueStats.top_hours_graph, ii6.M0(2131748113, null), 0, false);
                                    TL_stats.StatsGraph statsGraph = tL_payments_starsRevenueStats.revenue_graph;
                                    if (statsGraph != null) {
                                        statsGraph.rate = (float) (1.0E7d / tL_payments_starsRevenueStats.usd_rate);
                                    }
                                    vk1Var2.m1 = tbb.h0(statsGraph, ii6.M0(2131748112, null), 2, false);
                                    fbb fbbVar = vk1Var2.l1;
                                    if (fbbVar != null) {
                                        fbbVar.n = true;
                                    }
                                    vk1Var2.g1 = tL_payments_starsRevenueStats.usd_rate;
                                    vk1Var2.M(true, tL_payments_starsRevenueStats.status);
                                    vk1Var2.Y0.animate().alpha(0.0f).setDuration(380L).setInterpolator(f73.h).withEndAction(new zj1(vk1Var2, (byte) 5)).start();
                                    vk1Var2.F();
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    vk1Var2.E((TLRPC.TL_payments_starsRevenueStats) tLObject2);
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
