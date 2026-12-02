package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ma7 implements q99 {
    public final e a;
    public final ta7 b;

    public ma7(ta7 ta7Var, e eVar) {
        this.b = ta7Var;
        this.a = eVar;
    }

    @Override
    public final void k(View view, fa9 fa9Var, boolean z, boolean z2) {
        boolean z3;
        long j;
        boolean z4;
        TLRPC.TL_availableEffect Z0;
        fa9 fa9Var2;
        e eVar;
        boolean z5;
        long j2;
        boolean z6;
        fa9 fa9Var3;
        fa9 fa9Var4 = fa9Var;
        if (fa9Var4 != null) {
            ta7 ta7Var = this.b;
            la7 la7Var = ta7Var.e0;
            ja7 ja7Var = ta7Var.a0;
            int i = ta7Var.c;
            if (la7Var != null) {
                if (!ygc.h(i).p() && fa9Var4.d) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                ld2 ld2Var = ta7Var.Q;
                if (ld2Var != null) {
                    t87 messageObject = ld2Var.getMessageObject();
                    if (messageObject != null) {
                        TLRPC.Message message = messageObject.k;
                        long j3 = message.effect;
                        long j4 = fa9Var4.c;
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
                            ld2 ld2Var2 = ta7Var.Q;
                            j2 = j3;
                            o87 j5 = ta7Var.j(messageObject);
                            if (ta7Var.N.size() > 1) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            ld2Var2.z3(messageObject, j5, z6, false, false, false);
                            la7 la7Var2 = ta7Var.e0;
                            if (z5) {
                                fa9Var3 = null;
                            } else {
                                fa9Var3 = fa9Var4;
                            }
                            la7Var2.setSelectedReactionAnimated(fa9Var3);
                            if (ta7Var.e0.getReactionsWindow() != null && ta7Var.e0.getReactionsWindow().m != null) {
                                z63 z63Var = ta7Var.e0.getReactionsWindow().m;
                                if (z5) {
                                    fa9Var4 = null;
                                }
                                z63Var.setSelectedReaction(fa9Var4);
                                ta7Var.e0.getReactionsWindow().a.invalidate();
                            }
                        } else {
                            j2 = j3;
                        }
                        ja7Var.c();
                        if (!z5) {
                            ja7Var.n(ta7Var.Q, 0, false, false);
                        }
                        if (z3) {
                            TLRPC.Message message2 = messageObject.k;
                            message2.effect = j2;
                            if (j2 == 0) {
                                message2.flags2 &= -5;
                            }
                        }
                        ka7 ka7Var = ta7Var.X;
                        if (ka7Var != null) {
                            ka7Var.setEffect(messageObject.k.effect);
                        }
                        ta7Var.m(messageObject.k.effect);
                    } else {
                        return;
                    }
                } else if (ta7Var.l0 != null) {
                    long j6 = fa9Var4.c;
                    if (j6 == ta7Var.I) {
                        ta7Var.I = 0L;
                        z4 = true;
                        j = 0;
                    } else {
                        ta7Var.I = j6;
                        j = j6;
                        z4 = false;
                    }
                    ka7 ka7Var2 = ta7Var.X;
                    if (ka7Var2 != null) {
                        ka7Var2.setEffect(j);
                    }
                    ta7Var.m(ta7Var.I);
                    if (!z3) {
                        if (ta7Var.I == 0) {
                            Z0 = null;
                        } else {
                            Z0 = zg7.s1(i).Z0(ta7Var.I);
                        }
                        bm bmVar = ta7Var.J;
                        if (bmVar != null) {
                            if (ta7Var.I != 0 && Z0 != null) {
                                bmVar.g(sx3.g(Z0.emoticon), true);
                            } else {
                                bmVar.g(null, true);
                            }
                        }
                        la7 la7Var3 = ta7Var.e0;
                        if (z4) {
                            fa9Var2 = null;
                        } else {
                            fa9Var2 = fa9Var4;
                        }
                        la7Var3.setSelectedReactionAnimated(fa9Var2);
                        if (ta7Var.e0.getReactionsWindow() != null && ta7Var.e0.getReactionsWindow().m != null) {
                            z63 z63Var2 = ta7Var.e0.getReactionsWindow().m;
                            if (z4) {
                                fa9Var4 = null;
                            }
                            z63Var2.setSelectedReaction(fa9Var4);
                            ta7Var.e0.getReactionsWindow().a.invalidate();
                        }
                    }
                    ja7Var.c();
                    if (!z4) {
                        TLRPC.TL_message tL_message = new TLRPC.TL_message();
                        long j7 = ta7Var.I;
                        tL_message.effect = j7;
                        if (j7 != 0) {
                            tL_message.flags2 |= 4;
                        }
                        ta7Var.a0.d(null, 0, null, new t87(i, tL_message, false, false), 0, false, false, 0.0f, 0.0f, true);
                    }
                }
                if (z3 && (eVar = this.a) != null) {
                    new b41(ta7Var.G, ta7Var.b).Q(2131624213, 36, ol.O2(pf6.M0(2131754238, null), -1, 2, new ax1(eVar, (byte) 3), null)).j();
                }
                ta7Var.H.invalidate();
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
