package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class rc7 implements fd9 {
    public final e a;
    public final yc7 b;

    public rc7(yc7 yc7Var, e eVar) {
        this.b = yc7Var;
        this.a = eVar;
    }

    @Override
    public final void m(View view, ud9 ud9Var, boolean z, boolean z2) {
        boolean z3;
        byte b;
        long j;
        boolean z4;
        TLRPC.TL_availableEffect Z0;
        ud9 ud9Var2;
        e eVar;
        boolean z5;
        boolean z6;
        ud9 ud9Var3;
        ud9 ud9Var4 = ud9Var;
        if (ud9Var4 != null) {
            yc7 yc7Var = this.b;
            qc7 qc7Var = yc7Var.e0;
            oc7 oc7Var = yc7Var.a0;
            int i = yc7Var.c;
            if (qc7Var != null) {
                if (!wkc.h(i).p() && ud9Var4.d) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                yd2 yd2Var = yc7Var.Q;
                if (yd2Var != null) {
                    xa7 messageObject = yd2Var.getMessageObject();
                    if (messageObject != null) {
                        TLRPC.Message message = messageObject.k;
                        long j2 = message.effect;
                        long j3 = ud9Var4.c;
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
                            yd2 yd2Var2 = yc7Var.Q;
                            sa7 j4 = yc7Var.j(messageObject);
                            if (yc7Var.N.size() > 1) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            yd2Var2.A3(messageObject, j4, z6, false, false, false);
                            qc7 qc7Var2 = yc7Var.e0;
                            if (z5) {
                                ud9Var3 = null;
                            } else {
                                ud9Var3 = ud9Var4;
                            }
                            qc7Var2.setSelectedReactionAnimated(ud9Var3);
                            if (yc7Var.e0.getReactionsWindow() != null && yc7Var.e0.getReactionsWindow().m != null) {
                                v73 v73Var = yc7Var.e0.getReactionsWindow().m;
                                if (z5) {
                                    ud9Var4 = null;
                                }
                                v73Var.setSelectedReaction(ud9Var4);
                                yc7Var.e0.getReactionsWindow().a.invalidate();
                            }
                        }
                        oc7Var.c();
                        if (!z5) {
                            oc7Var.n(yc7Var.Q, 0, false, false);
                        }
                        if (z3) {
                            TLRPC.Message message2 = messageObject.k;
                            message2.effect = j2;
                            if (j2 == 0) {
                                message2.flags2 &= -5;
                            }
                        }
                        pc7 pc7Var = yc7Var.X;
                        if (pc7Var != null) {
                            pc7Var.setEffect(messageObject.k.effect);
                        }
                        yc7Var.m(messageObject.k.effect);
                    } else {
                        return;
                    }
                } else {
                    b = 4;
                    if (yc7Var.l0 != null) {
                        long j5 = ud9Var4.c;
                        if (j5 == yc7Var.I) {
                            yc7Var.I = 0L;
                            z4 = true;
                            j = 0;
                        } else {
                            yc7Var.I = j5;
                            j = j5;
                            z4 = false;
                        }
                        pc7 pc7Var2 = yc7Var.X;
                        if (pc7Var2 != null) {
                            pc7Var2.setEffect(j);
                        }
                        yc7Var.m(yc7Var.I);
                        if (!z3) {
                            if (yc7Var.I == 0) {
                                Z0 = null;
                            } else {
                                Z0 = ij7.s1(i).Z0(yc7Var.I);
                            }
                            om omVar = yc7Var.J;
                            if (omVar != null) {
                                if (yc7Var.I != 0 && Z0 != null) {
                                    omVar.g(oy3.g(Z0.emoticon), true);
                                } else {
                                    omVar.g(null, true);
                                }
                            }
                            qc7 qc7Var3 = yc7Var.e0;
                            if (z4) {
                                ud9Var2 = null;
                            } else {
                                ud9Var2 = ud9Var4;
                            }
                            qc7Var3.setSelectedReactionAnimated(ud9Var2);
                            if (yc7Var.e0.getReactionsWindow() != null && yc7Var.e0.getReactionsWindow().m != null) {
                                v73 v73Var2 = yc7Var.e0.getReactionsWindow().m;
                                if (z4) {
                                    ud9Var4 = null;
                                }
                                v73Var2.setSelectedReaction(ud9Var4);
                                yc7Var.e0.getReactionsWindow().a.invalidate();
                            }
                        }
                        oc7Var.c();
                        if (!z4) {
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            long j6 = yc7Var.I;
                            tL_message.effect = j6;
                            if (j6 != 0) {
                                tL_message.flags2 |= 4;
                            }
                            yc7Var.a0.d(null, 0, null, new xa7(i, tL_message, false, false), 0, false, false, 0.0f, 0.0f, true);
                        }
                    }
                }
                if (z3 && (eVar = this.a) != null) {
                    new m41(yc7Var.G, yc7Var.b).Q(2131624214, 36, bm.Q2(fi6.M0(2131754238, null), -1, 2, new hh0(eVar, b), null)).j();
                }
                yc7Var.H.invalidate();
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
    public final boolean x() {
        return false;
    }

    @Override
    public final void v() {
    }

    @Override
    public final void t(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
