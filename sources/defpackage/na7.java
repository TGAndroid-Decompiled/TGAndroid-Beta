package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class na7 implements r99 {
    public final e a;
    public final ua7 b;

    public na7(ua7 ua7Var, e eVar) {
        this.b = ua7Var;
        this.a = eVar;
    }

    @Override
    public final void k(View view, ga9 ga9Var, boolean z, boolean z2) {
        boolean z3;
        long j;
        boolean z4;
        TLRPC.TL_availableEffect Z0;
        ga9 ga9Var2;
        e eVar;
        boolean z5;
        long j2;
        boolean z6;
        ga9 ga9Var3;
        ga9 ga9Var4 = ga9Var;
        if (ga9Var4 != null) {
            ua7 ua7Var = this.b;
            ma7 ma7Var = ua7Var.e0;
            ka7 ka7Var = ua7Var.a0;
            int i = ua7Var.c;
            if (ma7Var != null) {
                if (!ygc.h(i).p() && ga9Var4.d) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                md2 md2Var = ua7Var.Q;
                if (md2Var != null) {
                    u87 messageObject = md2Var.getMessageObject();
                    if (messageObject != null) {
                        TLRPC.Message message = messageObject.k;
                        long j3 = message.effect;
                        long j4 = ga9Var4.c;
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
                            md2 md2Var2 = ua7Var.Q;
                            j2 = j3;
                            p87 j5 = ua7Var.j(messageObject);
                            if (ua7Var.N.size() > 1) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            md2Var2.z3(messageObject, j5, z6, false, false, false);
                            ma7 ma7Var2 = ua7Var.e0;
                            if (z5) {
                                ga9Var3 = null;
                            } else {
                                ga9Var3 = ga9Var4;
                            }
                            ma7Var2.setSelectedReactionAnimated(ga9Var3);
                            if (ua7Var.e0.getReactionsWindow() != null && ua7Var.e0.getReactionsWindow().m != null) {
                                a73 a73Var = ua7Var.e0.getReactionsWindow().m;
                                if (z5) {
                                    ga9Var4 = null;
                                }
                                a73Var.setSelectedReaction(ga9Var4);
                                ua7Var.e0.getReactionsWindow().a.invalidate();
                            }
                        } else {
                            j2 = j3;
                        }
                        ka7Var.c();
                        if (!z5) {
                            ka7Var.n(ua7Var.Q, 0, false, false);
                        }
                        if (z3) {
                            TLRPC.Message message2 = messageObject.k;
                            message2.effect = j2;
                            if (j2 == 0) {
                                message2.flags2 &= -5;
                            }
                        }
                        la7 la7Var = ua7Var.X;
                        if (la7Var != null) {
                            la7Var.setEffect(messageObject.k.effect);
                        }
                        ua7Var.m(messageObject.k.effect);
                    } else {
                        return;
                    }
                } else if (ua7Var.l0 != null) {
                    long j6 = ga9Var4.c;
                    if (j6 == ua7Var.I) {
                        ua7Var.I = 0L;
                        z4 = true;
                        j = 0;
                    } else {
                        ua7Var.I = j6;
                        j = j6;
                        z4 = false;
                    }
                    la7 la7Var2 = ua7Var.X;
                    if (la7Var2 != null) {
                        la7Var2.setEffect(j);
                    }
                    ua7Var.m(ua7Var.I);
                    if (!z3) {
                        if (ua7Var.I == 0) {
                            Z0 = null;
                        } else {
                            Z0 = ah7.s1(i).Z0(ua7Var.I);
                        }
                        cm cmVar = ua7Var.J;
                        if (cmVar != null) {
                            if (ua7Var.I != 0 && Z0 != null) {
                                cmVar.g(tx3.g(Z0.emoticon), true);
                            } else {
                                cmVar.g(null, true);
                            }
                        }
                        ma7 ma7Var3 = ua7Var.e0;
                        if (z4) {
                            ga9Var2 = null;
                        } else {
                            ga9Var2 = ga9Var4;
                        }
                        ma7Var3.setSelectedReactionAnimated(ga9Var2);
                        if (ua7Var.e0.getReactionsWindow() != null && ua7Var.e0.getReactionsWindow().m != null) {
                            a73 a73Var2 = ua7Var.e0.getReactionsWindow().m;
                            if (z4) {
                                ga9Var4 = null;
                            }
                            a73Var2.setSelectedReaction(ga9Var4);
                            ua7Var.e0.getReactionsWindow().a.invalidate();
                        }
                    }
                    ka7Var.c();
                    if (!z4) {
                        TLRPC.TL_message tL_message = new TLRPC.TL_message();
                        long j7 = ua7Var.I;
                        tL_message.effect = j7;
                        if (j7 != 0) {
                            tL_message.flags2 |= 4;
                        }
                        ua7Var.a0.d(null, 0, null, new u87(i, tL_message, false, false), 0, false, false, 0.0f, 0.0f, true);
                    }
                }
                if (z3 && (eVar = this.a) != null) {
                    new c41(ua7Var.G, ua7Var.b).Q(2131624213, 36, pl.P2(qf6.M0(2131754238, null), -1, 2, new bx1(eVar, (byte) 3), null)).j();
                }
                ua7Var.H.invalidate();
            }
        }
    }

    @Override
    public final boolean l() {
        return true;
    }

    @Override
    public final boolean m() {
        return false;
    }

    @Override
    public final boolean u() {
        return false;
    }

    @Override
    public final void r() {
    }

    @Override
    public final void p(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
