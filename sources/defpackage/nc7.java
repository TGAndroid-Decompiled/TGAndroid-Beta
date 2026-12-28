package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class nc7 implements uc9 {
    public final e a;
    public final vc7 b;

    public nc7(vc7 vc7Var, e eVar) {
        this.b = vc7Var;
        this.a = eVar;
    }

    @Override
    public final void B(View view, id9 id9Var, boolean z, boolean z2) {
        boolean z3;
        byte b;
        long j;
        boolean z4;
        cqb b1;
        id9 id9Var2;
        e eVar;
        boolean z5;
        boolean z6;
        id9 id9Var3;
        id9 id9Var4 = id9Var;
        if (id9Var4 != null) {
            vc7 vc7Var = this.b;
            mc7 mc7Var = vc7Var.h0;
            kc7 kc7Var = vc7Var.d0;
            int i = vc7Var.c;
            if (mc7Var != null) {
                if (!b6f.h(i).p() && id9Var4.d) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                od2 od2Var = vc7Var.T;
                if (od2Var != null) {
                    xa7 messageObject = od2Var.getMessageObject();
                    if (messageObject != null) {
                        TLRPC.Message message = messageObject.k;
                        long j2 = message.effect;
                        long j3 = id9Var4.c;
                        int i2 = (j3 > j2 ? 1 : (j3 == j2 ? 0 : -1));
                        b = 4;
                        int i3 = message.flags2;
                        if (i2 == 0) {
                            message.flags2 = i3 & (-5);
                            message.effect = 0L;
                            z5 = true;
                        } else {
                            message.flags2 = i3 | 4;
                            message.effect = j3;
                            z5 = false;
                        }
                        if (!z3) {
                            od2 od2Var2 = vc7Var.T;
                            ra7 j4 = vc7Var.j(messageObject);
                            if (vc7Var.Q.size() > 1) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            od2Var2.M3(messageObject, j4, z6, false, false);
                            mc7 mc7Var2 = vc7Var.h0;
                            if (z5) {
                                id9Var3 = null;
                            } else {
                                id9Var3 = id9Var4;
                            }
                            mc7Var2.setSelectedReactionAnimated(id9Var3);
                            if (vc7Var.h0.getReactionsWindow() != null && vc7Var.h0.getReactionsWindow().m != null) {
                                x63 x63Var = vc7Var.h0.getReactionsWindow().m;
                                if (z5) {
                                    id9Var4 = null;
                                }
                                x63Var.setSelectedReaction(id9Var4);
                                vc7Var.h0.getReactionsWindow().a.invalidate();
                            }
                        }
                        kc7Var.c();
                        if (!z5) {
                            kc7Var.n(vc7Var.T, 0, false, false);
                        }
                        if (z3) {
                            TLRPC.Message message2 = messageObject.k;
                            message2.effect = j2;
                            if (j2 == 0) {
                                message2.flags2 &= -5;
                            }
                        }
                        lc7 lc7Var = vc7Var.a0;
                        if (lc7Var != null) {
                            lc7Var.setEffect(messageObject.k.effect);
                        }
                        vc7Var.m(messageObject.k.effect);
                    } else {
                        return;
                    }
                } else {
                    b = 4;
                    if (vc7Var.o0 != null) {
                        long j5 = id9Var4.c;
                        if (j5 == vc7Var.L) {
                            vc7Var.L = 0L;
                            z4 = true;
                            j = 0;
                        } else {
                            vc7Var.L = j5;
                            j = j5;
                            z4 = false;
                        }
                        lc7 lc7Var2 = vc7Var.a0;
                        if (lc7Var2 != null) {
                            lc7Var2.setEffect(j);
                        }
                        vc7Var.m(vc7Var.L);
                        if (!z3) {
                            if (vc7Var.L == 0) {
                                b1 = null;
                            } else {
                                b1 = gj7.w1(i).b1(vc7Var.L);
                            }
                            an anVar = vc7Var.M;
                            if (anVar != null) {
                                if (vc7Var.L != 0 && b1 != null) {
                                    anVar.g(nz3.g(b1.emoticon), true);
                                } else {
                                    anVar.g(null, true);
                                }
                            }
                            mc7 mc7Var3 = vc7Var.h0;
                            if (z4) {
                                id9Var2 = null;
                            } else {
                                id9Var2 = id9Var4;
                            }
                            mc7Var3.setSelectedReactionAnimated(id9Var2);
                            if (vc7Var.h0.getReactionsWindow() != null && vc7Var.h0.getReactionsWindow().m != null) {
                                x63 x63Var2 = vc7Var.h0.getReactionsWindow().m;
                                if (z4) {
                                    id9Var4 = null;
                                }
                                x63Var2.setSelectedReaction(id9Var4);
                                vc7Var.h0.getReactionsWindow().a.invalidate();
                            }
                        }
                        kc7Var.c();
                        if (!z4) {
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            long j6 = vc7Var.L;
                            tL_message.effect = j6;
                            if (j6 != 0) {
                                tL_message.flags2 |= 4;
                            }
                            vc7Var.d0.d(null, 0, null, new xa7(i, tL_message, false, false), 0, false, false, 0.0f, 0.0f, true);
                        }
                    }
                }
                if (z3 && (eVar = this.a) != null) {
                    new u41(vc7Var.J, vc7Var.b).Q(2131624228, 36, nm.S2(ki6.M0(2131754206, null), -1, 2, new xh0(eVar, b), null)).j();
                }
                vc7Var.K.invalidate();
            }
        }
    }

    @Override
    public final boolean J() {
        return true;
    }

    @Override
    public final boolean L() {
        return false;
    }

    @Override
    public final boolean n0() {
        return false;
    }

    @Override
    public final void b0() {
    }

    @Override
    public final void Z(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
