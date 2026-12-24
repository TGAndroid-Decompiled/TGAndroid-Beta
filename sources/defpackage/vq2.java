package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class vq2 implements aqc, l18, bqc {
    public final byte a;
    public final gr2 b;

    public vq2(gr2 gr2Var, byte b) {
        this.a = b;
        this.b = gr2Var;
    }

    @Override
    public final bhd N1(View view, bhd bhdVar) {
        ygd ygdVar = bhdVar.a;
        hx5 f = ygdVar.f(527);
        gr2 gr2Var = this.b;
        gr2Var.J1 = f;
        gr2Var.K1 = ygdVar.f(519);
        gr2Var.v1.j(bm.M(56.0f) + gr2Var.J1.b, gr2Var.J1.d, false);
        gr2Var.x1.invalidate();
        return bhd.b;
    }

    @Override
    public final Boolean d(ykc ykcVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        long j;
        boolean z2;
        boolean z3;
        int i = gr2.L1;
        Object obj = ykcVar.H;
        boolean z4 = obj instanceof TLRPC.Chat;
        gr2 gr2Var = this.b;
        boolean z5 = true;
        if (z4) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            long j2 = -chat.id;
            boolean V = bf2.V(chat);
            TLRPC.Chat chat2 = gr2Var.l1;
            if (chat2 != null && (chat.creator || bf2.y(27, chat2))) {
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
                boolean v = moc.v(user);
                TLRPC.Chat chat3 = gr2Var.l1;
                if (chat3 != null && ((user.bot && user.bot_can_edit) || bf2.y(27, chat3))) {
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
            g16 I = g16.I(gr2Var.c, null, view);
            I.b(2131232101, wi6.M0(2131751871, null), new hn1(gr2Var, z2, z3, j, (byte) 2), true);
            I.Z(gr2Var.q1.d.c1(view, true));
            I.c0();
            return Boolean.valueOf(z5);
        }
        z5 = false;
        return Boolean.valueOf(z5);
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        long j;
        TLRPC.Chat chat;
        int i;
        byte b = this.a;
        gr2 gr2Var = this.b;
        ykc ykcVar = (ykc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        switch (b) {
            case 0:
                gr2Var.C0(ykcVar);
                return;
            case 1:
            default:
                int i2 = gr2.L1;
                gr2Var.z0(ykcVar);
                return;
            case 2:
                int i3 = gr2.L1;
                gr2Var.C0(ykcVar);
                return;
            case 3:
                int i4 = gr2.L1;
                e eVar = gr2Var.p1;
                if (!gr2Var.z0(ykcVar)) {
                    int i5 = ykcVar.d;
                    boolean z = false;
                    if (i5 == 101) {
                        gr2Var.m1 = !gr2Var.m1;
                        pk7.u1(gr2Var.a).v5(gr2Var.k1, gr2Var.m1);
                        if (view instanceof jxb) {
                            ((jxb) view).getCheckBox().c(gr2Var.m1, true);
                            return;
                        } else {
                            gr2Var.q1.d.g3.O(false);
                            return;
                        }
                    } else if (i5 == 100) {
                        gr2Var.j1.E(1);
                        gr2Var.C1.e();
                        return;
                    } else {
                        Object obj3 = ykcVar.H;
                        if (obj3 instanceof TLRPC.Chat) {
                            TLRPC.Chat chat2 = (TLRPC.Chat) obj3;
                            z = bf2.V(chat2);
                            j = -chat2.id;
                            chat = chat2;
                        } else if (obj3 instanceof TLRPC.User) {
                            j = ((TLRPC.User) obj3).id;
                            chat = null;
                        } else {
                            return;
                        }
                        int b2 = pr2.b(gr2Var.a, j);
                        if (b2 != 1 && b2 != 2) {
                            if (b2 == 3) {
                                j36 j36Var = new j36(gr2Var.getContext(), chat, null, gr2Var.p1, gr2Var.H0);
                                j36Var.o1 = new j41((FrameLayout) gr2Var.b, gr2Var.H0);
                                j36Var.show();
                                return;
                            } else if (b2 == 4) {
                                j41 j41Var = new j41((FrameLayout) gr2Var.b, gr2Var.H0);
                                if (z) {
                                    i = 2131751886;
                                } else {
                                    i = 2131751883;
                                }
                                xu2.u(null, i, j41Var, 2131624007, 36);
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
                                gr2Var.dismiss();
                                return;
                            }
                        }
                        Bundle bundle = new Bundle();
                        if (j > 0) {
                            bundle.putLong("user_id", j);
                        } else {
                            bundle.putLong("chat_id", -j);
                        }
                        if (bf2.c0(chat)) {
                            if (bf2.a(chat)) {
                                zv1 zv1Var2 = new zv1(bundle);
                                ps4.a(zv1Var2, dn7.a(j, pk7.u1(gr2Var.a).a4.getLong(j47.n(chat.id, "forumlasttopic"), 1L)));
                                eVar.presentFragment(zv1Var2);
                            } else {
                                eVar.presentFragment(new scc(bundle));
                            }
                        } else {
                            eVar.presentFragment(new zv1(bundle));
                        }
                        gr2Var.dismiss();
                        return;
                    }
                }
                return;
        }
    }
}
