package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class dq2 implements oic, lw7, pic {
    public final byte a;
    public final oq2 b;

    public dq2(oq2 oq2Var, byte b) {
        this.a = b;
        this.b = oq2Var;
    }

    @Override
    public final Boolean e(cec cecVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        long j;
        boolean z2;
        boolean z3;
        int i = oq2.L1;
        Object obj = cecVar.H;
        boolean z4 = obj instanceof TLRPC.Chat;
        oq2 oq2Var = this.b;
        boolean z5 = true;
        if (z4) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            long j2 = -chat.id;
            boolean V = oe2.V(chat);
            TLRPC.Chat chat2 = oq2Var.l1;
            if (chat2 != null && (chat.creator || oe2.y(27, chat2))) {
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
                boolean v = mhc.v(user);
                TLRPC.Chat chat3 = oq2Var.l1;
                if (chat3 != null && ((user.bot && user.bot_can_edit) || oe2.y(27, chat3))) {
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
            dy5 I = dy5.I(oq2Var.c, null, view);
            I.b(2131232095, qf6.M0(2131751872, null), new en1(oq2Var, z2, z3, j, (byte) 2), true);
            I.Z(oq2Var.q1.d.Z0(view, true));
            I.c0();
            return Boolean.valueOf(z5);
        }
        z5 = false;
        return Boolean.valueOf(z5);
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        long j;
        TLRPC.Chat chat;
        int i;
        byte b = this.a;
        oq2 oq2Var = this.b;
        cec cecVar = (cec) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        switch (b) {
            case 0:
                oq2Var.B0(cecVar);
                return;
            case 1:
            default:
                int i2 = oq2.L1;
                oq2Var.y0(cecVar);
                return;
            case 2:
                int i3 = oq2.L1;
                oq2Var.B0(cecVar);
                return;
            case 3:
                int i4 = oq2.L1;
                e eVar = oq2Var.p1;
                if (!oq2Var.y0(cecVar)) {
                    int i5 = cecVar.d;
                    boolean z = false;
                    if (i5 == 101) {
                        oq2Var.m1 = !oq2Var.m1;
                        ah7.s1(oq2Var.a).t5(oq2Var.k1, oq2Var.m1);
                        if (view instanceof tqb) {
                            ((tqb) view).getCheckBox().c(oq2Var.m1, true);
                            return;
                        } else {
                            oq2Var.q1.d.g3.O(false);
                            return;
                        }
                    } else if (i5 == 100) {
                        oq2Var.j1.D(1);
                        oq2Var.C1.e();
                        return;
                    } else {
                        Object obj3 = cecVar.H;
                        if (obj3 instanceof TLRPC.Chat) {
                            TLRPC.Chat chat2 = (TLRPC.Chat) obj3;
                            z = oe2.V(chat2);
                            j = -chat2.id;
                            chat = chat2;
                        } else if (obj3 instanceof TLRPC.User) {
                            j = ((TLRPC.User) obj3).id;
                            chat = null;
                        } else {
                            return;
                        }
                        int b2 = xq2.b(oq2Var.a, j);
                        if (b2 != 1 && b2 != 2) {
                            if (b2 == 3) {
                                h06 h06Var = new h06(oq2Var.getContext(), chat, null, oq2Var.p1, oq2Var.H0);
                                h06Var.o1 = new c41((FrameLayout) oq2Var.b, oq2Var.H0);
                                h06Var.show();
                                return;
                            } else if (b2 == 4) {
                                c41 c41Var = new c41((FrameLayout) oq2Var.b, oq2Var.H0);
                                if (z) {
                                    i = 2131751887;
                                } else {
                                    i = 2131751884;
                                }
                                zt2.v(null, i, c41Var, 2131624007, 36);
                                return;
                            } else {
                                return;
                            }
                        }
                        if (eVar instanceof cw1) {
                            cw1 cw1Var = (cw1) eVar;
                            TLRPC.Chat chat3 = cw1Var.e;
                            TLRPC.User i6 = cw1Var.i();
                            if ((chat3 != null && chat3.id == (-j)) || (i6 != null && i6.id == j)) {
                                oq2Var.dismiss();
                                return;
                            }
                        }
                        Bundle bundle = new Bundle();
                        if (j > 0) {
                            bundle.putLong("user_id", j);
                        } else {
                            bundle.putLong("chat_id", -j);
                        }
                        if (oe2.c0(chat)) {
                            if (oe2.a(chat)) {
                                cw1 cw1Var2 = new cw1(bundle);
                                lr4.a(cw1Var2, oj7.a(j, ah7.s1(oq2Var.a).a4.getLong(x07.n(chat.id, "forumlasttopic"), 1L)));
                                eVar.presentFragment(cw1Var2);
                            } else {
                                eVar.presentFragment(new r5c(bundle));
                            }
                        } else {
                            eVar.presentFragment(new cw1(bundle));
                        }
                        oq2Var.dismiss();
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final d9d p0(View view, d9d d9dVar) {
        a9d a9dVar = d9dVar.a;
        gu5 f = a9dVar.f(527);
        oq2 oq2Var = this.b;
        oq2Var.J1 = f;
        oq2Var.K1 = a9dVar.f(519);
        oq2Var.v1.j(pl.M(56.0f) + oq2Var.J1.b, oq2Var.J1.d, false);
        oq2Var.x1.invalidate();
        return d9d.b;
    }
}
