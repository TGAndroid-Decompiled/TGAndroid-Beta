package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class s97 implements v89 {
    public final e a;
    public final z97 b;

    public s97(z97 z97Var, e eVar) {
        this.b = z97Var;
        this.a = eVar;
    }

    @Override
    public final void j(View view, k99 k99Var, boolean z, boolean z2) {
        boolean z3;
        long j;
        boolean z4;
        TLRPC.TL_availableEffect Z0;
        k99 k99Var2;
        e eVar;
        boolean z5;
        long j2;
        boolean z6;
        k99 k99Var3;
        k99 k99Var4 = k99Var;
        if (k99Var4 != null) {
            z97 z97Var = this.b;
            r97 r97Var = z97Var.e0;
            p97 p97Var = z97Var.a0;
            int i = z97Var.c;
            if (r97Var != null) {
                if (!yfc.h(i).p() && k99Var4.d) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                yc2 yc2Var = z97Var.Q;
                if (yc2Var != null) {
                    z77 messageObject = yc2Var.getMessageObject();
                    if (messageObject != null) {
                        TLRPC.Message message = messageObject.k;
                        long j3 = message.effect;
                        long j4 = k99Var4.c;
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
                            yc2 yc2Var2 = z97Var.Q;
                            j2 = j3;
                            u77 j5 = z97Var.j(messageObject);
                            if (z97Var.N.size() > 1) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            yc2Var2.z3(messageObject, j5, z6, false, false, false);
                            r97 r97Var2 = z97Var.e0;
                            if (z5) {
                                k99Var3 = null;
                            } else {
                                k99Var3 = k99Var4;
                            }
                            r97Var2.setSelectedReactionAnimated(k99Var3);
                            if (z97Var.e0.getReactionsWindow() != null && z97Var.e0.getReactionsWindow().m != null) {
                                g63 g63Var = z97Var.e0.getReactionsWindow().m;
                                if (z5) {
                                    k99Var4 = null;
                                }
                                g63Var.setSelectedReaction(k99Var4);
                                z97Var.e0.getReactionsWindow().a.invalidate();
                            }
                        } else {
                            j2 = j3;
                        }
                        p97Var.c();
                        if (!z5) {
                            p97Var.n(z97Var.Q, 0, false, false);
                        }
                        if (z3) {
                            TLRPC.Message message2 = messageObject.k;
                            message2.effect = j2;
                            if (j2 == 0) {
                                message2.flags2 &= -5;
                            }
                        }
                        q97 q97Var = z97Var.X;
                        if (q97Var != null) {
                            q97Var.setEffect(messageObject.k.effect);
                        }
                        z97Var.m(messageObject.k.effect);
                    } else {
                        return;
                    }
                } else if (z97Var.l0 != null) {
                    long j6 = k99Var4.c;
                    if (j6 == z97Var.I) {
                        z97Var.I = 0L;
                        z4 = true;
                        j = 0;
                    } else {
                        z97Var.I = j6;
                        j = j6;
                        z4 = false;
                    }
                    q97 q97Var2 = z97Var.X;
                    if (q97Var2 != null) {
                        q97Var2.setEffect(j);
                    }
                    z97Var.m(z97Var.I);
                    if (!z3) {
                        if (z97Var.I == 0) {
                            Z0 = null;
                        } else {
                            Z0 = fg7.s1(i).Z0(z97Var.I);
                        }
                        tl tlVar = z97Var.J;
                        if (tlVar != null) {
                            if (z97Var.I != 0 && Z0 != null) {
                                tlVar.g(yw3.g(Z0.emoticon), true);
                            } else {
                                tlVar.g(null, true);
                            }
                        }
                        r97 r97Var3 = z97Var.e0;
                        if (z4) {
                            k99Var2 = null;
                        } else {
                            k99Var2 = k99Var4;
                        }
                        r97Var3.setSelectedReactionAnimated(k99Var2);
                        if (z97Var.e0.getReactionsWindow() != null && z97Var.e0.getReactionsWindow().m != null) {
                            g63 g63Var2 = z97Var.e0.getReactionsWindow().m;
                            if (z4) {
                                k99Var4 = null;
                            }
                            g63Var2.setSelectedReaction(k99Var4);
                            z97Var.e0.getReactionsWindow().a.invalidate();
                        }
                    }
                    p97Var.c();
                    if (!z4) {
                        TLRPC.TL_message tL_message = new TLRPC.TL_message();
                        long j7 = z97Var.I;
                        tL_message.effect = j7;
                        if (j7 != 0) {
                            tL_message.flags2 |= 4;
                        }
                        z97Var.a0.d(null, 0, null, new z77(i, tL_message, false, false), 0, false, false, 0.0f, 0.0f, true);
                    }
                }
                if (z3 && (eVar = this.a) != null) {
                    new p31(z97Var.G, z97Var.b).Q(2131624213, 36, gl.O2(ue6.M0(2131754238, null), -1, 2, new nw1(eVar, (byte) 3), null)).j();
                }
                z97Var.H.invalidate();
            }
        }
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final boolean l() {
        return false;
    }

    @Override
    public final boolean t() {
        return false;
    }

    @Override
    public final void r() {
    }

    @Override
    public final void q(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
