package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class td7 implements me9 {
    public final e a;
    public final be7 b;

    public td7(be7 be7Var, e eVar) {
        this.b = be7Var;
        this.a = eVar;
    }

    @Override
    public final void B(View view, af9 af9Var, boolean z, boolean z2) {
        boolean z3;
        byte b;
        long j;
        boolean z4;
        ksb b1;
        af9 af9Var2;
        e eVar;
        boolean z5;
        boolean z6;
        af9 af9Var3;
        af9 af9Var4 = af9Var;
        if (af9Var4 != null) {
            be7 be7Var = this.b;
            sd7 sd7Var = be7Var.h0;
            qd7 qd7Var = be7Var.d0;
            int i = be7Var.c;
            if (sd7Var != null) {
                if (!t9f.h(i).p() && af9Var4.d) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                pd2 pd2Var = be7Var.T;
                if (pd2Var != null) {
                    dc7 messageObject = pd2Var.getMessageObject();
                    if (messageObject != null) {
                        TLRPC.Message message = messageObject.k;
                        long j2 = message.effect;
                        long j3 = af9Var4.c;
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
                            pd2 pd2Var2 = be7Var.T;
                            xb7 j4 = be7Var.j(messageObject);
                            if (be7Var.Q.size() > 1) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            pd2Var2.O3(messageObject, j4, z6, false, false);
                            sd7 sd7Var2 = be7Var.h0;
                            if (z5) {
                                af9Var3 = null;
                            } else {
                                af9Var3 = af9Var4;
                            }
                            sd7Var2.setSelectedReactionAnimated(af9Var3);
                            if (be7Var.h0.getReactionsWindow() != null && be7Var.h0.getReactionsWindow().m != null) {
                                y63 y63Var = be7Var.h0.getReactionsWindow().m;
                                if (z5) {
                                    af9Var4 = null;
                                }
                                y63Var.setSelectedReaction(af9Var4);
                                be7Var.h0.getReactionsWindow().a.invalidate();
                            }
                        }
                        qd7Var.c();
                        if (!z5) {
                            qd7Var.n(be7Var.T, 0, false, false);
                        }
                        if (z3) {
                            TLRPC.Message message2 = messageObject.k;
                            message2.effect = j2;
                            if (j2 == 0) {
                                message2.flags2 &= -5;
                            }
                        }
                        rd7 rd7Var = be7Var.a0;
                        if (rd7Var != null) {
                            rd7Var.setEffect(messageObject.k.effect);
                        }
                        be7Var.m(messageObject.k.effect);
                    } else {
                        return;
                    }
                } else {
                    b = 4;
                    if (be7Var.o0 != null) {
                        long j5 = af9Var4.c;
                        if (j5 == be7Var.L) {
                            be7Var.L = 0L;
                            z4 = true;
                            j = 0;
                        } else {
                            be7Var.L = j5;
                            j = j5;
                            z4 = false;
                        }
                        rd7 rd7Var2 = be7Var.a0;
                        if (rd7Var2 != null) {
                            rd7Var2.setEffect(j);
                        }
                        be7Var.m(be7Var.L);
                        if (!z3) {
                            if (be7Var.L == 0) {
                                b1 = null;
                            } else {
                                b1 = mk7.w1(i).b1(be7Var.L);
                            }
                            an anVar = be7Var.M;
                            if (anVar != null) {
                                if (be7Var.L != 0 && b1 != null) {
                                    anVar.g(oz3.g(b1.emoticon), true);
                                } else {
                                    anVar.g(null, true);
                                }
                            }
                            sd7 sd7Var3 = be7Var.h0;
                            if (z4) {
                                af9Var2 = null;
                            } else {
                                af9Var2 = af9Var4;
                            }
                            sd7Var3.setSelectedReactionAnimated(af9Var2);
                            if (be7Var.h0.getReactionsWindow() != null && be7Var.h0.getReactionsWindow().m != null) {
                                y63 y63Var2 = be7Var.h0.getReactionsWindow().m;
                                if (z4) {
                                    af9Var4 = null;
                                }
                                y63Var2.setSelectedReaction(af9Var4);
                                be7Var.h0.getReactionsWindow().a.invalidate();
                            }
                        }
                        qd7Var.c();
                        if (!z4) {
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            long j6 = be7Var.L;
                            tL_message.effect = j6;
                            if (j6 != 0) {
                                tL_message.flags2 |= 4;
                            }
                            be7Var.d0.d(null, 0, null, new dc7(i, tL_message, false, false), 0, false, false, 0.0f, 0.0f, true);
                        }
                    }
                }
                if (z3 && (eVar = this.a) != null) {
                    new v41(be7Var.J, be7Var.b).Q(2131624228, 36, nm.S2(fj6.M0(2131754206, null), -1, 2, new xh0(eVar, b), null)).j();
                }
                be7Var.K.invalidate();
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
    public final void a0(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
