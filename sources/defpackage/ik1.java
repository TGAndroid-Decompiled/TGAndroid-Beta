package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ik1 implements RequestDelegate {
    public final byte a;
    public final zk1 b;

    public ik1(zk1 zk1Var, byte b) {
        this.a = b;
        this.b = zk1Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final zk1 zk1Var = this.b;
        switch (b) {
            case 0:
                if (tL_error != null) {
                    nm.h3(new kk1(tL_error, (byte) 0));
                    return;
                } else if (tLObject instanceof y1d) {
                    nm.h3(new ek1(zk1Var, (byte) 3));
                    mk7.w1(zk1Var.r0).d4((y1d) tLObject, false);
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
                        zk1 zk1Var2 = zk1Var;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof yid) {
                                    yid yidVar = (yid) tLObject2;
                                    zk1Var2.o1 = sbb.o0(yidVar.top_hours_graph, fj6.M0(2131748003, null), 0, false);
                                    ytc ytcVar = yidVar.revenue_graph;
                                    if (ytcVar != null) {
                                        ytcVar.rate = (float) (1.0E7d / yidVar.usd_rate);
                                    }
                                    zk1Var2.p1 = sbb.o0(ytcVar, fj6.M0(2131748002, null), 2, false);
                                    fbb fbbVar = zk1Var2.o1;
                                    if (fbbVar != null) {
                                        fbbVar.n = true;
                                    }
                                    zk1Var2.j1 = yidVar.usd_rate;
                                    zk1Var2.M(true, yidVar.status);
                                    zk1Var2.b1.animate().alpha(0.0f).setDuration(380L).setInterpolator(i63.h).withEndAction(new ek1(zk1Var2, (byte) 6)).start();
                                    zk1Var2.F();
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof yid) {
                                    zk1Var2.E((yid) tLObject2);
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
                        zk1 zk1Var2 = zk1Var;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof yid) {
                                    yid yidVar = (yid) tLObject2;
                                    zk1Var2.o1 = sbb.o0(yidVar.top_hours_graph, fj6.M0(2131748003, null), 0, false);
                                    ytc ytcVar = yidVar.revenue_graph;
                                    if (ytcVar != null) {
                                        ytcVar.rate = (float) (1.0E7d / yidVar.usd_rate);
                                    }
                                    zk1Var2.p1 = sbb.o0(ytcVar, fj6.M0(2131748002, null), 2, false);
                                    fbb fbbVar = zk1Var2.o1;
                                    if (fbbVar != null) {
                                        fbbVar.n = true;
                                    }
                                    zk1Var2.j1 = yidVar.usd_rate;
                                    zk1Var2.M(true, yidVar.status);
                                    zk1Var2.b1.animate().alpha(0.0f).setDuration(380L).setInterpolator(i63.h).withEndAction(new ek1(zk1Var2, (byte) 6)).start();
                                    zk1Var2.F();
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof yid) {
                                    zk1Var2.E((yid) tLObject2);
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
