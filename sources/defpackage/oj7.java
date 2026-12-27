package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class oj7 implements ul9 {
    public final e a;
    public final vj7 b;

    public oj7(vj7 vj7Var, e eVar) {
        this.b = vj7Var;
        this.a = eVar;
    }

    @Override
    public final boolean F0() {
        return false;
    }

    @Override
    public final boolean S() {
        return false;
    }

    @Override
    public final void o(View view, jm9 jm9Var, boolean z, boolean z2) {
        boolean z3;
        byte b;
        long j;
        boolean z4;
        TLRPC.TL_availableEffect b1;
        jm9 jm9Var2;
        e eVar;
        boolean z5;
        boolean z6;
        jm9 jm9Var3;
        jm9 jm9Var4 = jm9Var;
        if (jm9Var4 != null) {
            vj7 vj7Var = this.b;
            nj7 nj7Var = vj7Var.h0;
            lj7 lj7Var = vj7Var.d0;
            int i = vj7Var.c;
            if (nj7Var != null) {
                if (!mfe.h(i).p() && jm9Var4.d) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                wf2 wf2Var = vj7Var.T;
                if (wf2Var != null) {
                    vh7 messageObject = wf2Var.getMessageObject();
                    if (messageObject != null) {
                        TLRPC.Message message = messageObject.k;
                        long j2 = message.effect;
                        long j3 = jm9Var4.c;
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
                            wf2 wf2Var2 = vj7Var.T;
                            qh7 j4 = vj7Var.j(messageObject);
                            if (vj7Var.Q.size() > 1) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            wf2Var2.M3(messageObject, j4, z6, false, false);
                            nj7 nj7Var2 = vj7Var.h0;
                            if (z5) {
                                jm9Var3 = null;
                            } else {
                                jm9Var3 = jm9Var4;
                            }
                            nj7Var2.setSelectedReactionAnimated(jm9Var3);
                            if (vj7Var.h0.getReactionsWindow() != null && vj7Var.h0.getReactionsWindow().m != null) {
                                t93 t93Var = vj7Var.h0.getReactionsWindow().m;
                                if (z5) {
                                    jm9Var4 = null;
                                }
                                t93Var.setSelectedReaction(jm9Var4);
                                vj7Var.h0.getReactionsWindow().a.invalidate();
                            }
                        }
                        lj7Var.c();
                        if (!z5) {
                            lj7Var.n(vj7Var.T, 0, false, false);
                        }
                        if (z3) {
                            TLRPC.Message message2 = messageObject.k;
                            message2.effect = j2;
                            if (j2 == 0) {
                                message2.flags2 &= -5;
                            }
                        }
                        mj7 mj7Var = vj7Var.a0;
                        if (mj7Var != null) {
                            mj7Var.setEffect(messageObject.k.effect);
                        }
                        vj7Var.m(messageObject.k.effect);
                    } else {
                        return;
                    }
                } else {
                    b = 4;
                    if (vj7Var.o0 != null) {
                        long j5 = jm9Var4.c;
                        if (j5 == vj7Var.L) {
                            vj7Var.L = 0L;
                            z4 = true;
                            j = 0;
                        } else {
                            vj7Var.L = j5;
                            j = j5;
                            z4 = false;
                        }
                        mj7 mj7Var2 = vj7Var.a0;
                        if (mj7Var2 != null) {
                            mj7Var2.setEffect(j);
                        }
                        vj7Var.m(vj7Var.L);
                        if (!z3) {
                            if (vj7Var.L == 0) {
                                b1 = null;
                            } else {
                                b1 = kq7.w1(i).b1(vj7Var.L);
                            }
                            nn nnVar = vj7Var.M;
                            if (nnVar != null) {
                                if (vj7Var.L != 0 && b1 != null) {
                                    nnVar.g(p24.g(b1.emoticon), true);
                                } else {
                                    nnVar.g(null, true);
                                }
                            }
                            nj7 nj7Var3 = vj7Var.h0;
                            if (z4) {
                                jm9Var2 = null;
                            } else {
                                jm9Var2 = jm9Var4;
                            }
                            nj7Var3.setSelectedReactionAnimated(jm9Var2);
                            if (vj7Var.h0.getReactionsWindow() != null && vj7Var.h0.getReactionsWindow().m != null) {
                                t93 t93Var2 = vj7Var.h0.getReactionsWindow().m;
                                if (z4) {
                                    jm9Var4 = null;
                                }
                                t93Var2.setSelectedReaction(jm9Var4);
                                vj7Var.h0.getReactionsWindow().a.invalidate();
                            }
                        }
                        lj7Var.c();
                        if (!z4) {
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            long j6 = vj7Var.L;
                            tL_message.effect = j6;
                            if (j6 != 0) {
                                tL_message.flags2 |= 4;
                            }
                            vj7Var.d0.d(null, 0, null, new vh7(i, tL_message, false, false), 0, false, false, 0.0f, 0.0f, true);
                        }
                    }
                }
                if (z3 && (eVar = this.a) != null) {
                    new x51(vj7Var.J, vj7Var.b).Q(2131624228, 36, an.S2(qo6.M0(2131754206, null), -1, 2, new qi0(eVar, b), null)).j();
                }
                vj7Var.K.invalidate();
            }
        }
    }

    @Override
    public final boolean v() {
        return true;
    }

    @Override
    public final void x0() {
    }

    @Override
    public final void s0(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
