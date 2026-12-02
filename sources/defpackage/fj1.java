package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stats;
public final class fj1 implements RequestDelegate {
    public final byte a;
    public final wj1 b;

    public fj1(wj1 wj1Var, byte b) {
        this.a = b;
        this.b = wj1Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final wj1 wj1Var = this.b;
        switch (b) {
            case 0:
                if (tL_error != null) {
                    gl.d3(new hj1(tL_error, (byte) 0));
                    return;
                } else if (tLObject instanceof TLRPC.Updates) {
                    gl.d3(new bj1(wj1Var, (byte) 3));
                    fg7.s1(wj1Var.o0).Y3((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    return;
                }
            case 1:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        wj1 wj1Var2 = wj1Var;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    TLRPC.TL_payments_starsRevenueStats tL_payments_starsRevenueStats = (TLRPC.TL_payments_starsRevenueStats) tLObject2;
                                    wj1Var2.l1 = w6b.g0(tL_payments_starsRevenueStats.top_hours_graph, ue6.M0(2131748145, null), 0, false);
                                    TL_stats.StatsGraph statsGraph = tL_payments_starsRevenueStats.revenue_graph;
                                    if (statsGraph != null) {
                                        statsGraph.rate = (float) (1.0E7d / tL_payments_starsRevenueStats.usd_rate);
                                    }
                                    wj1Var2.m1 = w6b.g0(statsGraph, ue6.M0(2131748144, null), 2, false);
                                    i6b i6bVar = wj1Var2.l1;
                                    if (i6bVar != null) {
                                        i6bVar.n = true;
                                    }
                                    wj1Var2.g1 = tL_payments_starsRevenueStats.usd_rate;
                                    wj1Var2.M(true, tL_payments_starsRevenueStats.status);
                                    wj1Var2.Y0.animate().alpha(0.0f).setDuration(380L).setInterpolator(q53.h).withEndAction(new bj1(wj1Var2, (byte) 5)).start();
                                    wj1Var2.F();
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    wj1Var2.E((TLRPC.TL_payments_starsRevenueStats) tLObject2);
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        wj1 wj1Var2 = wj1Var;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    TLRPC.TL_payments_starsRevenueStats tL_payments_starsRevenueStats = (TLRPC.TL_payments_starsRevenueStats) tLObject2;
                                    wj1Var2.l1 = w6b.g0(tL_payments_starsRevenueStats.top_hours_graph, ue6.M0(2131748145, null), 0, false);
                                    TL_stats.StatsGraph statsGraph = tL_payments_starsRevenueStats.revenue_graph;
                                    if (statsGraph != null) {
                                        statsGraph.rate = (float) (1.0E7d / tL_payments_starsRevenueStats.usd_rate);
                                    }
                                    wj1Var2.m1 = w6b.g0(statsGraph, ue6.M0(2131748144, null), 2, false);
                                    i6b i6bVar = wj1Var2.l1;
                                    if (i6bVar != null) {
                                        i6bVar.n = true;
                                    }
                                    wj1Var2.g1 = tL_payments_starsRevenueStats.usd_rate;
                                    wj1Var2.M(true, tL_payments_starsRevenueStats.status);
                                    wj1Var2.Y0.animate().alpha(0.0f).setDuration(380L).setInterpolator(q53.h).withEndAction(new bj1(wj1Var2, (byte) 5)).start();
                                    wj1Var2.F();
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    wj1Var2.E((TLRPC.TL_payments_starsRevenueStats) tLObject2);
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
