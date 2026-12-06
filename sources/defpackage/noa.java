package defpackage;

import android.view.View;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class noa implements d2a {
    public final oqa a;

    public noa(oqa oqaVar) {
        this.a = oqaVar;
    }

    @Override
    public final boolean U(int i, View view) {
        TLRPC.UserFull userFull;
        TLRPC.ProfileTab profileTab;
        oqa oqaVar = this.a;
        e eVar = oqaVar.y1;
        if (eVar != null) {
            boolean p0 = oqaVar.p0();
            if (oqa.a0(i, p0) != null) {
                if (p0) {
                    if (se2.w(5, eVar.getMessagesController().M0(Long.valueOf(oqaVar.g1.id)))) {
                        profileTab = oqaVar.g1.main_tab;
                        if (profileTab != null || (i != oqa.b0(profileTab) && oqaVar.X1 != i)) {
                            sy5 K = sy5.K(eVar, view);
                            K.Z(svb.b0(ul.M(24.0f), svb.t0(oqaVar.I1)));
                            K.b(2131232805, fg6.M0(2131746297, null), new y84(this, p0, i, (byte) 4), false);
                            K.c0();
                            return true;
                        }
                    }
                } else if (oqaVar.m1 == eVar.getUserConfig().e() && (userFull = oqaVar.h1) != null) {
                    profileTab = userFull.main_tab;
                    if (profileTab != null) {
                    }
                    sy5 K2 = sy5.K(eVar, view);
                    K2.Z(svb.b0(ul.M(24.0f), svb.t0(oqaVar.I1)));
                    K2.b(2131232805, fg6.M0(2131746297, null), new y84(this, p0, i, (byte) 4), false);
                    K2.c0();
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void a(float f) {
        jpa jpaVar;
        int i;
        int i2;
        jpa jpaVar2;
        oqa oqaVar = this.a;
        t7 t7Var = oqaVar.q0;
        jpa[] jpaVarArr = oqaVar.n0;
        int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i3 != 0 || jpaVarArr[1].getVisibility() == 0) {
            if (oqaVar.k1) {
                jpaVarArr[0].setTranslationX((-f) * jpaVar2.getMeasuredWidth());
                jpaVarArr[1].setTranslationX(jpaVarArr[0].getMeasuredWidth() - (jpaVarArr[0].getMeasuredWidth() * f));
            } else {
                jpaVarArr[0].setTranslationX(jpaVar.getMeasuredWidth() * f);
                jpaVarArr[1].setTranslationX((jpaVarArr[0].getMeasuredWidth() * f) - jpaVarArr[0].getMeasuredWidth());
            }
            oqaVar.X0(oqaVar.getTabProgress());
            float W = oqaVar.W(f);
            oqaVar.s0 = W;
            ImageView imageView = oqaVar.u0;
            int i4 = 4;
            if (W != 0.0f && oqaVar.r() && !oqaVar.n0()) {
                i = 0;
            } else {
                i = 4;
            }
            imageView.setVisibility(i);
            if (t7Var != null && !oqaVar.r()) {
                if (oqaVar.w0()) {
                    i2 = 8;
                } else {
                    i2 = 4;
                }
                oqaVar.setSearchItemVisibility(i2);
                oqaVar.r0 = 0.0f;
            } else {
                oqaVar.r0 = oqaVar.X(f);
                oqaVar.Q1();
            }
            oqaVar.L1(false);
            if (i3 == 0) {
                jpa jpaVar3 = jpaVarArr[0];
                jpaVarArr[0] = jpaVarArr[1];
                jpaVarArr[1] = jpaVar3;
                jpaVar3.setVisibility(8);
                if (t7Var != null && oqaVar.A0 == 2) {
                    if (oqaVar.w0()) {
                        i4 = 8;
                    }
                    oqaVar.setSearchItemVisibility(i4);
                }
                oqaVar.A0 = (byte) 0;
                oqaVar.u1();
            }
        }
    }

    @Override
    public final void c(int i, boolean z) {
        oqa oqaVar = this.a;
        jpa[] jpaVarArr = oqaVar.n0;
        if (jpaVarArr[0].F == i) {
            return;
        }
        pna pnaVar = oqaVar.c0;
        if (pnaVar != null && i == 8) {
            pnaVar.b.g(1.0f, 0);
        }
        jpa jpaVar = jpaVarArr[1];
        jpaVar.F = i;
        jpaVar.setVisibility(0);
        oqaVar.j0();
        oqaVar.E1(true);
        oqaVar.k1 = z;
        oqaVar.W0();
        oqaVar.m(!oqaVar.t0(i));
        oqaVar.L1(true);
    }

    @Override
    public final void d() {
        int a;
        int K0;
        oqa oqaVar = this.a;
        jpa[] jpaVarArr = oqaVar.n0;
        int i = jpaVarArr[0].F;
        if (i != 0) {
            if (i != 1 && i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            a = ul.M(58.0f);
                        } else {
                            a = ul.M(60.0f);
                        }
                    }
                } else {
                    a = ul.M(100.0f);
                }
            }
            a = ul.M(56.0f);
        } else {
            a = tqa.a(1);
        }
        jpa jpaVar = jpaVarArr[0];
        int i2 = jpaVar.F;
        rna rnaVar = jpaVar.x;
        if (i2 == 0) {
            K0 = (rnaVar.K0() / oqaVar.p1[0]) * a;
        } else {
            K0 = rnaVar.K0() * a;
        }
        if (K0 >= jpaVarArr[0].h.getMeasuredHeight() * 1.2f) {
            v07 v07Var = jpaVarArr[0].E;
            v07Var.b = 1;
            v07Var.o(0, 0, false, false);
            return;
        }
        jpaVarArr[0].h.C0(0);
    }
}
