package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ic7 implements mc9 {
    public final e a;
    public final pc7 b;

    public ic7(pc7 pc7Var, e eVar) {
        this.b = pc7Var;
        this.a = eVar;
    }

    @Override
    public final void m(View view, bd9 bd9Var, boolean z, boolean z2) {
        boolean z3;
        long j;
        boolean z4;
        TLRPC.TL_availableEffect Z0;
        bd9 bd9Var2;
        e eVar;
        boolean z5;
        long j2;
        boolean z6;
        bd9 bd9Var3;
        bd9 bd9Var4 = bd9Var;
        if (bd9Var4 != null) {
            pc7 pc7Var = this.b;
            hc7 hc7Var = pc7Var.e0;
            fc7 fc7Var = pc7Var.a0;
            int i = pc7Var.c;
            if (hc7Var != null) {
                if (!njc.h(i).p() && bd9Var4.d) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                vd2 vd2Var = pc7Var.Q;
                if (vd2Var != null) {
                    pa7 messageObject = vd2Var.getMessageObject();
                    if (messageObject != null) {
                        TLRPC.Message message = messageObject.k;
                        long j3 = message.effect;
                        long j4 = bd9Var4.c;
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
                            vd2 vd2Var2 = pc7Var.Q;
                            j2 = j3;
                            ka7 j5 = pc7Var.j(messageObject);
                            if (pc7Var.N.size() > 1) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            vd2Var2.w3(messageObject, j5, z6, false, false, false);
                            hc7 hc7Var2 = pc7Var.e0;
                            if (z5) {
                                bd9Var3 = null;
                            } else {
                                bd9Var3 = bd9Var4;
                            }
                            hc7Var2.setSelectedReactionAnimated(bd9Var3);
                            if (pc7Var.e0.getReactionsWindow() != null && pc7Var.e0.getReactionsWindow().m != null) {
                                j73 j73Var = pc7Var.e0.getReactionsWindow().m;
                                if (z5) {
                                    bd9Var4 = null;
                                }
                                j73Var.setSelectedReaction(bd9Var4);
                                pc7Var.e0.getReactionsWindow().a.invalidate();
                            }
                        } else {
                            j2 = j3;
                        }
                        fc7Var.c();
                        if (!z5) {
                            fc7Var.n(pc7Var.Q, 0, false, false);
                        }
                        if (z3) {
                            TLRPC.Message message2 = messageObject.k;
                            message2.effect = j2;
                            if (j2 == 0) {
                                message2.flags2 &= -5;
                            }
                        }
                        gc7 gc7Var = pc7Var.X;
                        if (gc7Var != null) {
                            gc7Var.setEffect(messageObject.k.effect);
                        }
                        pc7Var.m(messageObject.k.effect);
                    } else {
                        return;
                    }
                } else if (pc7Var.l0 != null) {
                    long j6 = bd9Var4.c;
                    if (j6 == pc7Var.I) {
                        pc7Var.I = 0L;
                        z4 = true;
                        j = 0;
                    } else {
                        pc7Var.I = j6;
                        j = j6;
                        z4 = false;
                    }
                    gc7 gc7Var2 = pc7Var.X;
                    if (gc7Var2 != null) {
                        gc7Var2.setEffect(j);
                    }
                    pc7Var.m(pc7Var.I);
                    if (!z3) {
                        if (pc7Var.I == 0) {
                            Z0 = null;
                        } else {
                            Z0 = xi7.s1(i).Z0(pc7Var.I);
                        }
                        om omVar = pc7Var.J;
                        if (omVar != null) {
                            if (pc7Var.I != 0 && Z0 != null) {
                                omVar.g(dy3.g(Z0.emoticon), true);
                            } else {
                                omVar.g(null, true);
                            }
                        }
                        hc7 hc7Var3 = pc7Var.e0;
                        if (z4) {
                            bd9Var2 = null;
                        } else {
                            bd9Var2 = bd9Var4;
                        }
                        hc7Var3.setSelectedReactionAnimated(bd9Var2);
                        if (pc7Var.e0.getReactionsWindow() != null && pc7Var.e0.getReactionsWindow().m != null) {
                            j73 j73Var2 = pc7Var.e0.getReactionsWindow().m;
                            if (z4) {
                                bd9Var4 = null;
                            }
                            j73Var2.setSelectedReaction(bd9Var4);
                            pc7Var.e0.getReactionsWindow().a.invalidate();
                        }
                    }
                    fc7Var.c();
                    if (!z4) {
                        TLRPC.TL_message tL_message = new TLRPC.TL_message();
                        long j7 = pc7Var.I;
                        tL_message.effect = j7;
                        if (j7 != 0) {
                            tL_message.flags2 |= 4;
                        }
                        pc7Var.a0.d(null, 0, null, new pa7(i, tL_message, false, false), 0, false, false, 0.0f, 0.0f, true);
                    }
                }
                if (z3 && (eVar = this.a) != null) {
                    new m41(pc7Var.G, pc7Var.b).Q(2131624214, 36, bm.Q2(kh6.M0(2131754238, null), -1, 2, new jx1(eVar, (byte) 3), null)).j();
                }
                pc7Var.H.invalidate();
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
    public final boolean t() {
        return false;
    }

    @Override
    public final void s() {
    }

    @Override
    public final void r(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
