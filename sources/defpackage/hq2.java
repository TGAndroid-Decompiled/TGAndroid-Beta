package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class hq2 implements kkc, by7, lkc {
    public final byte a;
    public final sq2 b;

    public hq2(sq2 sq2Var, byte b) {
        this.a = b;
        this.b = sq2Var;
    }

    @Override
    public final Boolean h(yfc yfcVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        long j;
        boolean z2;
        boolean z3;
        int i = sq2.L1;
        Object obj = yfcVar.H;
        boolean z4 = obj instanceof TLRPC.Chat;
        sq2 sq2Var = this.b;
        boolean z5 = true;
        if (z4) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            long j2 = -chat.id;
            boolean V = se2.V(chat);
            TLRPC.Chat chat2 = sq2Var.l1;
            if (chat2 != null && (chat.creator || se2.y(27, chat2))) {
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
                boolean v = ijc.v(user);
                TLRPC.Chat chat3 = sq2Var.l1;
                if (chat3 != null && ((user.bot && user.bot_can_edit) || se2.y(27, chat3))) {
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
            sy5 I = sy5.I(sq2Var.c, null, view);
            I.b(2131232095, fg6.M0(2131751873, null), new jn1(sq2Var, z2, z3, j, (byte) 2), true);
            I.Z(sq2Var.q1.d.a1(view, true));
            I.c0();
            return Boolean.valueOf(z5);
        }
        z5 = false;
        return Boolean.valueOf(z5);
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        long j;
        TLRPC.Chat chat;
        int i;
        byte b = this.a;
        sq2 sq2Var = this.b;
        yfc yfcVar = (yfc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        switch (b) {
            case 0:
                sq2Var.B0(yfcVar);
                return;
            case 1:
            default:
                int i2 = sq2.L1;
                sq2Var.y0(yfcVar);
                return;
            case 2:
                int i3 = sq2.L1;
                sq2Var.B0(yfcVar);
                return;
            case 3:
                int i4 = sq2.L1;
                e eVar = sq2Var.p1;
                if (!sq2Var.y0(yfcVar)) {
                    int i5 = yfcVar.d;
                    boolean z = false;
                    if (i5 == 101) {
                        sq2Var.m1 = !sq2Var.m1;
                        qh7.s1(sq2Var.a).t5(sq2Var.k1, sq2Var.m1);
                        if (view instanceof nsb) {
                            ((nsb) view).getCheckBox().c(sq2Var.m1, true);
                            return;
                        } else {
                            sq2Var.q1.d.h3.O(false);
                            return;
                        }
                    } else if (i5 == 100) {
                        sq2Var.j1.E(1);
                        sq2Var.C1.e();
                        return;
                    } else {
                        Object obj3 = yfcVar.H;
                        if (obj3 instanceof TLRPC.Chat) {
                            TLRPC.Chat chat2 = (TLRPC.Chat) obj3;
                            z = se2.V(chat2);
                            j = -chat2.id;
                            chat = chat2;
                        } else if (obj3 instanceof TLRPC.User) {
                            j = ((TLRPC.User) obj3).id;
                            chat = null;
                        } else {
                            return;
                        }
                        int b2 = br2.b(sq2Var.a, j);
                        if (b2 != 1 && b2 != 2) {
                            if (b2 == 3) {
                                v06 v06Var = new v06(sq2Var.getContext(), chat, null, sq2Var.p1, sq2Var.H0);
                                v06Var.o1 = new h41((FrameLayout) sq2Var.b, sq2Var.H0);
                                v06Var.show();
                                return;
                            } else if (b2 == 4) {
                                h41 h41Var = new h41((FrameLayout) sq2Var.b, sq2Var.H0);
                                if (z) {
                                    i = 2131751888;
                                } else {
                                    i = 2131751885;
                                }
                                gu2.u(null, i, h41Var, 2131624007, 36);
                                return;
                            } else {
                                return;
                            }
                        }
                        if (eVar instanceof gw1) {
                            gw1 gw1Var = (gw1) eVar;
                            TLRPC.Chat chat3 = gw1Var.e;
                            TLRPC.User i6 = gw1Var.i();
                            if ((chat3 != null && chat3.id == (-j)) || (i6 != null && i6.id == j)) {
                                sq2Var.dismiss();
                                return;
                            }
                        }
                        Bundle bundle = new Bundle();
                        if (j > 0) {
                            bundle.putLong("user_id", j);
                        } else {
                            bundle.putLong("chat_id", -j);
                        }
                        if (se2.c0(chat)) {
                            if (se2.a(chat)) {
                                gw1 gw1Var2 = new gw1(bundle);
                                vr4.a(gw1Var2, fk7.a(j, qh7.s1(sq2Var.a).a4.getLong(ez6.n(chat.id, "forumlasttopic"), 1L)));
                                eVar.presentFragment(gw1Var2);
                            } else {
                                eVar.presentFragment(new l7c(bundle));
                            }
                        } else {
                            eVar.presentFragment(new gw1(bundle));
                        }
                        sq2Var.dismiss();
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final zad w0(View view, zad zadVar) {
        wad wadVar = zadVar.a;
        uu5 f = wadVar.f(527);
        sq2 sq2Var = this.b;
        sq2Var.J1 = f;
        sq2Var.K1 = wadVar.f(519);
        sq2Var.v1.j(ul.M(56.0f) + sq2Var.J1.b, sq2Var.J1.d, false);
        sq2Var.x1.invalidate();
        return zad.b;
    }
}
