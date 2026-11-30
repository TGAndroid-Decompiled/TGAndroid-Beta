package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class vo2 implements efc, it7, ffc {
    public final byte a;
    public final gp2 b;

    public vo2(gp2 gp2Var, byte b) {
        this.a = b;
        this.b = gp2Var;
    }

    @Override
    public final i5d S(View view, i5d i5dVar) {
        f5d f5dVar = i5dVar.a;
        lr5 f = f5dVar.f(527);
        gp2 gp2Var = this.b;
        gp2Var.N1 = f;
        gp2Var.O1 = f5dVar.f(519);
        gp2Var.z1.j(gl.M(56.0f) + gp2Var.N1.b, gp2Var.N1.d, false);
        gp2Var.B1.invalidate();
        return i5d.b;
    }

    @Override
    public final Boolean e(tac tacVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        long j;
        boolean z2;
        boolean z3;
        int i = gp2.P1;
        Object obj = tacVar.H;
        boolean z4 = obj instanceof TLRPC.Chat;
        gp2 gp2Var = this.b;
        boolean z5 = true;
        if (z4) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            long j2 = -chat.id;
            boolean V = fd2.V(chat);
            TLRPC.Chat chat2 = gp2Var.p1;
            if (chat2 != null && (chat.creator || fd2.y(27, chat2))) {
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
                boolean v = cec.v(user);
                TLRPC.Chat chat3 = gp2Var.p1;
                if (chat3 != null && ((user.bot && user.bot_can_edit) || fd2.y(27, chat3))) {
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
            gv5 I = gv5.I(gp2Var.c, null, view);
            I.b(2131232095, sc6.M0(2131751872, null), new em1(gp2Var, z2, z3, j, (byte) 2), true);
            I.Z(gp2Var.u1.d.Y0(view, true));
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
        gp2 gp2Var = this.b;
        tac tacVar = (tac) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        switch (b) {
            case 0:
                gp2Var.H0(tacVar);
                return;
            case 1:
            default:
                int i2 = gp2.P1;
                gp2Var.E0(tacVar);
                return;
            case 2:
                int i3 = gp2.P1;
                gp2Var.H0(tacVar);
                return;
            case 3:
                int i4 = gp2.P1;
                e eVar = gp2Var.t1;
                if (!gp2Var.E0(tacVar)) {
                    int i5 = tacVar.d;
                    boolean z = false;
                    if (i5 == 101) {
                        gp2Var.q1 = !gp2Var.q1;
                        ce7.s1(gp2Var.a).s5(gp2Var.o1, gp2Var.q1);
                        if (view instanceof knb) {
                            ((knb) view).getCheckBox().c(gp2Var.q1, true);
                            return;
                        } else {
                            gp2Var.u1.d.g3.O(false);
                            return;
                        }
                    } else if (i5 == 100) {
                        gp2Var.n1.F(1);
                        gp2Var.G1.e();
                        return;
                    } else {
                        Object obj3 = tacVar.H;
                        if (obj3 instanceof TLRPC.Chat) {
                            TLRPC.Chat chat2 = (TLRPC.Chat) obj3;
                            z = fd2.V(chat2);
                            j = -chat2.id;
                            chat = chat2;
                        } else if (obj3 instanceof TLRPC.User) {
                            j = ((TLRPC.User) obj3).id;
                            chat = null;
                        } else {
                            return;
                        }
                        int b2 = pp2.b(gp2Var.a, j);
                        if (b2 != 1 && b2 != 2) {
                            if (b2 == 3) {
                                kx5 kx5Var = new kx5(gp2Var.getContext(), chat, null, gp2Var.t1, gp2Var.J0);
                                kx5Var.s1 = new e31((FrameLayout) gp2Var.b, gp2Var.J0);
                                kx5Var.show();
                                return;
                            } else if (b2 == 4) {
                                e31 e31Var = new e31((FrameLayout) gp2Var.b, gp2Var.J0);
                                if (z) {
                                    i = 2131751887;
                                } else {
                                    i = 2131751884;
                                }
                                ks2.v(null, i, e31Var, 2131624007, 36);
                                return;
                            } else {
                                return;
                            }
                        }
                        if (eVar instanceof cv1) {
                            cv1 cv1Var = (cv1) eVar;
                            TLRPC.Chat chat3 = cv1Var.e;
                            TLRPC.User h = cv1Var.h();
                            if ((chat3 != null && chat3.id == (-j)) || (h != null && h.id == j)) {
                                gp2Var.dismiss();
                                return;
                            }
                        }
                        Bundle bundle = new Bundle();
                        if (j > 0) {
                            bundle.putLong("user_id", j);
                        } else {
                            bundle.putLong("chat_id", -j);
                        }
                        if (fd2.c0(chat)) {
                            if (fd2.a(chat)) {
                                cv1 cv1Var2 = new cv1(bundle);
                                pp4.a(cv1Var2, qg7.a(j, ce7.s1(gp2Var.a).Y3.getLong(uv6.n(chat.id, "forumlasttopic"), 1L)));
                                eVar.presentFragment(cv1Var2);
                            } else {
                                eVar.presentFragment(new k2c(bundle));
                            }
                        } else {
                            eVar.presentFragment(new cv1(bundle));
                        }
                        gp2Var.dismiss();
                        return;
                    }
                }
                return;
        }
    }
}
