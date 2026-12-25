package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class jj7 implements al9 {
    public final e a;
    public final qj7 b;

    public jj7(qj7 qj7Var, e eVar) {
        this.b = qj7Var;
        this.a = eVar;
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final boolean Q() {
        return false;
    }

    @Override
    public final void y(View view, pl9 pl9Var, boolean z, boolean z2) {
        boolean z3;
        byte b;
        long j;
        boolean z4;
        TLRPC.TL_availableEffect b1;
        pl9 pl9Var2;
        e eVar;
        boolean z5;
        boolean z6;
        pl9 pl9Var3;
        pl9 pl9Var4 = pl9Var;
        if (pl9Var4 != null) {
            qj7 qj7Var = this.b;
            ij7 ij7Var = qj7Var.h0;
            gj7 gj7Var = qj7Var.d0;
            int i = qj7Var.c;
            if (ij7Var != null) {
                if (!yuc.h(i).p() && pl9Var4.d) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                dg2 dg2Var = qj7Var.T;
                if (dg2Var != null) {
                    qh7 messageObject = dg2Var.getMessageObject();
                    if (messageObject != null) {
                        TLRPC.Message message = messageObject.k;
                        long j2 = message.effect;
                        long j3 = pl9Var4.c;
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
                            dg2 dg2Var2 = qj7Var.T;
                            lh7 j4 = qj7Var.j(messageObject);
                            if (qj7Var.Q.size() > 1) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            dg2Var2.L3(messageObject, j4, z6, false, false);
                            ij7 ij7Var2 = qj7Var.h0;
                            if (z5) {
                                pl9Var3 = null;
                            } else {
                                pl9Var3 = pl9Var4;
                            }
                            ij7Var2.setSelectedReactionAnimated(pl9Var3);
                            if (qj7Var.h0.getReactionsWindow() != null && qj7Var.h0.getReactionsWindow().m != null) {
                                aa3 aa3Var = qj7Var.h0.getReactionsWindow().m;
                                if (z5) {
                                    pl9Var4 = null;
                                }
                                aa3Var.setSelectedReaction(pl9Var4);
                                qj7Var.h0.getReactionsWindow().a.invalidate();
                            }
                        }
                        gj7Var.c();
                        if (!z5) {
                            gj7Var.n(qj7Var.T, 0, false, false);
                        }
                        if (z3) {
                            TLRPC.Message message2 = messageObject.k;
                            message2.effect = j2;
                            if (j2 == 0) {
                                message2.flags2 &= -5;
                            }
                        }
                        hj7 hj7Var = qj7Var.a0;
                        if (hj7Var != null) {
                            hj7Var.setEffect(messageObject.k.effect);
                        }
                        qj7Var.m(messageObject.k.effect);
                    } else {
                        return;
                    }
                } else {
                    b = 4;
                    if (qj7Var.o0 != null) {
                        long j5 = pl9Var4.c;
                        if (j5 == qj7Var.L) {
                            qj7Var.L = 0L;
                            z4 = true;
                            j = 0;
                        } else {
                            qj7Var.L = j5;
                            j = j5;
                            z4 = false;
                        }
                        hj7 hj7Var2 = qj7Var.a0;
                        if (hj7Var2 != null) {
                            hj7Var2.setEffect(j);
                        }
                        qj7Var.m(qj7Var.L);
                        if (!z3) {
                            if (qj7Var.L == 0) {
                                b1 = null;
                            } else {
                                b1 = cq7.w1(i).b1(qj7Var.L);
                            }
                            pn pnVar = qj7Var.M;
                            if (pnVar != null) {
                                if (qj7Var.L != 0 && b1 != null) {
                                    pnVar.g(s24.g(b1.emoticon), true);
                                } else {
                                    pnVar.g(null, true);
                                }
                            }
                            ij7 ij7Var3 = qj7Var.h0;
                            if (z4) {
                                pl9Var2 = null;
                            } else {
                                pl9Var2 = pl9Var4;
                            }
                            ij7Var3.setSelectedReactionAnimated(pl9Var2);
                            if (qj7Var.h0.getReactionsWindow() != null && qj7Var.h0.getReactionsWindow().m != null) {
                                aa3 aa3Var2 = qj7Var.h0.getReactionsWindow().m;
                                if (z4) {
                                    pl9Var4 = null;
                                }
                                aa3Var2.setSelectedReaction(pl9Var4);
                                qj7Var.h0.getReactionsWindow().a.invalidate();
                            }
                        }
                        gj7Var.c();
                        if (!z4) {
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            long j6 = qj7Var.L;
                            tL_message.effect = j6;
                            if (j6 != 0) {
                                tL_message.flags2 |= 4;
                            }
                            qj7Var.d0.d(null, 0, null, new qh7(i, tL_message, false, false), 0, false, false, 0.0f, 0.0f, true);
                        }
                    }
                }
                if (z3 && (eVar = this.a) != null) {
                    new b61(qj7Var.J, qj7Var.b).Q(2131624228, 36, cn.R2(uo6.M0(2131754206, null), -1, 2, new ti0(eVar, b), null)).j();
                }
                qj7Var.K.invalidate();
            }
        }
    }

    @Override
    public final boolean z() {
        return true;
    }

    @Override
    public final void M() {
    }

    @Override
    public final void H(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
