package defpackage;

import android.view.View;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class nqa implements y3a {
    public final qsa a;

    public nqa(qsa qsaVar) {
        this.a = qsaVar;
    }

    @Override
    public final void a(float f) {
        kra kraVar;
        int i;
        int i2;
        kra kraVar2;
        qsa qsaVar = this.a;
        t7 t7Var = qsaVar.q0;
        kra[] kraVarArr = qsaVar.n0;
        int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i3 != 0 || kraVarArr[1].getVisibility() == 0) {
            if (qsaVar.k1) {
                kraVarArr[0].setTranslationX((-f) * kraVar2.getMeasuredWidth());
                kraVarArr[1].setTranslationX(kraVarArr[0].getMeasuredWidth() - (kraVarArr[0].getMeasuredWidth() * f));
            } else {
                kraVarArr[0].setTranslationX(kraVar.getMeasuredWidth() * f);
                kraVarArr[1].setTranslationX((kraVarArr[0].getMeasuredWidth() * f) - kraVarArr[0].getMeasuredWidth());
            }
            qsaVar.X0(qsaVar.getTabProgress());
            float W = qsaVar.W(f);
            qsaVar.s0 = W;
            ImageView imageView = qsaVar.u0;
            int i4 = 4;
            if (W != 0.0f && qsaVar.s() && !qsaVar.n0()) {
                i = 0;
            } else {
                i = 4;
            }
            imageView.setVisibility(i);
            if (t7Var != null && !qsaVar.s()) {
                if (qsaVar.w0()) {
                    i2 = 8;
                } else {
                    i2 = 4;
                }
                qsaVar.setSearchItemVisibility(i2);
                qsaVar.r0 = 0.0f;
            } else {
                qsaVar.r0 = qsaVar.X(f);
                qsaVar.Q1();
            }
            qsaVar.L1(false);
            if (i3 == 0) {
                kra kraVar3 = kraVarArr[0];
                kraVarArr[0] = kraVarArr[1];
                kraVarArr[1] = kraVar3;
                kraVar3.setVisibility(8);
                if (t7Var != null && qsaVar.A0 == 2) {
                    if (qsaVar.w0()) {
                        i4 = 8;
                    }
                    qsaVar.setSearchItemVisibility(i4);
                }
                qsaVar.A0 = (byte) 0;
                qsaVar.u1();
            }
        }
    }

    @Override
    public final void c(int i, boolean z) {
        qsa qsaVar = this.a;
        kra[] kraVarArr = qsaVar.n0;
        if (kraVarArr[0].F == i) {
            return;
        }
        ppa ppaVar = qsaVar.c0;
        if (ppaVar != null && i == 8) {
            ppaVar.b.h(1.0f, 0);
        }
        kra kraVar = kraVarArr[1];
        kraVar.F = i;
        kraVar.setVisibility(0);
        qsaVar.j0();
        qsaVar.E1(true);
        qsaVar.k1 = z;
        qsaVar.W0();
        qsaVar.m(!qsaVar.t0(i));
        qsaVar.L1(true);
    }

    @Override
    public final void d() {
        int a;
        int K0;
        qsa qsaVar = this.a;
        kra[] kraVarArr = qsaVar.n0;
        int i = kraVarArr[0].F;
        if (i != 0) {
            if (i != 1 && i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            a = bm.M(58.0f);
                        } else {
                            a = bm.M(60.0f);
                        }
                    }
                } else {
                    a = bm.M(100.0f);
                }
            }
            a = bm.M(56.0f);
        } else {
            a = usa.a(1);
        }
        kra kraVar = kraVarArr[0];
        int i2 = kraVar.F;
        rpa rpaVar = kraVar.x;
        if (i2 == 0) {
            K0 = (rpaVar.K0() / qsaVar.p1[0]) * a;
        } else {
            K0 = rpaVar.K0() * a;
        }
        if (K0 >= kraVarArr[0].h.getMeasuredHeight() * 1.2f) {
            k27 k27Var = kraVarArr[0].E;
            k27Var.b = 1;
            k27Var.d(0, 0, false, false);
            return;
        }
        kraVarArr[0].h.D0(0);
    }

    @Override
    public final boolean o2(int i, View view) {
        TLRPC.UserFull userFull;
        TLRPC.ProfileTab profileTab;
        qsa qsaVar = this.a;
        e eVar = qsaVar.y1;
        if (eVar != null) {
            boolean p0 = qsaVar.p0();
            if (qsa.a0(i, p0) != null) {
                if (p0) {
                    if (bf2.w(5, eVar.getMessagesController().M0(Long.valueOf(qsaVar.g1.id)))) {
                        profileTab = qsaVar.g1.main_tab;
                        if (profileTab != null || (i != qsa.b0(profileTab) && qsaVar.X1 != i)) {
                            s06 K = s06.K(eVar, view);
                            K.Z(cyb.Y(bm.M(24.0f), cyb.r0(qsaVar.I1)));
                            K.b(2131232808, hi6.M0(2131746264, null), new r94(this, p0, i, (byte) 4), false);
                            K.c0();
                            return true;
                        }
                    }
                } else if (qsaVar.m1 == eVar.getUserConfig().e() && (userFull = qsaVar.h1) != null) {
                    profileTab = userFull.main_tab;
                    if (profileTab != null) {
                    }
                    s06 K2 = s06.K(eVar, view);
                    K2.Z(cyb.Y(bm.M(24.0f), cyb.r0(qsaVar.I1)));
                    K2.b(2131232808, hi6.M0(2131746264, null), new r94(this, p0, i, (byte) 4), false);
                    K2.c0();
                    return true;
                }
            }
        }
        return false;
    }
}
