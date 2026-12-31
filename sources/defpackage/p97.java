package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class p97 implements b99 {
    public final e a;
    public final w97 b;

    public p97(w97 w97Var, e eVar) {
        this.b = w97Var;
        this.a = eVar;
    }

    @Override
    public final boolean C0() {
        return false;
    }

    @Override
    public final boolean O1() {
        return false;
    }

    @Override
    public final void o0(View view, p99 p99Var, boolean z, boolean z2) {
        boolean z3;
        byte b;
        long j;
        boolean z4;
        alb b1;
        p99 p99Var2;
        e eVar;
        boolean z5;
        boolean z6;
        p99 p99Var3;
        p99 p99Var4 = p99Var;
        if (p99Var4 != null) {
            w97 w97Var = this.b;
            o97 o97Var = w97Var.h0;
            m97 m97Var = w97Var.d0;
            int i = w97Var.c;
            if (o97Var != null) {
                if (!zhf.h(i).p() && p99Var4.d) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                hc2 hc2Var = w97Var.T;
                if (hc2Var != null) {
                    z77 messageObject = hc2Var.getMessageObject();
                    if (messageObject != null) {
                        fac facVar = messageObject.k;
                        long j2 = facVar.effect;
                        long j3 = p99Var4.c;
                        int i2 = (j3 > j2 ? 1 : (j3 == j2 ? 0 : -1));
                        b = 4;
                        int i3 = facVar.flags2;
                        if (i2 == 0) {
                            facVar.flags2 = i3 & (-5);
                            facVar.effect = 0L;
                            z5 = true;
                        } else {
                            facVar.flags2 = i3 | 4;
                            facVar.effect = j3;
                            z5 = false;
                        }
                        if (!z3) {
                            hc2 hc2Var2 = w97Var.T;
                            u77 j4 = w97Var.j(messageObject);
                            if (w97Var.Q.size() > 1) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            hc2Var2.O3(messageObject, j4, z6, false, false);
                            o97 o97Var2 = w97Var.h0;
                            if (z5) {
                                p99Var3 = null;
                            } else {
                                p99Var3 = p99Var4;
                            }
                            o97Var2.setSelectedReactionAnimated(p99Var3);
                            if (w97Var.h0.getReactionsWindow() != null && w97Var.h0.getReactionsWindow().m != null) {
                                j53 j53Var = w97Var.h0.getReactionsWindow().m;
                                if (z5) {
                                    p99Var4 = null;
                                }
                                j53Var.setSelectedReaction(p99Var4);
                                w97Var.h0.getReactionsWindow().a.invalidate();
                            }
                        }
                        m97Var.c();
                        if (!z5) {
                            m97Var.n(w97Var.T, 0, false, false);
                        }
                        if (z3) {
                            fac facVar2 = messageObject.k;
                            facVar2.effect = j2;
                            if (j2 == 0) {
                                facVar2.flags2 &= -5;
                            }
                        }
                        n97 n97Var = w97Var.a0;
                        if (n97Var != null) {
                            n97Var.setEffect(messageObject.k.effect);
                        }
                        w97Var.m(messageObject.k.effect);
                    } else {
                        return;
                    }
                } else {
                    b = 4;
                    if (w97Var.o0 != null) {
                        long j5 = p99Var4.c;
                        if (j5 == w97Var.L) {
                            w97Var.L = 0L;
                            z4 = true;
                            j = 0;
                        } else {
                            w97Var.L = j5;
                            j = j5;
                            z4 = false;
                        }
                        n97 n97Var2 = w97Var.a0;
                        if (n97Var2 != null) {
                            n97Var2.setEffect(j);
                        }
                        w97Var.m(w97Var.L);
                        if (!z3) {
                            if (w97Var.L == 0) {
                                b1 = null;
                            } else {
                                b1 = gg7.w1(i).b1(w97Var.L);
                            }
                            cn cnVar = w97Var.M;
                            if (cnVar != null) {
                                if (w97Var.L != 0 && b1 != null) {
                                    cnVar.g(wx3.g(b1.emoticon), true);
                                } else {
                                    cnVar.g(null, true);
                                }
                            }
                            o97 o97Var3 = w97Var.h0;
                            if (z4) {
                                p99Var2 = null;
                            } else {
                                p99Var2 = p99Var4;
                            }
                            o97Var3.setSelectedReactionAnimated(p99Var2);
                            if (w97Var.h0.getReactionsWindow() != null && w97Var.h0.getReactionsWindow().m != null) {
                                j53 j53Var2 = w97Var.h0.getReactionsWindow().m;
                                if (z4) {
                                    p99Var4 = null;
                                }
                                j53Var2.setSelectedReaction(p99Var4);
                                w97Var.h0.getReactionsWindow().a.invalidate();
                            }
                        }
                        m97Var.c();
                        if (!z4) {
                            fac facVar3 = new fac();
                            long j6 = w97Var.L;
                            facVar3.effect = j6;
                            if (j6 != 0) {
                                facVar3.flags2 |= 4;
                            }
                            w97Var.d0.d(null, 0, null, new z77(i, facVar3, false, false), 0, false, false, 0.0f, 0.0f, true);
                        }
                    }
                }
                if (z3 && (eVar = this.a) != null) {
                    new j41(w97Var.J, w97Var.b).Q(2131624228, 36, pm.S2(rf6.M0(2131754206, null), -1, 2, new rh0(eVar, b), null)).j();
                }
                w97Var.K.invalidate();
            }
        }
    }

    @Override
    public final boolean p0() {
        return true;
    }

    @Override
    public final void p1() {
    }

    @Override
    public final void o1(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
