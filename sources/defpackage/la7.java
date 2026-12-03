package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class la7 implements p99 {
    public final e a;
    public final sa7 b;

    public la7(sa7 sa7Var, e eVar) {
        this.b = sa7Var;
        this.a = eVar;
    }

    @Override
    public final void k(View view, ea9 ea9Var, boolean z, boolean z2) {
        boolean z3;
        long j;
        boolean z4;
        TLRPC.TL_availableEffect Z0;
        ea9 ea9Var2;
        e eVar;
        boolean z5;
        long j2;
        boolean z6;
        ea9 ea9Var3;
        ea9 ea9Var4 = ea9Var;
        if (ea9Var4 != null) {
            sa7 sa7Var = this.b;
            ka7 ka7Var = sa7Var.e0;
            ia7 ia7Var = sa7Var.a0;
            int i = sa7Var.c;
            if (ka7Var != null) {
                if (!xgc.h(i).p() && ea9Var4.d) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                ld2 ld2Var = sa7Var.Q;
                if (ld2Var != null) {
                    s87 messageObject = ld2Var.getMessageObject();
                    if (messageObject != null) {
                        TLRPC.Message message = messageObject.k;
                        long j3 = message.effect;
                        long j4 = ea9Var4.c;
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
                            ld2 ld2Var2 = sa7Var.Q;
                            j2 = j3;
                            n87 j5 = sa7Var.j(messageObject);
                            if (sa7Var.N.size() > 1) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            ld2Var2.z3(messageObject, j5, z6, false, false, false);
                            ka7 ka7Var2 = sa7Var.e0;
                            if (z5) {
                                ea9Var3 = null;
                            } else {
                                ea9Var3 = ea9Var4;
                            }
                            ka7Var2.setSelectedReactionAnimated(ea9Var3);
                            if (sa7Var.e0.getReactionsWindow() != null && sa7Var.e0.getReactionsWindow().m != null) {
                                z63 z63Var = sa7Var.e0.getReactionsWindow().m;
                                if (z5) {
                                    ea9Var4 = null;
                                }
                                z63Var.setSelectedReaction(ea9Var4);
                                sa7Var.e0.getReactionsWindow().a.invalidate();
                            }
                        } else {
                            j2 = j3;
                        }
                        ia7Var.c();
                        if (!z5) {
                            ia7Var.n(sa7Var.Q, 0, false, false);
                        }
                        if (z3) {
                            TLRPC.Message message2 = messageObject.k;
                            message2.effect = j2;
                            if (j2 == 0) {
                                message2.flags2 &= -5;
                            }
                        }
                        ja7 ja7Var = sa7Var.X;
                        if (ja7Var != null) {
                            ja7Var.setEffect(messageObject.k.effect);
                        }
                        sa7Var.m(messageObject.k.effect);
                    } else {
                        return;
                    }
                } else if (sa7Var.l0 != null) {
                    long j6 = ea9Var4.c;
                    if (j6 == sa7Var.I) {
                        sa7Var.I = 0L;
                        z4 = true;
                        j = 0;
                    } else {
                        sa7Var.I = j6;
                        j = j6;
                        z4 = false;
                    }
                    ja7 ja7Var2 = sa7Var.X;
                    if (ja7Var2 != null) {
                        ja7Var2.setEffect(j);
                    }
                    sa7Var.m(sa7Var.I);
                    if (!z3) {
                        if (sa7Var.I == 0) {
                            Z0 = null;
                        } else {
                            Z0 = yg7.s1(i).Z0(sa7Var.I);
                        }
                        bm bmVar = sa7Var.J;
                        if (bmVar != null) {
                            if (sa7Var.I != 0 && Z0 != null) {
                                bmVar.g(sx3.g(Z0.emoticon), true);
                            } else {
                                bmVar.g(null, true);
                            }
                        }
                        ka7 ka7Var3 = sa7Var.e0;
                        if (z4) {
                            ea9Var2 = null;
                        } else {
                            ea9Var2 = ea9Var4;
                        }
                        ka7Var3.setSelectedReactionAnimated(ea9Var2);
                        if (sa7Var.e0.getReactionsWindow() != null && sa7Var.e0.getReactionsWindow().m != null) {
                            z63 z63Var2 = sa7Var.e0.getReactionsWindow().m;
                            if (z4) {
                                ea9Var4 = null;
                            }
                            z63Var2.setSelectedReaction(ea9Var4);
                            sa7Var.e0.getReactionsWindow().a.invalidate();
                        }
                    }
                    ia7Var.c();
                    if (!z4) {
                        TLRPC.TL_message tL_message = new TLRPC.TL_message();
                        long j7 = sa7Var.I;
                        tL_message.effect = j7;
                        if (j7 != 0) {
                            tL_message.flags2 |= 4;
                        }
                        sa7Var.a0.d(null, 0, null, new s87(i, tL_message, false, false), 0, false, false, 0.0f, 0.0f, true);
                    }
                }
                if (z3 && (eVar = this.a) != null) {
                    new b41(sa7Var.G, sa7Var.b).Q(2131624213, 36, ol.O2(of6.M0(2131754238, null), -1, 2, new ax1(eVar, (byte) 3), null)).j();
                }
                sa7Var.H.invalidate();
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
