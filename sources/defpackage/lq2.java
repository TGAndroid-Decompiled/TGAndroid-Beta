package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class lq2 implements vkc, ty7, wkc {
    public final byte a;
    public final wq2 b;

    public lq2(wq2 wq2Var, byte b) {
        this.a = b;
        this.b = wq2Var;
    }

    @Override
    public final kbd F0(View view, kbd kbdVar) {
        hbd hbdVar = kbdVar.a;
        xv5 f = hbdVar.f(527);
        wq2 wq2Var = this.b;
        wq2Var.J1 = f;
        wq2Var.K1 = hbdVar.f(519);
        wq2Var.v1.j(am.M(56.0f) + wq2Var.J1.b, wq2Var.J1.d, false);
        wq2Var.x1.invalidate();
        return kbd.b;
    }

    @Override
    public final Boolean h(ggc ggcVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        long j;
        boolean z2;
        boolean z3;
        int i = wq2.L1;
        Object obj = ggcVar.H;
        boolean z4 = obj instanceof TLRPC.Chat;
        wq2 wq2Var = this.b;
        boolean z5 = true;
        if (z4) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            long j2 = -chat.id;
            boolean V = ve2.V(chat);
            TLRPC.Chat chat2 = wq2Var.l1;
            if (chat2 != null && (chat.creator || ve2.y(27, chat2))) {
                z = true;
            } else {
                z = false;
            }
            j = j2;
            z3 = V;
            z2 = false;
        } else {
            if (obj instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) obj;
                long j3 = user.id;
                boolean v = rjc.v(user);
                TLRPC.Chat chat3 = wq2Var.l1;
                if (chat3 != null && ((user.bot && user.bot_can_edit) || ve2.y(27, chat3))) {
                    z = true;
                } else {
                    z = false;
                }
                j = j3;
                z2 = v;
                z3 = false;
            }
            z5 = false;
            return Boolean.valueOf(z5);
        }
        if (z) {
            uz5 I = uz5.I(wq2Var.c, null, view);
            I.b(2131232097, jh6.M0(2131751874, null), new ln1(wq2Var, z2, z3, j, (byte) 2), true);
            I.Z(wq2Var.q1.d.a1(view, true));
            I.c0();
            return Boolean.valueOf(z5);
        }
        z5 = false;
        return Boolean.valueOf(z5);
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        long j;
        TLRPC.Chat chat;
        int i;
        byte b = this.a;
        wq2 wq2Var = this.b;
        ggc ggcVar = (ggc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        switch (b) {
            case 0:
                wq2Var.B0(ggcVar);
                return;
            case 1:
            default:
                int i2 = wq2.L1;
                wq2Var.y0(ggcVar);
                return;
            case 2:
                int i3 = wq2.L1;
                wq2Var.B0(ggcVar);
                return;
            case 3:
                int i4 = wq2.L1;
                e eVar = wq2Var.p1;
                if (!wq2Var.y0(ggcVar)) {
                    int i5 = ggcVar.d;
                    boolean z = false;
                    if (i5 == 101) {
                        wq2Var.m1 = !wq2Var.m1;
                        li7.s1(wq2Var.a).t5(wq2Var.k1, wq2Var.m1);
                        if (view instanceof etb) {
                            ((etb) view).getCheckBox().c(wq2Var.m1, true);
                            return;
                        } else {
                            wq2Var.q1.d.h3.O(false);
                            return;
                        }
                    } else if (i5 == 100) {
                        wq2Var.j1.C(1);
                        wq2Var.C1.e();
                        return;
                    } else {
                        Object obj3 = ggcVar.H;
                        if (obj3 instanceof TLRPC.Chat) {
                            TLRPC.Chat chat2 = (TLRPC.Chat) obj3;
                            z = ve2.V(chat2);
                            j = -chat2.id;
                            chat = chat2;
                        } else if (obj3 instanceof TLRPC.User) {
                            j = ((TLRPC.User) obj3).id;
                            chat = null;
                        } else {
                            return;
                        }
                        int b2 = fr2.b(wq2Var.a, j);
                        if (b2 != 1 && b2 != 2) {
                            if (b2 == 3) {
                                x16 x16Var = new x16(wq2Var.getContext(), chat, null, wq2Var.p1, wq2Var.H0);
                                x16Var.o1 = new m41((FrameLayout) wq2Var.b, wq2Var.H0);
                                x16Var.show();
                                return;
                            } else if (b2 == 4) {
                                m41 m41Var = new m41((FrameLayout) wq2Var.b, wq2Var.H0);
                                if (z) {
                                    i = 2131751889;
                                } else {
                                    i = 2131751886;
                                }
                                ku2.u(null, i, m41Var, 2131624007, 36);
                                return;
                            } else {
                                return;
                            }
                        }
                        if (eVar instanceof hw1) {
                            hw1 hw1Var = (hw1) eVar;
                            TLRPC.Chat chat3 = hw1Var.e;
                            TLRPC.User i6 = hw1Var.i();
                            if ((chat3 != null && chat3.id == (-j)) || (i6 != null && i6.id == j)) {
                                wq2Var.dismiss();
                                return;
                            }
                        }
                        Bundle bundle = new Bundle();
                        if (j > 0) {
                            bundle.putLong("user_id", j);
                        } else {
                            bundle.putLong("chat_id", -j);
                        }
                        if (ve2.c0(chat)) {
                            if (ve2.a(chat)) {
                                hw1 hw1Var2 = new hw1(bundle);
                                zr4.a(hw1Var2, yk7.a(j, li7.s1(wq2Var.a).a4.getLong(xz6.n(chat.id, "forumlasttopic"), 1L)));
                                eVar.presentFragment(hw1Var2);
                            } else {
                                eVar.presentFragment(new z7c(bundle));
                            }
                        } else {
                            eVar.presentFragment(new hw1(bundle));
                        }
                        wq2Var.dismiss();
                        return;
                    }
                }
                return;
        }
    }
}
