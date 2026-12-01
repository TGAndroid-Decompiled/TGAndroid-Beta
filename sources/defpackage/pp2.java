package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class pp2 implements thc, vv7, uhc {
    public final byte a;
    public final aq2 b;

    public pp2(aq2 aq2Var, byte b) {
        this.a = b;
        this.b = aq2Var;
    }

    @Override
    public final Boolean e(hdc hdcVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        long j;
        boolean z2;
        boolean z3;
        int i = aq2.L1;
        Object obj = hdcVar.H;
        boolean z4 = obj instanceof TLRPC.Chat;
        aq2 aq2Var = this.b;
        boolean z5 = true;
        if (z4) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            long j2 = -chat.id;
            boolean V = ae2.V(chat);
            TLRPC.Chat chat2 = aq2Var.l1;
            if (chat2 != null && (chat.creator || ae2.y(27, chat2))) {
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
                boolean v = rgc.v(user);
                TLRPC.Chat chat3 = aq2Var.l1;
                if (chat3 != null && ((user.bot && user.bot_can_edit) || ae2.y(27, chat3))) {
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
            hx5 I = hx5.I(aq2Var.c, null, view);
            I.b(2131232095, ue6.M0(2131751872, null), new qm1(aq2Var, z2, z3, j, (byte) 2), true);
            I.Z(aq2Var.q1.d.Z0(view, true));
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
        aq2 aq2Var = this.b;
        hdc hdcVar = (hdc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        switch (b) {
            case 0:
                aq2Var.B0(hdcVar);
                return;
            case 1:
            default:
                int i2 = aq2.L1;
                aq2Var.y0(hdcVar);
                return;
            case 2:
                int i3 = aq2.L1;
                aq2Var.B0(hdcVar);
                return;
            case 3:
                int i4 = aq2.L1;
                e eVar = aq2Var.p1;
                if (!aq2Var.y0(hdcVar)) {
                    int i5 = hdcVar.d;
                    boolean z = false;
                    if (i5 == 101) {
                        aq2Var.m1 = !aq2Var.m1;
                        fg7.s1(aq2Var.a).s5(aq2Var.k1, aq2Var.m1);
                        if (view instanceof aqb) {
                            ((aqb) view).getCheckBox().c(aq2Var.m1, true);
                            return;
                        } else {
                            aq2Var.q1.d.g3.O(false);
                            return;
                        }
                    } else if (i5 == 100) {
                        aq2Var.j1.E(1);
                        aq2Var.C1.e();
                        return;
                    } else {
                        Object obj3 = hdcVar.H;
                        if (obj3 instanceof TLRPC.Chat) {
                            TLRPC.Chat chat2 = (TLRPC.Chat) obj3;
                            z = ae2.V(chat2);
                            j = -chat2.id;
                            chat = chat2;
                        } else if (obj3 instanceof TLRPC.User) {
                            j = ((TLRPC.User) obj3).id;
                            chat = null;
                        } else {
                            return;
                        }
                        int b2 = jq2.b(aq2Var.a, j);
                        if (b2 != 1 && b2 != 2) {
                            if (b2 == 3) {
                                lz5 lz5Var = new lz5(aq2Var.getContext(), chat, null, aq2Var.p1, aq2Var.H0);
                                lz5Var.o1 = new p31((FrameLayout) aq2Var.b, aq2Var.H0);
                                lz5Var.show();
                                return;
                            } else if (b2 == 4) {
                                p31 p31Var = new p31((FrameLayout) aq2Var.b, aq2Var.H0);
                                if (z) {
                                    i = 2131751887;
                                } else {
                                    i = 2131751884;
                                }
                                et2.u(null, i, p31Var, 2131624007, 36);
                                return;
                            } else {
                                return;
                            }
                        }
                        if (eVar instanceof ov1) {
                            ov1 ov1Var = (ov1) eVar;
                            TLRPC.Chat chat3 = ov1Var.e;
                            TLRPC.User i6 = ov1Var.i();
                            if ((chat3 != null && chat3.id == (-j)) || (i6 != null && i6.id == j)) {
                                aq2Var.dismiss();
                                return;
                            }
                        }
                        Bundle bundle = new Bundle();
                        if (j > 0) {
                            bundle.putLong("user_id", j);
                        } else {
                            bundle.putLong("chat_id", -j);
                        }
                        if (ae2.c0(chat)) {
                            if (ae2.a(chat)) {
                                ov1 ov1Var2 = new ov1(bundle);
                                qq4.a(ov1Var2, ui7.a(j, fg7.s1(aq2Var.a).Y3.getLong(rw6.n(chat.id, "forumlasttopic"), 1L)));
                                eVar.presentFragment(ov1Var2);
                            } else {
                                eVar.presentFragment(new y4c(bundle));
                            }
                        } else {
                            eVar.presentFragment(new ov1(bundle));
                        }
                        aq2Var.dismiss();
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final f8d q0(View view, f8d f8dVar) {
        c8d c8dVar = f8dVar.a;
        kt5 f = c8dVar.f(527);
        aq2 aq2Var = this.b;
        aq2Var.J1 = f;
        aq2Var.K1 = c8dVar.f(519);
        aq2Var.v1.j(gl.M(56.0f) + aq2Var.J1.b, aq2Var.J1.d, false);
        aq2Var.x1.invalidate();
        return f8d.b;
    }
}
