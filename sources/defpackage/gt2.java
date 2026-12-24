package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class gt2 implements iyc, x78, jyc {
    public final byte a;
    public final qt2 b;

    public gt2(qt2 qt2Var, byte b) {
        this.a = b;
        this.b = qt2Var;
    }

    @Override
    public final rqd A1(View view, rqd rqdVar) {
        oqd oqdVar = rqdVar.a;
        b36 f = oqdVar.f(527);
        qt2 qt2Var = this.b;
        qt2Var.M1 = f;
        qt2Var.N1 = oqdVar.f(519);
        qt2Var.y1.j(cn.M(56.0f) + qt2Var.M1.b, qt2Var.M1.d, false);
        qt2Var.A1.invalidate();
        return rqd.b;
    }

    @Override
    public final Boolean e(htc htcVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        long j;
        boolean z2;
        boolean z3;
        int i = qt2.O1;
        Object obj = htcVar.H;
        boolean z4 = obj instanceof TLRPC.Chat;
        qt2 qt2Var = this.b;
        boolean z5 = true;
        if (z4) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            long j2 = -chat.id;
            boolean V = hh2.V(chat);
            TLRPC.Chat chat2 = qt2Var.o1;
            if (chat2 != null && (chat.creator || hh2.y(27, chat2))) {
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
                boolean v = uwc.v(user);
                TLRPC.Chat chat3 = qt2Var.o1;
                if (chat3 != null && ((user.bot && user.bot_can_edit) || hh2.y(27, chat3))) {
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
            g76 I = g76.I(qt2Var.c, null, view);
            I.b(2131232102, xo6.M0(2131751838, null), new ep1(qt2Var, z2, z3, j, (byte) 2), true);
            I.Z(qt2Var.t1.d.c1(view, true));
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
        qt2 qt2Var = this.b;
        htc htcVar = (htc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        switch (b) {
            case 0:
                qt2Var.C0(htcVar);
                return;
            case 1:
            default:
                int i2 = qt2.O1;
                qt2Var.z0(htcVar);
                return;
            case 2:
                int i3 = qt2.O1;
                qt2Var.C0(htcVar);
                return;
            case 3:
                int i4 = qt2.O1;
                e eVar = qt2Var.s1;
                if (!qt2Var.z0(htcVar)) {
                    int i5 = htcVar.d;
                    boolean z = false;
                    if (i5 == 101) {
                        qt2Var.p1 = !qt2Var.p1;
                        pq7.v1(qt2Var.a).x5(qt2Var.n1, qt2Var.p1);
                        if (view instanceof f5c) {
                            ((f5c) view).getCheckBox().c(qt2Var.p1, true);
                            return;
                        } else {
                            qt2Var.t1.d.j3.O(false);
                            return;
                        }
                    } else if (i5 == 100) {
                        qt2Var.m1.E(1);
                        qt2Var.F1.e();
                        return;
                    } else {
                        Object obj3 = htcVar.H;
                        if (obj3 instanceof TLRPC.Chat) {
                            TLRPC.Chat chat2 = (TLRPC.Chat) obj3;
                            z = hh2.V(chat2);
                            j = -chat2.id;
                            chat = chat2;
                        } else if (obj3 instanceof TLRPC.User) {
                            j = ((TLRPC.User) obj3).id;
                            chat = null;
                        } else {
                            return;
                        }
                        int b2 = zt2.b(qt2Var.a, j);
                        if (b2 != 1 && b2 != 2) {
                            if (b2 == 3) {
                                l96 l96Var = new l96(qt2Var.getContext(), chat, null, qt2Var.s1, qt2Var.K0);
                                l96Var.r1 = new d61((FrameLayout) qt2Var.b, qt2Var.K0);
                                l96Var.show();
                                return;
                            } else if (b2 == 4) {
                                d61 d61Var = new d61((FrameLayout) qt2Var.b, qt2Var.K0);
                                if (z) {
                                    i = 2131751853;
                                } else {
                                    i = 2131751850;
                                }
                                ax2.v(null, i, d61Var, 2131624007, 36);
                                return;
                            } else {
                                return;
                            }
                        }
                        if (eVar instanceof yx1) {
                            yx1 yx1Var = (yx1) eVar;
                            TLRPC.Chat chat3 = yx1Var.e;
                            TLRPC.User j2 = yx1Var.j();
                            if ((chat3 != null && chat3.id == (-j)) || (j2 != null && j2.id == j)) {
                                qt2Var.dismiss();
                                return;
                            }
                        }
                        Bundle bundle = new Bundle();
                        if (j > 0) {
                            bundle.putLong("user_id", j);
                        } else {
                            bundle.putLong("chat_id", -j);
                        }
                        if (hh2.c0(chat)) {
                            if (hh2.a(chat)) {
                                yx1 yx1Var2 = new yx1(bundle);
                                px4.a(yx1Var2, dt7.a(j, pq7.v1(qt2Var.a).d4.getLong(yz6.l(chat.id, "forumlasttopic"), 1L)));
                                eVar.presentFragment(yx1Var2);
                            } else {
                                eVar.presentFragment(new qkc(bundle));
                            }
                        } else {
                            eVar.presentFragment(new yx1(bundle));
                        }
                        qt2Var.dismiss();
                        return;
                    }
                }
                return;
        }
    }
}
