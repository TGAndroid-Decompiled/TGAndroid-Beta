package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class db7 implements hb9 {
    public final e a;
    public final kb7 b;

    public db7(kb7 kb7Var, e eVar) {
        this.b = kb7Var;
        this.a = eVar;
    }

    @Override
    public final boolean E() {
        return false;
    }

    @Override
    public final void p(View view, wb9 wb9Var, boolean z, boolean z2) {
        boolean z3;
        long j;
        boolean z4;
        TLRPC.TL_availableEffect Z0;
        wb9 wb9Var2;
        e eVar;
        boolean z5;
        long j2;
        boolean z6;
        wb9 wb9Var3;
        wb9 wb9Var4 = wb9Var;
        if (wb9Var4 != null) {
            kb7 kb7Var = this.b;
            cb7 cb7Var = kb7Var.e0;
            ab7 ab7Var = kb7Var.a0;
            int i = kb7Var.c;
            if (cb7Var != null) {
                if (!uic.h(i).p() && wb9Var4.d) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                qd2 qd2Var = kb7Var.Q;
                if (qd2Var != null) {
                    k97 messageObject = qd2Var.getMessageObject();
                    if (messageObject != null) {
                        TLRPC.Message message = messageObject.k;
                        long j3 = message.effect;
                        long j4 = wb9Var4.c;
                        int i2 = (j4 > j3 ? 1 : (j4 == j3 ? 0 : -1));
                        int i3 = message.flags2;
                        if (i2 == 0) {
                            message.flags2 = i3 & (-5);
                            message.effect = 0L;
                            z5 = true;
                        } else {
                            message.flags2 = i3 | 4;
                            message.effect = j4;
                            z5 = false;
                        }
                        if (!z3) {
                            qd2 qd2Var2 = kb7Var.Q;
                            j2 = j3;
                            f97 j5 = kb7Var.j(messageObject);
                            if (kb7Var.N.size() > 1) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            qd2Var2.w3(messageObject, j5, z6, false, false, false);
                            cb7 cb7Var2 = kb7Var.e0;
                            if (z5) {
                                wb9Var3 = null;
                            } else {
                                wb9Var3 = wb9Var4;
                            }
                            cb7Var2.setSelectedReactionAnimated(wb9Var3);
                            if (kb7Var.e0.getReactionsWindow() != null && kb7Var.e0.getReactionsWindow().m != null) {
                                d73 d73Var = kb7Var.e0.getReactionsWindow().m;
                                if (z5) {
                                    wb9Var4 = null;
                                }
                                d73Var.setSelectedReaction(wb9Var4);
                                kb7Var.e0.getReactionsWindow().a.invalidate();
                            }
                        } else {
                            j2 = j3;
                        }
                        ab7Var.c();
                        if (!z5) {
                            ab7Var.n(kb7Var.Q, 0, false, false);
                        }
                        if (z3) {
                            TLRPC.Message message2 = messageObject.k;
                            message2.effect = j2;
                            if (j2 == 0) {
                                message2.flags2 &= -5;
                            }
                        }
                        bb7 bb7Var = kb7Var.X;
                        if (bb7Var != null) {
                            bb7Var.setEffect(messageObject.k.effect);
                        }
                        kb7Var.m(messageObject.k.effect);
                    } else {
                        return;
                    }
                } else if (kb7Var.l0 != null) {
                    long j6 = wb9Var4.c;
                    if (j6 == kb7Var.I) {
                        kb7Var.I = 0L;
                        z4 = true;
                        j = 0;
                    } else {
                        kb7Var.I = j6;
                        j = j6;
                        z4 = false;
                    }
                    bb7 bb7Var2 = kb7Var.X;
                    if (bb7Var2 != null) {
                        bb7Var2.setEffect(j);
                    }
                    kb7Var.m(kb7Var.I);
                    if (!z3) {
                        if (kb7Var.I == 0) {
                            Z0 = null;
                        } else {
                            Z0 = qh7.s1(i).Z0(kb7Var.I);
                        }
                        hm hmVar = kb7Var.J;
                        if (hmVar != null) {
                            if (kb7Var.I != 0 && Z0 != null) {
                                hmVar.g(yx3.g(Z0.emoticon), true);
                            } else {
                                hmVar.g(null, true);
                            }
                        }
                        cb7 cb7Var3 = kb7Var.e0;
                        if (z4) {
                            wb9Var2 = null;
                        } else {
                            wb9Var2 = wb9Var4;
                        }
                        cb7Var3.setSelectedReactionAnimated(wb9Var2);
                        if (kb7Var.e0.getReactionsWindow() != null && kb7Var.e0.getReactionsWindow().m != null) {
                            d73 d73Var2 = kb7Var.e0.getReactionsWindow().m;
                            if (z4) {
                                wb9Var4 = null;
                            }
                            d73Var2.setSelectedReaction(wb9Var4);
                            kb7Var.e0.getReactionsWindow().a.invalidate();
                        }
                    }
                    ab7Var.c();
                    if (!z4) {
                        TLRPC.TL_message tL_message = new TLRPC.TL_message();
                        long j7 = kb7Var.I;
                        tL_message.effect = j7;
                        if (j7 != 0) {
                            tL_message.flags2 |= 4;
                        }
                        kb7Var.a0.d(null, 0, null, new k97(i, tL_message, false, false), 0, false, false, 0.0f, 0.0f, true);
                    }
                }
                if (z3 && (eVar = this.a) != null) {
                    new h41(kb7Var.G, kb7Var.b).Q(2131624214, 36, ul.P2(fg6.M0(2131754238, null), -1, 2, new fx1(eVar, (byte) 3), null)).j();
                }
                kb7Var.H.invalidate();
            }
        }
    }

    @Override
    public final boolean r() {
        return true;
    }

    @Override
    public final boolean s() {
        return false;
    }

    @Override
    public final void z() {
    }

    @Override
    public final void v(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
