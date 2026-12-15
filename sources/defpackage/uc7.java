package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class uc7 implements id9 {
    public final e a;
    public final bd7 b;

    public uc7(bd7 bd7Var, e eVar) {
        this.b = bd7Var;
        this.a = eVar;
    }

    @Override
    public final void m(View view, xd9 xd9Var, boolean z, boolean z2) {
        boolean z3;
        byte b;
        long j;
        boolean z4;
        TLRPC.TL_availableEffect Z0;
        xd9 xd9Var2;
        e eVar;
        boolean z5;
        boolean z6;
        xd9 xd9Var3;
        xd9 xd9Var4 = xd9Var;
        if (xd9Var4 != null) {
            bd7 bd7Var = this.b;
            tc7 tc7Var = bd7Var.e0;
            rc7 rc7Var = bd7Var.a0;
            int i = bd7Var.c;
            if (tc7Var != null) {
                if (!dlc.h(i).p() && xd9Var4.d) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                yd2 yd2Var = bd7Var.Q;
                if (yd2Var != null) {
                    ab7 messageObject = yd2Var.getMessageObject();
                    if (messageObject != null) {
                        TLRPC.Message message = messageObject.k;
                        long j2 = message.effect;
                        long j3 = xd9Var4.c;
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
                            yd2 yd2Var2 = bd7Var.Q;
                            va7 j4 = bd7Var.j(messageObject);
                            if (bd7Var.N.size() > 1) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            yd2Var2.B3(messageObject, j4, z6, false, false, false);
                            tc7 tc7Var2 = bd7Var.e0;
                            if (z5) {
                                xd9Var3 = null;
                            } else {
                                xd9Var3 = xd9Var4;
                            }
                            tc7Var2.setSelectedReactionAnimated(xd9Var3);
                            if (bd7Var.e0.getReactionsWindow() != null && bd7Var.e0.getReactionsWindow().m != null) {
                                v73 v73Var = bd7Var.e0.getReactionsWindow().m;
                                if (z5) {
                                    xd9Var4 = null;
                                }
                                v73Var.setSelectedReaction(xd9Var4);
                                bd7Var.e0.getReactionsWindow().a.invalidate();
                            }
                        }
                        rc7Var.c();
                        if (!z5) {
                            rc7Var.n(bd7Var.Q, 0, false, false);
                        }
                        if (z3) {
                            TLRPC.Message message2 = messageObject.k;
                            message2.effect = j2;
                            if (j2 == 0) {
                                message2.flags2 &= -5;
                            }
                        }
                        sc7 sc7Var = bd7Var.X;
                        if (sc7Var != null) {
                            sc7Var.setEffect(messageObject.k.effect);
                        }
                        bd7Var.m(messageObject.k.effect);
                    } else {
                        return;
                    }
                } else {
                    b = 4;
                    if (bd7Var.l0 != null) {
                        long j5 = xd9Var4.c;
                        if (j5 == bd7Var.I) {
                            bd7Var.I = 0L;
                            z4 = true;
                            j = 0;
                        } else {
                            bd7Var.I = j5;
                            j = j5;
                            z4 = false;
                        }
                        sc7 sc7Var2 = bd7Var.X;
                        if (sc7Var2 != null) {
                            sc7Var2.setEffect(j);
                        }
                        bd7Var.m(bd7Var.I);
                        if (!z3) {
                            if (bd7Var.I == 0) {
                                Z0 = null;
                            } else {
                                Z0 = lj7.s1(i).Z0(bd7Var.I);
                            }
                            om omVar = bd7Var.J;
                            if (omVar != null) {
                                if (bd7Var.I != 0 && Z0 != null) {
                                    omVar.g(qy3.g(Z0.emoticon), true);
                                } else {
                                    omVar.g(null, true);
                                }
                            }
                            tc7 tc7Var3 = bd7Var.e0;
                            if (z4) {
                                xd9Var2 = null;
                            } else {
                                xd9Var2 = xd9Var4;
                            }
                            tc7Var3.setSelectedReactionAnimated(xd9Var2);
                            if (bd7Var.e0.getReactionsWindow() != null && bd7Var.e0.getReactionsWindow().m != null) {
                                v73 v73Var2 = bd7Var.e0.getReactionsWindow().m;
                                if (z4) {
                                    xd9Var4 = null;
                                }
                                v73Var2.setSelectedReaction(xd9Var4);
                                bd7Var.e0.getReactionsWindow().a.invalidate();
                            }
                        }
                        rc7Var.c();
                        if (!z4) {
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            long j6 = bd7Var.I;
                            tL_message.effect = j6;
                            if (j6 != 0) {
                                tL_message.flags2 |= 4;
                            }
                            bd7Var.a0.d(null, 0, null, new ab7(i, tL_message, false, false), 0, false, false, 0.0f, 0.0f, true);
                        }
                    }
                }
                if (z3 && (eVar = this.a) != null) {
                    new m41(bd7Var.G, bd7Var.b).Q(2131624214, 36, bm.Q2(hi6.M0(2131754238, null), -1, 2, new hh0(eVar, b), null)).j();
                }
                bd7Var.H.invalidate();
            }
        }
    }

    @Override
    public final boolean n() {
        return true;
    }

    @Override
    public final boolean o() {
        return false;
    }

    @Override
    public final boolean y() {
        return false;
    }

    @Override
    public final void u() {
    }

    @Override
    public final void t(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
