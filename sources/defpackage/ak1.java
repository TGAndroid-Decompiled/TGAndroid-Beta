package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stats;
public final class ak1 implements RequestDelegate {
    public final byte a;
    public final sk1 b;

    public ak1(sk1 sk1Var, byte b) {
        this.a = b;
        this.b = sk1Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final sk1 sk1Var = this.b;
        switch (b) {
            case 0:
                if (tL_error != null) {
                    bm.g3(new ck1(tL_error, (byte) 0));
                    return;
                } else if (tLObject instanceof TLRPC.Updates) {
                    bm.g3(new wj1(sk1Var, (byte) 3));
                    pk7.u1(sk1Var.o0).b4((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    return;
                }
            case 1:
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        sk1 sk1Var2 = sk1Var;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    TLRPC.TL_payments_starsRevenueStats tL_payments_starsRevenueStats = (TLRPC.TL_payments_starsRevenueStats) tLObject2;
                                    sk1Var2.l1 = pdb.g0(tL_payments_starsRevenueStats.top_hours_graph, wi6.M0(2131748064, null), 0, false);
                                    TL_stats.StatsGraph statsGraph = tL_payments_starsRevenueStats.revenue_graph;
                                    if (statsGraph != null) {
                                        statsGraph.rate = (float) (1.0E7d / tL_payments_starsRevenueStats.usd_rate);
                                    }
                                    sk1Var2.m1 = pdb.g0(statsGraph, wi6.M0(2131748063, null), 2, false);
                                    bdb bdbVar = sk1Var2.l1;
                                    if (bdbVar != null) {
                                        bdbVar.n = true;
                                    }
                                    sk1Var2.g1 = tL_payments_starsRevenueStats.usd_rate;
                                    sk1Var2.M(true, tL_payments_starsRevenueStats.status);
                                    sk1Var2.Y0.animate().alpha(0.0f).setDuration(380L).setInterpolator(a73.h).withEndAction(new wj1(sk1Var2, (byte) 5)).start();
                                    sk1Var2.F();
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    sk1Var2.E((TLRPC.TL_payments_starsRevenueStats) tLObject2);
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        sk1 sk1Var2 = sk1Var;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    TLRPC.TL_payments_starsRevenueStats tL_payments_starsRevenueStats = (TLRPC.TL_payments_starsRevenueStats) tLObject2;
                                    sk1Var2.l1 = pdb.g0(tL_payments_starsRevenueStats.top_hours_graph, wi6.M0(2131748064, null), 0, false);
                                    TL_stats.StatsGraph statsGraph = tL_payments_starsRevenueStats.revenue_graph;
                                    if (statsGraph != null) {
                                        statsGraph.rate = (float) (1.0E7d / tL_payments_starsRevenueStats.usd_rate);
                                    }
                                    sk1Var2.m1 = pdb.g0(statsGraph, wi6.M0(2131748063, null), 2, false);
                                    bdb bdbVar = sk1Var2.l1;
                                    if (bdbVar != null) {
                                        bdbVar.n = true;
                                    }
                                    sk1Var2.g1 = tL_payments_starsRevenueStats.usd_rate;
                                    sk1Var2.M(true, tL_payments_starsRevenueStats.status);
                                    sk1Var2.Y0.animate().alpha(0.0f).setDuration(380L).setInterpolator(a73.h).withEndAction(new wj1(sk1Var2, (byte) 5)).start();
                                    sk1Var2.F();
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    sk1Var2.E((TLRPC.TL_payments_starsRevenueStats) tLObject2);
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
