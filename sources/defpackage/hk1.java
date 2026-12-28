package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hk1 implements RequestDelegate {
    public final byte a;
    public final yk1 b;

    public hk1(yk1 yk1Var, byte b) {
        this.a = b;
        this.b = yk1Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final yk1 yk1Var = this.b;
        switch (b) {
            case 0:
                if (tL_error != null) {
                    nm.h3(new jk1(tL_error, (byte) 0));
                    return;
                } else if (tLObject instanceof ezc) {
                    nm.h3(new dk1(yk1Var, (byte) 3));
                    gj7.w1(yk1Var.r0).f4((ezc) tLObject, false);
                    return;
                } else {
                    return;
                }
            case 1:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        yk1 yk1Var2 = yk1Var;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof egd) {
                                    egd egdVar = (egd) tLObject2;
                                    yk1Var2.o1 = z9b.o0(egdVar.top_hours_graph, ki6.M0(2131748036, null), 0, false);
                                    grc grcVar = egdVar.revenue_graph;
                                    if (grcVar != null) {
                                        grcVar.rate = (float) (1.0E7d / egdVar.usd_rate);
                                    }
                                    yk1Var2.p1 = z9b.o0(grcVar, ki6.M0(2131748035, null), 2, false);
                                    m9b m9bVar = yk1Var2.o1;
                                    if (m9bVar != null) {
                                        m9bVar.n = true;
                                    }
                                    yk1Var2.j1 = egdVar.usd_rate;
                                    yk1Var2.M(true, egdVar.status);
                                    yk1Var2.b1.animate().alpha(0.0f).setDuration(380L).setInterpolator(h63.h).withEndAction(new dk1(yk1Var2, (byte) 6)).start();
                                    yk1Var2.F();
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof egd) {
                                    yk1Var2.E((egd) tLObject2);
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        yk1 yk1Var2 = yk1Var;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof egd) {
                                    egd egdVar = (egd) tLObject2;
                                    yk1Var2.o1 = z9b.o0(egdVar.top_hours_graph, ki6.M0(2131748036, null), 0, false);
                                    grc grcVar = egdVar.revenue_graph;
                                    if (grcVar != null) {
                                        grcVar.rate = (float) (1.0E7d / egdVar.usd_rate);
                                    }
                                    yk1Var2.p1 = z9b.o0(grcVar, ki6.M0(2131748035, null), 2, false);
                                    m9b m9bVar = yk1Var2.o1;
                                    if (m9bVar != null) {
                                        m9bVar.n = true;
                                    }
                                    yk1Var2.j1 = egdVar.usd_rate;
                                    yk1Var2.M(true, egdVar.status);
                                    yk1Var2.b1.animate().alpha(0.0f).setDuration(380L).setInterpolator(h63.h).withEndAction(new dk1(yk1Var2, (byte) 6)).start();
                                    yk1Var2.F();
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof egd) {
                                    yk1Var2.E((egd) tLObject2);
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
