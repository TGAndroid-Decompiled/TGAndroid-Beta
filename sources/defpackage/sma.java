package defpackage;

import android.view.View;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class sma implements l0a {
    public final uoa a;

    public sma(uoa uoaVar) {
        this.a = uoaVar;
    }

    @Override
    public final boolean B0(int i, View view) {
        TLRPC.UserFull userFull;
        TLRPC.ProfileTab profileTab;
        uoa uoaVar = this.a;
        e eVar = uoaVar.y1;
        if (eVar != null) {
            boolean m0 = uoaVar.m0();
            if (uoa.Y(i, m0) != null) {
                if (m0) {
                    if (ne2.w(5, eVar.getMessagesController().M0(Long.valueOf(uoaVar.g1.id)))) {
                        profileTab = uoaVar.g1.main_tab;
                        if (profileTab != null || (i != uoa.Z(profileTab) && uoaVar.V1 != i)) {
                            cy5 K = cy5.K(eVar, view);
                            K.Z(xtb.b0(ol.M(24.0f), xtb.w0(null, xtb.d6, false)));
                            K.b(2131232801, pf6.M0(2131746336, null), new u84(this, m0, i, (byte) 4), false);
                            K.c0();
                            return true;
                        }
                    }
                } else if (uoaVar.m1 == eVar.getUserConfig().e() && (userFull = uoaVar.h1) != null) {
                    profileTab = userFull.main_tab;
                    if (profileTab != null) {
                    }
                    cy5 K2 = cy5.K(eVar, view);
                    K2.Z(xtb.b0(ol.M(24.0f), xtb.w0(null, xtb.d6, false)));
                    K2.b(2131232801, pf6.M0(2131746336, null), new u84(this, m0, i, (byte) 4), false);
                    K2.c0();
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void a(float f) {
        ona onaVar;
        int i;
        int i2;
        ona onaVar2;
        uoa uoaVar = this.a;
        r7 r7Var = uoaVar.q0;
        ona[] onaVarArr = uoaVar.n0;
        int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i3 != 0 || onaVarArr[1].getVisibility() == 0) {
            if (uoaVar.k1) {
                onaVarArr[0].setTranslationX((-f) * onaVar2.getMeasuredWidth());
                onaVarArr[1].setTranslationX(onaVarArr[0].getMeasuredWidth() - (onaVarArr[0].getMeasuredWidth() * f));
            } else {
                onaVarArr[0].setTranslationX(onaVar.getMeasuredWidth() * f);
                onaVarArr[1].setTranslationX((onaVarArr[0].getMeasuredWidth() * f) - onaVarArr[0].getMeasuredWidth());
            }
            uoaVar.T0(uoaVar.getTabProgress());
            float U = uoaVar.U(f);
            uoaVar.s0 = U;
            ImageView imageView = uoaVar.u0;
            int i4 = 4;
            if (U != 0.0f && uoaVar.q() && !uoaVar.k0()) {
                i = 0;
            } else {
                i = 4;
            }
            imageView.setVisibility(i);
            if (r7Var != null && !uoaVar.q()) {
                if (uoaVar.s0()) {
                    i2 = 8;
                } else {
                    i2 = 4;
                }
                uoaVar.setSearchItemVisibility(i2);
                uoaVar.r0 = 0.0f;
            } else {
                uoaVar.r0 = uoaVar.V(f);
                uoaVar.L1();
            }
            uoaVar.G1(false);
            if (i3 == 0) {
                ona onaVar3 = onaVarArr[0];
                onaVarArr[0] = onaVarArr[1];
                onaVarArr[1] = onaVar3;
                onaVar3.setVisibility(8);
                if (r7Var != null && uoaVar.A0 == 2) {
                    if (uoaVar.s0()) {
                        i4 = 8;
                    }
                    uoaVar.setSearchItemVisibility(i4);
                }
                uoaVar.A0 = (byte) 0;
                uoaVar.q1();
            }
        }
    }

    @Override
    public final void c(int i, boolean z) {
        uoa uoaVar = this.a;
        ona[] onaVarArr = uoaVar.n0;
        if (onaVarArr[0].F == i) {
            return;
        }
        ula ulaVar = uoaVar.c0;
        if (ulaVar != null && i == 8) {
            ulaVar.b.g(1.0f, 0);
        }
        ona onaVar = onaVarArr[1];
        onaVar.F = i;
        onaVar.setVisibility(0);
        uoaVar.g0();
        uoaVar.z1(true);
        uoaVar.k1 = z;
        uoaVar.S0();
        uoaVar.j(!uoaVar.p0(i));
        uoaVar.G1(true);
    }

    @Override
    public final void e() {
        int a;
        int K0;
        uoa uoaVar = this.a;
        ona[] onaVarArr = uoaVar.n0;
        int i = onaVarArr[0].F;
        if (i != 0) {
            if (i != 1 && i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            a = ol.M(58.0f);
                        } else {
                            a = ol.M(60.0f);
                        }
                    }
                } else {
                    a = ol.M(100.0f);
                }
            }
            a = ol.M(56.0f);
        } else {
            a = zoa.a(1);
        }
        ona onaVar = onaVarArr[0];
        int i2 = onaVar.F;
        wla wlaVar = onaVar.x;
        if (i2 == 0) {
            K0 = (wlaVar.K0() / uoaVar.p1[0]) * a;
        } else {
            K0 = wlaVar.K0() * a;
        }
        if (K0 >= onaVarArr[0].h.getMeasuredHeight() * 1.2f) {
            e07 e07Var = onaVarArr[0].E;
            e07Var.b = 1;
            e07Var.o(0, 0, false, false);
            return;
        }
        onaVarArr[0].h.C0(0);
    }
}
