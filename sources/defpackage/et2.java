package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class et2 implements axc, a78, bxc {
    public final byte a;
    public final ot2 b;

    public et2(ot2 ot2Var, byte b) {
        this.a = b;
        this.b = ot2Var;
    }

    @Override
    public final Boolean e(yrc yrcVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        long j;
        boolean z2;
        boolean z3;
        int i = ot2.O1;
        Object obj = yrcVar.H;
        boolean z4 = obj instanceof TLRPC.Chat;
        ot2 ot2Var = this.b;
        boolean z5 = true;
        if (z4) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            long j2 = -chat.id;
            boolean V = fh2.V(chat);
            TLRPC.Chat chat2 = ot2Var.o1;
            if (chat2 != null && (chat.creator || fh2.y(27, chat2))) {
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
                boolean v = lvc.v(user);
                TLRPC.Chat chat3 = ot2Var.o1;
                if (chat3 != null && ((user.bot && user.bot_can_edit) || fh2.y(27, chat3))) {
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
            d76 I = d76.I(ot2Var.c, null, view);
            I.b(2131232102, uo6.M0(2131751838, null), new cp1(ot2Var, z2, z3, j, (byte) 2), true);
            I.Z(ot2Var.t1.d.c1(view, true));
            I.c0();
            return Boolean.valueOf(z5);
        }
        z5 = false;
        return Boolean.valueOf(z5);
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        long j;
        TLRPC.Chat chat;
        int i;
        byte b = this.a;
        ot2 ot2Var = this.b;
        yrc yrcVar = (yrc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        switch (b) {
            case 0:
                ot2Var.C0(yrcVar);
                return;
            case 1:
            default:
                int i2 = ot2.O1;
                ot2Var.z0(yrcVar);
                return;
            case 2:
                int i3 = ot2.O1;
                ot2Var.C0(yrcVar);
                return;
            case 3:
                int i4 = ot2.O1;
                e eVar = ot2Var.s1;
                if (!ot2Var.z0(yrcVar)) {
                    int i5 = yrcVar.d;
                    boolean z = false;
                    if (i5 == 101) {
                        ot2Var.p1 = !ot2Var.p1;
                        cq7.w1(ot2Var.a).y5(ot2Var.n1, ot2Var.p1);
                        if (view instanceof z3c) {
                            ((z3c) view).getCheckBox().c(ot2Var.p1, true);
                            return;
                        } else {
                            ot2Var.t1.d.j3.O(false);
                            return;
                        }
                    } else if (i5 == 100) {
                        ot2Var.m1.E(1);
                        ot2Var.F1.e();
                        return;
                    } else {
                        Object obj3 = yrcVar.H;
                        if (obj3 instanceof TLRPC.Chat) {
                            TLRPC.Chat chat2 = (TLRPC.Chat) obj3;
                            z = fh2.V(chat2);
                            j = -chat2.id;
                            chat = chat2;
                        } else if (obj3 instanceof TLRPC.User) {
                            j = ((TLRPC.User) obj3).id;
                            chat = null;
                        } else {
                            return;
                        }
                        int b2 = xt2.b(ot2Var.a, j);
                        if (b2 != 1 && b2 != 2) {
                            if (b2 == 3) {
                                i96 i96Var = new i96(ot2Var.getContext(), chat, null, ot2Var.s1, ot2Var.K0);
                                i96Var.r1 = new b61((FrameLayout) ot2Var.b, ot2Var.K0);
                                i96Var.show();
                                return;
                            } else if (b2 == 4) {
                                b61 b61Var = new b61((FrameLayout) ot2Var.b, ot2Var.K0);
                                if (z) {
                                    i = 2131751853;
                                } else {
                                    i = 2131751850;
                                }
                                yw2.v(null, i, b61Var, 2131624007, 36);
                                return;
                            } else {
                                return;
                            }
                        }
                        if (eVar instanceof wx1) {
                            wx1 wx1Var = (wx1) eVar;
                            TLRPC.Chat chat3 = wx1Var.e;
                            TLRPC.User j2 = wx1Var.j();
                            if ((chat3 != null && chat3.id == (-j)) || (j2 != null && j2.id == j)) {
                                ot2Var.dismiss();
                                return;
                            }
                        }
                        Bundle bundle = new Bundle();
                        if (j > 0) {
                            bundle.putLong("user_id", j);
                        } else {
                            bundle.putLong("chat_id", -j);
                        }
                        if (fh2.c0(chat)) {
                            if (fh2.a(chat)) {
                                wx1 wx1Var2 = new wx1(bundle);
                                nx4.a(wx1Var2, ps7.a(j, cq7.w1(ot2Var.a).d4.getLong(jz6.m(chat.id, "forumlasttopic"), 1L)));
                                eVar.presentFragment(wx1Var2);
                            } else {
                                eVar.presentFragment(new gjc(bundle));
                            }
                        } else {
                            eVar.presentFragment(new wx1(bundle));
                        }
                        ot2Var.dismiss();
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final ipd z1(View view, ipd ipdVar) {
        fpd fpdVar = ipdVar.a;
        x26 f = fpdVar.f(527);
        ot2 ot2Var = this.b;
        ot2Var.M1 = f;
        ot2Var.N1 = fpdVar.f(519);
        ot2Var.y1.j(cn.M(56.0f) + ot2Var.M1.b, ot2Var.M1.d, false);
        ot2Var.A1.invalidate();
        return ipd.b;
    }
}
