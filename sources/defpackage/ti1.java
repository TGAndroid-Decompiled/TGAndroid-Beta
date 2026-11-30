package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stats;
public final class ti1 implements RequestDelegate {
    public final byte a;
    public final kj1 b;

    public ti1(kj1 kj1Var, byte b) {
        this.a = b;
        this.b = kj1Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final kj1 kj1Var = this.b;
        switch (b) {
            case 0:
                if (tL_error != null) {
                    hl.d3(new vi1(tL_error, (byte) 0));
                    return;
                } else if (tLObject instanceof TLRPC.Updates) {
                    hl.d3(new pi1(kj1Var, (byte) 3));
                    ef7.s1(kj1Var.o0).Y3((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    return;
                }
            case 1:
                hl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        kj1 kj1Var2 = kj1Var;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    TLRPC.TL_payments_starsRevenueStats tL_payments_starsRevenueStats = (TLRPC.TL_payments_starsRevenueStats) tLObject2;
                                    kj1Var2.l1 = q5b.f0(tL_payments_starsRevenueStats.top_hours_graph, xd6.M0(2131748148, null), 0, false);
                                    TL_stats.StatsGraph statsGraph = tL_payments_starsRevenueStats.revenue_graph;
                                    if (statsGraph != null) {
                                        statsGraph.rate = (float) (1.0E7d / tL_payments_starsRevenueStats.usd_rate);
                                    }
                                    kj1Var2.m1 = q5b.f0(statsGraph, xd6.M0(2131748147, null), 2, false);
                                    c5b c5bVar = kj1Var2.l1;
                                    if (c5bVar != null) {
                                        c5bVar.n = true;
                                    }
                                    kj1Var2.g1 = tL_payments_starsRevenueStats.usd_rate;
                                    kj1Var2.M(true, tL_payments_starsRevenueStats.status);
                                    kj1Var2.Y0.animate().alpha(0.0f).setDuration(380L).setInterpolator(v43.h).withEndAction(new pi1(kj1Var2, (byte) 5)).start();
                                    kj1Var2.F();
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    kj1Var2.E((TLRPC.TL_payments_starsRevenueStats) tLObject2);
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                hl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        kj1 kj1Var2 = kj1Var;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    TLRPC.TL_payments_starsRevenueStats tL_payments_starsRevenueStats = (TLRPC.TL_payments_starsRevenueStats) tLObject2;
                                    kj1Var2.l1 = q5b.f0(tL_payments_starsRevenueStats.top_hours_graph, xd6.M0(2131748148, null), 0, false);
                                    TL_stats.StatsGraph statsGraph = tL_payments_starsRevenueStats.revenue_graph;
                                    if (statsGraph != null) {
                                        statsGraph.rate = (float) (1.0E7d / tL_payments_starsRevenueStats.usd_rate);
                                    }
                                    kj1Var2.m1 = q5b.f0(statsGraph, xd6.M0(2131748147, null), 2, false);
                                    c5b c5bVar = kj1Var2.l1;
                                    if (c5bVar != null) {
                                        c5bVar.n = true;
                                    }
                                    kj1Var2.g1 = tL_payments_starsRevenueStats.usd_rate;
                                    kj1Var2.M(true, tL_payments_starsRevenueStats.status);
                                    kj1Var2.Y0.animate().alpha(0.0f).setDuration(380L).setInterpolator(v43.h).withEndAction(new pi1(kj1Var2, (byte) 5)).start();
                                    kj1Var2.F();
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    kj1Var2.E((TLRPC.TL_payments_starsRevenueStats) tLObject2);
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
