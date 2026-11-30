package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class q77 implements p69 {
    public final e a;
    public final x77 b;

    public q77(x77 x77Var, e eVar) {
        this.b = x77Var;
        this.a = eVar;
    }

    @Override
    public final void a(View view, e79 e79Var, boolean z, boolean z2) {
        boolean z3;
        long j;
        boolean z4;
        TLRPC.TL_availableEffect Z0;
        e79 e79Var2;
        e eVar;
        boolean z5;
        long j2;
        boolean z6;
        e79 e79Var3;
        e79 e79Var4 = e79Var;
        if (e79Var4 != null) {
            x77 x77Var = this.b;
            p77 p77Var = x77Var.e0;
            n77 n77Var = x77Var.a0;
            int i = x77Var.c;
            if (p77Var != null) {
                if (!pdc.h(i).p() && e79Var4.d) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                ec2 ec2Var = x77Var.Q;
                if (ec2Var != null) {
                    y57 messageObject = ec2Var.getMessageObject();
                    if (messageObject != null) {
                        TLRPC.Message message = messageObject.k;
                        long j3 = message.effect;
                        long j4 = e79Var4.c;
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
                            ec2 ec2Var2 = x77Var.Q;
                            j2 = j3;
                            t57 j5 = x77Var.j(messageObject);
                            if (x77Var.N.size() > 1) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            ec2Var2.z3(messageObject, j5, z6, false, false, false);
                            p77 p77Var2 = x77Var.e0;
                            if (z5) {
                                e79Var3 = null;
                            } else {
                                e79Var3 = e79Var4;
                            }
                            p77Var2.setSelectedReactionAnimated(e79Var3);
                            if (x77Var.e0.getReactionsWindow() != null && x77Var.e0.getReactionsWindow().m != null) {
                                j53 j53Var = x77Var.e0.getReactionsWindow().m;
                                if (z5) {
                                    e79Var4 = null;
                                }
                                j53Var.setSelectedReaction(e79Var4);
                                x77Var.e0.getReactionsWindow().a.invalidate();
                            }
                        } else {
                            j2 = j3;
                        }
                        n77Var.c();
                        if (!z5) {
                            n77Var.n(x77Var.Q, 0, false, false);
                        }
                        if (z3) {
                            TLRPC.Message message2 = messageObject.k;
                            message2.effect = j2;
                            if (j2 == 0) {
                                message2.flags2 &= -5;
                            }
                        }
                        o77 o77Var = x77Var.X;
                        if (o77Var != null) {
                            o77Var.setEffect(messageObject.k.effect);
                        }
                        x77Var.m(messageObject.k.effect);
                    } else {
                        return;
                    }
                } else if (x77Var.l0 != null) {
                    long j6 = e79Var4.c;
                    if (j6 == x77Var.I) {
                        x77Var.I = 0L;
                        z4 = true;
                        j = 0;
                    } else {
                        x77Var.I = j6;
                        j = j6;
                        z4 = false;
                    }
                    o77 o77Var2 = x77Var.X;
                    if (o77Var2 != null) {
                        o77Var2.setEffect(j);
                    }
                    x77Var.m(x77Var.I);
                    if (!z3) {
                        if (x77Var.I == 0) {
                            Z0 = null;
                        } else {
                            Z0 = ce7.s1(i).Z0(x77Var.I);
                        }
                        tl tlVar = x77Var.J;
                        if (tlVar != null) {
                            if (x77Var.I != 0 && Z0 != null) {
                                tlVar.g(yv3.g(Z0.emoticon), true);
                            } else {
                                tlVar.g(null, true);
                            }
                        }
                        p77 p77Var3 = x77Var.e0;
                        if (z4) {
                            e79Var2 = null;
                        } else {
                            e79Var2 = e79Var4;
                        }
                        p77Var3.setSelectedReactionAnimated(e79Var2);
                        if (x77Var.e0.getReactionsWindow() != null && x77Var.e0.getReactionsWindow().m != null) {
                            j53 j53Var2 = x77Var.e0.getReactionsWindow().m;
                            if (z4) {
                                e79Var4 = null;
                            }
                            j53Var2.setSelectedReaction(e79Var4);
                            x77Var.e0.getReactionsWindow().a.invalidate();
                        }
                    }
                    n77Var.c();
                    if (!z4) {
                        TLRPC.TL_message tL_message = new TLRPC.TL_message();
                        long j7 = x77Var.I;
                        tL_message.effect = j7;
                        if (j7 != 0) {
                            tL_message.flags2 |= 4;
                        }
                        x77Var.a0.d(null, 0, null, new y57(i, tL_message, false, false), 0, false, false, 0.0f, 0.0f, true);
                    }
                }
                if (z3 && (eVar = this.a) != null) {
                    new e31(x77Var.G, x77Var.b).Q(2131624213, 36, gl.O2(sc6.M0(2131754238, null), -1, 2, new bw1(eVar, (byte) 3), null)).j();
                }
                x77Var.H.invalidate();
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
    public final boolean n() {
        return false;
    }

    @Override
    public final void k() {
    }

    @Override
    public final void j(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
