package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class t97 implements x89 {
    public final e a;
    public final aa7 b;

    public t97(aa7 aa7Var, e eVar) {
        this.b = aa7Var;
        this.a = eVar;
    }

    @Override
    public final void j(View view, m99 m99Var, boolean z, boolean z2) {
        boolean z3;
        long j;
        boolean z4;
        TLRPC.TL_availableEffect Z0;
        m99 m99Var2;
        e eVar;
        boolean z5;
        long j2;
        boolean z6;
        m99 m99Var3;
        m99 m99Var4 = m99Var;
        if (m99Var4 != null) {
            aa7 aa7Var = this.b;
            s97 s97Var = aa7Var.e0;
            q97 q97Var = aa7Var.a0;
            int i = aa7Var.c;
            if (s97Var != null) {
                if (!bgc.h(i).p() && m99Var4.d) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                yc2 yc2Var = aa7Var.Q;
                if (yc2Var != null) {
                    a87 messageObject = yc2Var.getMessageObject();
                    if (messageObject != null) {
                        TLRPC.Message message = messageObject.k;
                        long j3 = message.effect;
                        long j4 = m99Var4.c;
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
                            yc2 yc2Var2 = aa7Var.Q;
                            j2 = j3;
                            v77 j5 = aa7Var.j(messageObject);
                            if (aa7Var.N.size() > 1) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            yc2Var2.z3(messageObject, j5, z6, false, false, false);
                            s97 s97Var2 = aa7Var.e0;
                            if (z5) {
                                m99Var3 = null;
                            } else {
                                m99Var3 = m99Var4;
                            }
                            s97Var2.setSelectedReactionAnimated(m99Var3);
                            if (aa7Var.e0.getReactionsWindow() != null && aa7Var.e0.getReactionsWindow().m != null) {
                                g63 g63Var = aa7Var.e0.getReactionsWindow().m;
                                if (z5) {
                                    m99Var4 = null;
                                }
                                g63Var.setSelectedReaction(m99Var4);
                                aa7Var.e0.getReactionsWindow().a.invalidate();
                            }
                        } else {
                            j2 = j3;
                        }
                        q97Var.c();
                        if (!z5) {
                            q97Var.n(aa7Var.Q, 0, false, false);
                        }
                        if (z3) {
                            TLRPC.Message message2 = messageObject.k;
                            message2.effect = j2;
                            if (j2 == 0) {
                                message2.flags2 &= -5;
                            }
                        }
                        r97 r97Var = aa7Var.X;
                        if (r97Var != null) {
                            r97Var.setEffect(messageObject.k.effect);
                        }
                        aa7Var.m(messageObject.k.effect);
                    } else {
                        return;
                    }
                } else if (aa7Var.l0 != null) {
                    long j6 = m99Var4.c;
                    if (j6 == aa7Var.I) {
                        aa7Var.I = 0L;
                        z4 = true;
                        j = 0;
                    } else {
                        aa7Var.I = j6;
                        j = j6;
                        z4 = false;
                    }
                    r97 r97Var2 = aa7Var.X;
                    if (r97Var2 != null) {
                        r97Var2.setEffect(j);
                    }
                    aa7Var.m(aa7Var.I);
                    if (!z3) {
                        if (aa7Var.I == 0) {
                            Z0 = null;
                        } else {
                            Z0 = fg7.s1(i).Z0(aa7Var.I);
                        }
                        tl tlVar = aa7Var.J;
                        if (tlVar != null) {
                            if (aa7Var.I != 0 && Z0 != null) {
                                tlVar.g(zw3.g(Z0.emoticon), true);
                            } else {
                                tlVar.g(null, true);
                            }
                        }
                        s97 s97Var3 = aa7Var.e0;
                        if (z4) {
                            m99Var2 = null;
                        } else {
                            m99Var2 = m99Var4;
                        }
                        s97Var3.setSelectedReactionAnimated(m99Var2);
                        if (aa7Var.e0.getReactionsWindow() != null && aa7Var.e0.getReactionsWindow().m != null) {
                            g63 g63Var2 = aa7Var.e0.getReactionsWindow().m;
                            if (z4) {
                                m99Var4 = null;
                            }
                            g63Var2.setSelectedReaction(m99Var4);
                            aa7Var.e0.getReactionsWindow().a.invalidate();
                        }
                    }
                    q97Var.c();
                    if (!z4) {
                        TLRPC.TL_message tL_message = new TLRPC.TL_message();
                        long j7 = aa7Var.I;
                        tL_message.effect = j7;
                        if (j7 != 0) {
                            tL_message.flags2 |= 4;
                        }
                        aa7Var.a0.d(null, 0, null, new a87(i, tL_message, false, false), 0, false, false, 0.0f, 0.0f, true);
                    }
                }
                if (z3 && (eVar = this.a) != null) {
                    new p31(aa7Var.G, aa7Var.b).Q(2131624213, 36, gl.O2(ve6.M0(2131754238, null), -1, 2, new nw1(eVar, (byte) 3), null)).j();
                }
                aa7Var.H.invalidate();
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
