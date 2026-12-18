package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ni7 implements gk9 {
    public final e a;
    public final ui7 b;

    public ni7(ui7 ui7Var, e eVar) {
        this.b = ui7Var;
        this.a = eVar;
    }

    @Override
    public final boolean A() {
        return true;
    }

    @Override
    public final boolean E() {
        return false;
    }

    @Override
    public final boolean S() {
        return false;
    }

    @Override
    public final void z(View view, vk9 vk9Var, boolean z, boolean z2) {
        boolean z3;
        byte b;
        long j;
        boolean z4;
        TLRPC.TL_availableEffect Z0;
        vk9 vk9Var2;
        e eVar;
        boolean z5;
        boolean z6;
        vk9 vk9Var3;
        vk9 vk9Var4 = vk9Var;
        if (vk9Var4 != null) {
            ui7 ui7Var = this.b;
            mi7 mi7Var = ui7Var.h0;
            ki7 ki7Var = ui7Var.d0;
            int i = ui7Var.c;
            if (mi7Var != null) {
                if (!ztc.h(i).p() && vk9Var4.d) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                bf2 bf2Var = ui7Var.T;
                if (bf2Var != null) {
                    ug7 messageObject = bf2Var.getMessageObject();
                    if (messageObject != null) {
                        TLRPC.Message message = messageObject.k;
                        long j2 = message.effect;
                        long j3 = vk9Var4.c;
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
                            bf2 bf2Var2 = ui7Var.T;
                            pg7 j4 = ui7Var.j(messageObject);
                            if (ui7Var.Q.size() > 1) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            bf2Var2.D3(messageObject, j4, z6, false, false, false);
                            mi7 mi7Var2 = ui7Var.h0;
                            if (z5) {
                                vk9Var3 = null;
                            } else {
                                vk9Var3 = vk9Var4;
                            }
                            mi7Var2.setSelectedReactionAnimated(vk9Var3);
                            if (ui7Var.h0.getReactionsWindow() != null && ui7Var.h0.getReactionsWindow().m != null) {
                                y83 y83Var = ui7Var.h0.getReactionsWindow().m;
                                if (z5) {
                                    vk9Var4 = null;
                                }
                                y83Var.setSelectedReaction(vk9Var4);
                                ui7Var.h0.getReactionsWindow().a.invalidate();
                            }
                        }
                        ki7Var.c();
                        if (!z5) {
                            ki7Var.n(ui7Var.T, 0, false, false);
                        }
                        if (z3) {
                            TLRPC.Message message2 = messageObject.k;
                            message2.effect = j2;
                            if (j2 == 0) {
                                message2.flags2 &= -5;
                            }
                        }
                        li7 li7Var = ui7Var.a0;
                        if (li7Var != null) {
                            li7Var.setEffect(messageObject.k.effect);
                        }
                        ui7Var.m(messageObject.k.effect);
                    } else {
                        return;
                    }
                } else {
                    b = 4;
                    if (ui7Var.o0 != null) {
                        long j5 = vk9Var4.c;
                        if (j5 == ui7Var.L) {
                            ui7Var.L = 0L;
                            z4 = true;
                            j = 0;
                        } else {
                            ui7Var.L = j5;
                            j = j5;
                            z4 = false;
                        }
                        li7 li7Var2 = ui7Var.a0;
                        if (li7Var2 != null) {
                            li7Var2.setEffect(j);
                        }
                        ui7Var.m(ui7Var.L);
                        if (!z3) {
                            if (ui7Var.L == 0) {
                                Z0 = null;
                            } else {
                                Z0 = ep7.s1(i).Z0(ui7Var.L);
                            }
                            pm pmVar = ui7Var.M;
                            if (pmVar != null) {
                                if (ui7Var.L != 0 && Z0 != null) {
                                    pmVar.g(m14.g(Z0.emoticon), true);
                                } else {
                                    pmVar.g(null, true);
                                }
                            }
                            mi7 mi7Var3 = ui7Var.h0;
                            if (z4) {
                                vk9Var2 = null;
                            } else {
                                vk9Var2 = vk9Var4;
                            }
                            mi7Var3.setSelectedReactionAnimated(vk9Var2);
                            if (ui7Var.h0.getReactionsWindow() != null && ui7Var.h0.getReactionsWindow().m != null) {
                                y83 y83Var2 = ui7Var.h0.getReactionsWindow().m;
                                if (z4) {
                                    vk9Var4 = null;
                                }
                                y83Var2.setSelectedReaction(vk9Var4);
                                ui7Var.h0.getReactionsWindow().a.invalidate();
                            }
                        }
                        ki7Var.c();
                        if (!z4) {
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            long j6 = ui7Var.L;
                            tL_message.effect = j6;
                            if (j6 != 0) {
                                tL_message.flags2 |= 4;
                            }
                            ui7Var.d0.d(null, 0, null, new ug7(i, tL_message, false, false), 0, false, false, 0.0f, 0.0f, true);
                        }
                    }
                }
                if (z3 && (eVar = this.a) != null) {
                    new d51(ui7Var.J, ui7Var.b).Q(2131624227, 36, cm.Q2(on6.M0(2131754238, null), -1, 2, new sh0(eVar, b), null)).j();
                }
                ui7Var.K.invalidate();
            }
        }
    }

    @Override
    public final void O() {
    }

    @Override
    public final void K(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
