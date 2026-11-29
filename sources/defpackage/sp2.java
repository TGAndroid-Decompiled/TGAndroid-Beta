package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class sp2 implements pfc, st7, qfc {
    public final byte a;
    public final dq2 b;

    public sp2(dq2 dq2Var, byte b) {
        this.a = b;
        this.b = dq2Var;
    }

    @Override
    public final t5d R(View view, t5d t5dVar) {
        q5d q5dVar = t5dVar.a;
        gs5 f = q5dVar.f(527);
        dq2 dq2Var = this.b;
        dq2Var.N1 = f;
        dq2Var.O1 = q5dVar.f(519);
        dq2Var.z1.j(hm.L(56.0f) + dq2Var.N1.b, dq2Var.N1.d, false);
        dq2Var.B1.invalidate();
        return t5d.b;
    }

    @Override
    public final Boolean d(ebc ebcVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        long j;
        boolean z2;
        boolean z3;
        int i = dq2.P1;
        Object obj = ebcVar.H;
        boolean z4 = obj instanceof TLRPC.Chat;
        dq2 dq2Var = this.b;
        boolean z5 = true;
        if (z4) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            long j2 = -chat.id;
            boolean V = de2.V(chat);
            TLRPC.Chat chat2 = dq2Var.p1;
            if (chat2 != null && (chat.creator || de2.y(27, chat2))) {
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
                boolean v = nec.v(user);
                TLRPC.Chat chat3 = dq2Var.p1;
                if (chat3 != null && ((user.bot && user.bot_can_edit) || de2.y(27, chat3))) {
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
            bw5 G = bw5.G(dq2Var.c, null, view);
            G.b(2131232093, nd6.M0(2131751848, null), new cn1(dq2Var, z2, z3, j, (byte) 2), true);
            G.X(dq2Var.u1.d.X0(view, true));
            G.a0();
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
        dq2 dq2Var = this.b;
        ebc ebcVar = (ebc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        switch (b) {
            case 0:
                dq2Var.H0(ebcVar);
                return;
            case 1:
            default:
                int i2 = dq2.P1;
                dq2Var.E0(ebcVar);
                return;
            case 2:
                int i3 = dq2.P1;
                dq2Var.H0(ebcVar);
                return;
            case 3:
                int i4 = dq2.P1;
                e eVar = dq2Var.t1;
                if (!dq2Var.E0(ebcVar)) {
                    int i5 = ebcVar.d;
                    boolean z = false;
                    if (i5 == 101) {
                        dq2Var.q1 = !dq2Var.q1;
                        ye7.t1(dq2Var.a).t5(dq2Var.o1, dq2Var.q1);
                        if (view instanceof wnb) {
                            ((wnb) view).getCheckBox().c(dq2Var.q1, true);
                            return;
                        } else {
                            dq2Var.u1.d.g3.O(false);
                            return;
                        }
                    } else if (i5 == 100) {
                        dq2Var.n1.F(1);
                        dq2Var.G1.e();
                        return;
                    } else {
                        Object obj3 = ebcVar.H;
                        if (obj3 instanceof TLRPC.Chat) {
                            TLRPC.Chat chat2 = (TLRPC.Chat) obj3;
                            z = de2.V(chat2);
                            j = -chat2.id;
                            chat = chat2;
                        } else if (obj3 instanceof TLRPC.User) {
                            j = ((TLRPC.User) obj3).id;
                            chat = null;
                        } else {
                            return;
                        }
                        int b2 = mq2.b(dq2Var.a, j);
                        if (b2 != 1 && b2 != 2) {
                            if (b2 == 3) {
                                fy5 fy5Var = new fy5(dq2Var.getContext(), chat, null, dq2Var.t1, dq2Var.J0);
                                fy5Var.s1 = new d41((FrameLayout) dq2Var.b, dq2Var.J0);
                                fy5Var.show();
                                return;
                            } else if (b2 == 4) {
                                d41 d41Var = new d41((FrameLayout) dq2Var.b, dq2Var.J0);
                                if (z) {
                                    i = 2131751863;
                                } else {
                                    i = 2131751860;
                                }
                                ht2.v(null, i, d41Var, 2131624007, 36);
                                return;
                            } else {
                                return;
                            }
                        }
                        if (eVar instanceof zv1) {
                            zv1 zv1Var = (zv1) eVar;
                            TLRPC.Chat chat3 = zv1Var.e;
                            TLRPC.User i6 = zv1Var.i();
                            if ((chat3 != null && chat3.id == (-j)) || (i6 != null && i6.id == j)) {
                                dq2Var.dismiss();
                                return;
                            }
                        }
                        Bundle bundle = new Bundle();
                        if (j > 0) {
                            bundle.putLong("user_id", j);
                        } else {
                            bundle.putLong("chat_id", -j);
                        }
                        if (de2.c0(chat)) {
                            if (de2.a(chat)) {
                                zv1 zv1Var2 = new zv1(bundle);
                                up4.a(zv1Var2, mh7.a(j, ye7.t1(dq2Var.a).Y3.getLong(ow6.n(chat.id, "forumlasttopic"), 1L)));
                                eVar.presentFragment(zv1Var2);
                            } else {
                                eVar.presentFragment(new u2c(bundle));
                            }
                        } else {
                            eVar.presentFragment(new zv1(bundle));
                        }
                        dq2Var.dismiss();
                        return;
                    }
                }
                return;
        }
    }
}
