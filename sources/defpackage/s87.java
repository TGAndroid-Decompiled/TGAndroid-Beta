package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class s87 implements v79 {
    public final e a;
    public final z87 b;

    public s87(z87 z87Var, e eVar) {
        this.b = z87Var;
        this.a = eVar;
    }

    @Override
    public final void a(View view, k89 k89Var, boolean z, boolean z2) {
        boolean z3;
        long j;
        boolean z4;
        TLRPC.TL_availableEffect Z0;
        k89 k89Var2;
        e eVar;
        boolean z5;
        long j2;
        boolean z6;
        k89 k89Var3;
        k89 k89Var4 = k89Var;
        if (k89Var4 != null) {
            z87 z87Var = this.b;
            r87 r87Var = z87Var.e0;
            p87 p87Var = z87Var.a0;
            int i = z87Var.c;
            if (r87Var != null) {
                if (!wec.h(i).p() && k89Var4.d) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                fc2 fc2Var = z87Var.Q;
                if (fc2Var != null) {
                    a77 messageObject = fc2Var.getMessageObject();
                    if (messageObject != null) {
                        TLRPC.Message message = messageObject.k;
                        long j3 = message.effect;
                        long j4 = k89Var4.c;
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
                            fc2 fc2Var2 = z87Var.Q;
                            j2 = j3;
                            v67 j5 = z87Var.j(messageObject);
                            if (z87Var.N.size() > 1) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            fc2Var2.z3(messageObject, j5, z6, false, false, false);
                            r87 r87Var2 = z87Var.e0;
                            if (z5) {
                                k89Var3 = null;
                            } else {
                                k89Var3 = k89Var4;
                            }
                            r87Var2.setSelectedReactionAnimated(k89Var3);
                            if (z87Var.e0.getReactionsWindow() != null && z87Var.e0.getReactionsWindow().m != null) {
                                l53 l53Var = z87Var.e0.getReactionsWindow().m;
                                if (z5) {
                                    k89Var4 = null;
                                }
                                l53Var.setSelectedReaction(k89Var4);
                                z87Var.e0.getReactionsWindow().a.invalidate();
                            }
                        } else {
                            j2 = j3;
                        }
                        p87Var.c();
                        if (!z5) {
                            p87Var.n(z87Var.Q, 0, false, false);
                        }
                        if (z3) {
                            TLRPC.Message message2 = messageObject.k;
                            message2.effect = j2;
                            if (j2 == 0) {
                                message2.flags2 &= -5;
                            }
                        }
                        q87 q87Var = z87Var.X;
                        if (q87Var != null) {
                            q87Var.setEffect(messageObject.k.effect);
                        }
                        z87Var.m(messageObject.k.effect);
                    } else {
                        return;
                    }
                } else if (z87Var.l0 != null) {
                    long j6 = k89Var4.c;
                    if (j6 == z87Var.I) {
                        z87Var.I = 0L;
                        z4 = true;
                        j = 0;
                    } else {
                        z87Var.I = j6;
                        j = j6;
                        z4 = false;
                    }
                    q87 q87Var2 = z87Var.X;
                    if (q87Var2 != null) {
                        q87Var2.setEffect(j);
                    }
                    z87Var.m(z87Var.I);
                    if (!z3) {
                        if (z87Var.I == 0) {
                            Z0 = null;
                        } else {
                            Z0 = ef7.s1(i).Z0(z87Var.I);
                        }
                        ul ulVar = z87Var.J;
                        if (ulVar != null) {
                            if (z87Var.I != 0 && Z0 != null) {
                                ulVar.g(bw3.g(Z0.emoticon), true);
                            } else {
                                ulVar.g(null, true);
                            }
                        }
                        r87 r87Var3 = z87Var.e0;
                        if (z4) {
                            k89Var2 = null;
                        } else {
                            k89Var2 = k89Var4;
                        }
                        r87Var3.setSelectedReactionAnimated(k89Var2);
                        if (z87Var.e0.getReactionsWindow() != null && z87Var.e0.getReactionsWindow().m != null) {
                            l53 l53Var2 = z87Var.e0.getReactionsWindow().m;
                            if (z4) {
                                k89Var4 = null;
                            }
                            l53Var2.setSelectedReaction(k89Var4);
                            z87Var.e0.getReactionsWindow().a.invalidate();
                        }
                    }
                    p87Var.c();
                    if (!z4) {
                        TLRPC.TL_message tL_message = new TLRPC.TL_message();
                        long j7 = z87Var.I;
                        tL_message.effect = j7;
                        if (j7 != 0) {
                            tL_message.flags2 |= 4;
                        }
                        z87Var.a0.d(null, 0, null, new a77(i, tL_message, false, false), 0, false, false, 0.0f, 0.0f, true);
                    }
                }
                if (z3 && (eVar = this.a) != null) {
                    new e31(z87Var.G, z87Var.b).Q(2131624213, 36, hl.O2(xd6.M0(2131754238, null), -1, 2, new bw1(eVar, (byte) 3), null)).j();
                }
                z87Var.H.invalidate();
            }
        }
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final boolean q() {
        return false;
    }

    @Override
    public final void n() {
    }

    @Override
    public final void j(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
