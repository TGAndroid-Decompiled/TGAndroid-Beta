package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class vc7 implements jd9 {
    public final e a;
    public final cd7 b;

    public vc7(cd7 cd7Var, e eVar) {
        this.b = cd7Var;
        this.a = eVar;
    }

    @Override
    public final void m(View view, yd9 yd9Var, boolean z, boolean z2) {
        boolean z3;
        byte b;
        long j;
        boolean z4;
        TLRPC.TL_availableEffect Z0;
        yd9 yd9Var2;
        e eVar;
        boolean z5;
        boolean z6;
        yd9 yd9Var3;
        yd9 yd9Var4 = yd9Var;
        if (yd9Var4 != null) {
            cd7 cd7Var = this.b;
            uc7 uc7Var = cd7Var.e0;
            sc7 sc7Var = cd7Var.a0;
            int i = cd7Var.c;
            if (uc7Var != null) {
                if (!glc.h(i).p() && yd9Var4.d) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                yd2 yd2Var = cd7Var.Q;
                if (yd2Var != null) {
                    bb7 messageObject = yd2Var.getMessageObject();
                    if (messageObject != null) {
                        TLRPC.Message message = messageObject.k;
                        long j2 = message.effect;
                        long j3 = yd9Var4.c;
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
                            yd2 yd2Var2 = cd7Var.Q;
                            wa7 j4 = cd7Var.j(messageObject);
                            if (cd7Var.N.size() > 1) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            yd2Var2.B3(messageObject, j4, z6, false, false, false);
                            uc7 uc7Var2 = cd7Var.e0;
                            if (z5) {
                                yd9Var3 = null;
                            } else {
                                yd9Var3 = yd9Var4;
                            }
                            uc7Var2.setSelectedReactionAnimated(yd9Var3);
                            if (cd7Var.e0.getReactionsWindow() != null && cd7Var.e0.getReactionsWindow().m != null) {
                                v73 v73Var = cd7Var.e0.getReactionsWindow().m;
                                if (z5) {
                                    yd9Var4 = null;
                                }
                                v73Var.setSelectedReaction(yd9Var4);
                                cd7Var.e0.getReactionsWindow().a.invalidate();
                            }
                        }
                        sc7Var.c();
                        if (!z5) {
                            sc7Var.n(cd7Var.Q, 0, false, false);
                        }
                        if (z3) {
                            TLRPC.Message message2 = messageObject.k;
                            message2.effect = j2;
                            if (j2 == 0) {
                                message2.flags2 &= -5;
                            }
                        }
                        tc7 tc7Var = cd7Var.X;
                        if (tc7Var != null) {
                            tc7Var.setEffect(messageObject.k.effect);
                        }
                        cd7Var.m(messageObject.k.effect);
                    } else {
                        return;
                    }
                } else {
                    b = 4;
                    if (cd7Var.l0 != null) {
                        long j5 = yd9Var4.c;
                        if (j5 == cd7Var.I) {
                            cd7Var.I = 0L;
                            z4 = true;
                            j = 0;
                        } else {
                            cd7Var.I = j5;
                            j = j5;
                            z4 = false;
                        }
                        tc7 tc7Var2 = cd7Var.X;
                        if (tc7Var2 != null) {
                            tc7Var2.setEffect(j);
                        }
                        cd7Var.m(cd7Var.I);
                        if (!z3) {
                            if (cd7Var.I == 0) {
                                Z0 = null;
                            } else {
                                Z0 = mj7.s1(i).Z0(cd7Var.I);
                            }
                            om omVar = cd7Var.J;
                            if (omVar != null) {
                                if (cd7Var.I != 0 && Z0 != null) {
                                    omVar.g(ry3.g(Z0.emoticon), true);
                                } else {
                                    omVar.g(null, true);
                                }
                            }
                            uc7 uc7Var3 = cd7Var.e0;
                            if (z4) {
                                yd9Var2 = null;
                            } else {
                                yd9Var2 = yd9Var4;
                            }
                            uc7Var3.setSelectedReactionAnimated(yd9Var2);
                            if (cd7Var.e0.getReactionsWindow() != null && cd7Var.e0.getReactionsWindow().m != null) {
                                v73 v73Var2 = cd7Var.e0.getReactionsWindow().m;
                                if (z4) {
                                    yd9Var4 = null;
                                }
                                v73Var2.setSelectedReaction(yd9Var4);
                                cd7Var.e0.getReactionsWindow().a.invalidate();
                            }
                        }
                        sc7Var.c();
                        if (!z4) {
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            long j6 = cd7Var.I;
                            tL_message.effect = j6;
                            if (j6 != 0) {
                                tL_message.flags2 |= 4;
                            }
                            cd7Var.a0.d(null, 0, null, new bb7(i, tL_message, false, false), 0, false, false, 0.0f, 0.0f, true);
                        }
                    }
                }
                if (z3 && (eVar = this.a) != null) {
                    new m41(cd7Var.G, cd7Var.b).Q(2131624214, 36, bm.Q2(ii6.M0(2131754238, null), -1, 2, new hh0(eVar, b), null)).j();
                }
                cd7Var.H.invalidate();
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
