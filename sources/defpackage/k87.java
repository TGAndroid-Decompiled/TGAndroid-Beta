package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class k87 implements w69 {
    public final e a;
    public final r87 b;

    public k87(r87 r87Var, e eVar) {
        this.b = r87Var;
        this.a = eVar;
    }

    @Override
    public final void a(View view, l79 l79Var, boolean z, boolean z2) {
        boolean z3;
        long j;
        boolean z4;
        TLRPC.TL_availableEffect a1;
        l79 l79Var2;
        e eVar;
        boolean z5;
        long j2;
        boolean z6;
        l79 l79Var3;
        l79 l79Var4 = l79Var;
        if (l79Var4 != null) {
            r87 r87Var = this.b;
            j87 j87Var = r87Var.e0;
            h87 h87Var = r87Var.a0;
            int i = r87Var.c;
            if (j87Var != null) {
                if (!aec.h(i).p() && l79Var4.d) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                bd2 bd2Var = r87Var.Q;
                if (bd2Var != null) {
                    s67 messageObject = bd2Var.getMessageObject();
                    if (messageObject != null) {
                        TLRPC.Message message = messageObject.k;
                        long j3 = message.effect;
                        long j4 = l79Var4.c;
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
                            bd2 bd2Var2 = r87Var.Q;
                            j2 = j3;
                            n67 j5 = r87Var.j(messageObject);
                            if (r87Var.N.size() > 1) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            bd2Var2.z3(messageObject, j5, z6, false, false, false);
                            j87 j87Var2 = r87Var.e0;
                            if (z5) {
                                l79Var3 = null;
                            } else {
                                l79Var3 = l79Var4;
                            }
                            j87Var2.setSelectedReactionAnimated(l79Var3);
                            if (r87Var.e0.getReactionsWindow() != null && r87Var.e0.getReactionsWindow().m != null) {
                                h63 h63Var = r87Var.e0.getReactionsWindow().m;
                                if (z5) {
                                    l79Var4 = null;
                                }
                                h63Var.setSelectedReaction(l79Var4);
                                r87Var.e0.getReactionsWindow().a.invalidate();
                            }
                        } else {
                            j2 = j3;
                        }
                        h87Var.c();
                        if (!z5) {
                            h87Var.n(r87Var.Q, 0, false, false);
                        }
                        if (z3) {
                            TLRPC.Message message2 = messageObject.k;
                            message2.effect = j2;
                            if (j2 == 0) {
                                message2.flags2 &= -5;
                            }
                        }
                        i87 i87Var = r87Var.X;
                        if (i87Var != null) {
                            i87Var.setEffect(messageObject.k.effect);
                        }
                        r87Var.m(messageObject.k.effect);
                    } else {
                        return;
                    }
                } else if (r87Var.l0 != null) {
                    long j6 = l79Var4.c;
                    if (j6 == r87Var.I) {
                        r87Var.I = 0L;
                        z4 = true;
                        j = 0;
                    } else {
                        r87Var.I = j6;
                        j = j6;
                        z4 = false;
                    }
                    i87 i87Var2 = r87Var.X;
                    if (i87Var2 != null) {
                        i87Var2.setEffect(j);
                    }
                    r87Var.m(r87Var.I);
                    if (!z3) {
                        if (r87Var.I == 0) {
                            a1 = null;
                        } else {
                            a1 = ye7.t1(i).a1(r87Var.I);
                        }
                        um umVar = r87Var.J;
                        if (umVar != null) {
                            if (r87Var.I != 0 && a1 != null) {
                                umVar.g(uw3.g(a1.emoticon), true);
                            } else {
                                umVar.g(null, true);
                            }
                        }
                        j87 j87Var3 = r87Var.e0;
                        if (z4) {
                            l79Var2 = null;
                        } else {
                            l79Var2 = l79Var4;
                        }
                        j87Var3.setSelectedReactionAnimated(l79Var2);
                        if (r87Var.e0.getReactionsWindow() != null && r87Var.e0.getReactionsWindow().m != null) {
                            h63 h63Var2 = r87Var.e0.getReactionsWindow().m;
                            if (z4) {
                                l79Var4 = null;
                            }
                            h63Var2.setSelectedReaction(l79Var4);
                            r87Var.e0.getReactionsWindow().a.invalidate();
                        }
                    }
                    h87Var.c();
                    if (!z4) {
                        TLRPC.TL_message tL_message = new TLRPC.TL_message();
                        long j7 = r87Var.I;
                        tL_message.effect = j7;
                        if (j7 != 0) {
                            tL_message.flags2 |= 4;
                        }
                        r87Var.a0.d(null, 0, null, new s67(i, tL_message, false, false), 0, false, false, 0.0f, 0.0f, true);
                    }
                }
                if (z3 && (eVar = this.a) != null) {
                    new d41(r87Var.G, r87Var.b).Q(2131624211, 36, hm.N2(nd6.M0(2131754214, null), -1, 2, new bx1(eVar, (byte) 3), null)).j();
                }
                r87Var.H.invalidate();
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
    public final void m() {
    }

    @Override
    public final void j(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
