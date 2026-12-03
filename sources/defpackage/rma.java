package defpackage;

import android.view.View;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class rma implements k0a {
    public final toa a;

    public rma(toa toaVar) {
        this.a = toaVar;
    }

    @Override
    public final boolean B0(int i, View view) {
        TLRPC.UserFull userFull;
        TLRPC.ProfileTab profileTab;
        toa toaVar = this.a;
        e eVar = toaVar.y1;
        if (eVar != null) {
            boolean m0 = toaVar.m0();
            if (toa.Y(i, m0) != null) {
                if (m0) {
                    if (ne2.w(5, eVar.getMessagesController().M0(Long.valueOf(toaVar.g1.id)))) {
                        profileTab = toaVar.g1.main_tab;
                        if (profileTab != null || (i != toa.Z(profileTab) && toaVar.V1 != i)) {
                            by5 K = by5.K(eVar, view);
                            K.Z(wtb.b0(ol.M(24.0f), wtb.w0(null, wtb.d6, false)));
                            K.b(2131232801, of6.M0(2131746336, null), new u84(this, m0, i, (byte) 4), false);
                            K.c0();
                            return true;
                        }
                    }
                } else if (toaVar.m1 == eVar.getUserConfig().e() && (userFull = toaVar.h1) != null) {
                    profileTab = userFull.main_tab;
                    if (profileTab != null) {
                    }
                    by5 K2 = by5.K(eVar, view);
                    K2.Z(wtb.b0(ol.M(24.0f), wtb.w0(null, wtb.d6, false)));
                    K2.b(2131232801, of6.M0(2131746336, null), new u84(this, m0, i, (byte) 4), false);
                    K2.c0();
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void a(float f) {
        nna nnaVar;
        int i;
        int i2;
        nna nnaVar2;
        toa toaVar = this.a;
        r7 r7Var = toaVar.q0;
        nna[] nnaVarArr = toaVar.n0;
        int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i3 != 0 || nnaVarArr[1].getVisibility() == 0) {
            if (toaVar.k1) {
                nnaVarArr[0].setTranslationX((-f) * nnaVar2.getMeasuredWidth());
                nnaVarArr[1].setTranslationX(nnaVarArr[0].getMeasuredWidth() - (nnaVarArr[0].getMeasuredWidth() * f));
            } else {
                nnaVarArr[0].setTranslationX(nnaVar.getMeasuredWidth() * f);
                nnaVarArr[1].setTranslationX((nnaVarArr[0].getMeasuredWidth() * f) - nnaVarArr[0].getMeasuredWidth());
            }
            toaVar.T0(toaVar.getTabProgress());
            float U = toaVar.U(f);
            toaVar.s0 = U;
            ImageView imageView = toaVar.u0;
            int i4 = 4;
            if (U != 0.0f && toaVar.q() && !toaVar.k0()) {
                i = 0;
            } else {
                i = 4;
            }
            imageView.setVisibility(i);
            if (r7Var != null && !toaVar.q()) {
                if (toaVar.s0()) {
                    i2 = 8;
                } else {
                    i2 = 4;
                }
                toaVar.setSearchItemVisibility(i2);
                toaVar.r0 = 0.0f;
            } else {
                toaVar.r0 = toaVar.V(f);
                toaVar.L1();
            }
            toaVar.G1(false);
            if (i3 == 0) {
                nna nnaVar3 = nnaVarArr[0];
                nnaVarArr[0] = nnaVarArr[1];
                nnaVarArr[1] = nnaVar3;
                nnaVar3.setVisibility(8);
                if (r7Var != null && toaVar.A0 == 2) {
                    if (toaVar.s0()) {
                        i4 = 8;
                    }
                    toaVar.setSearchItemVisibility(i4);
                }
                toaVar.A0 = (byte) 0;
                toaVar.q1();
            }
        }
    }

    @Override
    public final void c(int i, boolean z) {
        toa toaVar = this.a;
        nna[] nnaVarArr = toaVar.n0;
        if (nnaVarArr[0].F == i) {
            return;
        }
        tla tlaVar = toaVar.c0;
        if (tlaVar != null && i == 8) {
            tlaVar.b.g(1.0f, 0);
        }
        nna nnaVar = nnaVarArr[1];
        nnaVar.F = i;
        nnaVar.setVisibility(0);
        toaVar.g0();
        toaVar.z1(true);
        toaVar.k1 = z;
        toaVar.S0();
        toaVar.j(!toaVar.p0(i));
        toaVar.G1(true);
    }

    @Override
    public final void e() {
        int a;
        int K0;
        toa toaVar = this.a;
        nna[] nnaVarArr = toaVar.n0;
        int i = nnaVarArr[0].F;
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
            a = yoa.a(1);
        }
        nna nnaVar = nnaVarArr[0];
        int i2 = nnaVar.F;
        vla vlaVar = nnaVar.x;
        if (i2 == 0) {
            K0 = (vlaVar.K0() / toaVar.p1[0]) * a;
        } else {
            K0 = vlaVar.K0() * a;
        }
        if (K0 >= nnaVarArr[0].h.getMeasuredHeight() * 1.2f) {
            d07 d07Var = nnaVarArr[0].E;
            d07Var.b = 1;
            d07Var.o(0, 0, false, false);
            return;
        }
        nnaVarArr[0].h.C0(0);
    }
}
