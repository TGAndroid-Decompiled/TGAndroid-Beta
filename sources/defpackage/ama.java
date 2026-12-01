package defpackage;

import android.view.View;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ama implements rz9 {
    public final coa a;

    public ama(coa coaVar) {
        this.a = coaVar;
    }

    @Override
    public final void a(float f) {
        wma wmaVar;
        int i;
        int i2;
        wma wmaVar2;
        coa coaVar = this.a;
        r7 r7Var = coaVar.q0;
        wma[] wmaVarArr = coaVar.n0;
        int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i3 != 0 || wmaVarArr[1].getVisibility() == 0) {
            if (coaVar.k1) {
                wmaVarArr[0].setTranslationX((-f) * wmaVar2.getMeasuredWidth());
                wmaVarArr[1].setTranslationX(wmaVarArr[0].getMeasuredWidth() - (wmaVarArr[0].getMeasuredWidth() * f));
            } else {
                wmaVarArr[0].setTranslationX(wmaVar.getMeasuredWidth() * f);
                wmaVarArr[1].setTranslationX((wmaVarArr[0].getMeasuredWidth() * f) - wmaVarArr[0].getMeasuredWidth());
            }
            coaVar.T0(coaVar.getTabProgress());
            float U = coaVar.U(f);
            coaVar.s0 = U;
            ImageView imageView = coaVar.u0;
            int i4 = 4;
            if (U != 0.0f && coaVar.q() && !coaVar.k0()) {
                i = 0;
            } else {
                i = 4;
            }
            imageView.setVisibility(i);
            if (r7Var != null && !coaVar.q()) {
                if (coaVar.s0()) {
                    i2 = 8;
                } else {
                    i2 = 4;
                }
                coaVar.setSearchItemVisibility(i2);
                coaVar.r0 = 0.0f;
            } else {
                coaVar.r0 = coaVar.V(f);
                coaVar.L1();
            }
            coaVar.G1(false);
            if (i3 == 0) {
                wma wmaVar3 = wmaVarArr[0];
                wmaVarArr[0] = wmaVarArr[1];
                wmaVarArr[1] = wmaVar3;
                wmaVar3.setVisibility(8);
                if (r7Var != null && coaVar.A0 == 2) {
                    if (coaVar.s0()) {
                        i4 = 8;
                    }
                    coaVar.setSearchItemVisibility(i4);
                }
                coaVar.A0 = (byte) 0;
                coaVar.q1();
            }
        }
    }

    @Override
    public final void c(int i, boolean z) {
        coa coaVar = this.a;
        wma[] wmaVarArr = coaVar.n0;
        if (wmaVarArr[0].F == i) {
            return;
        }
        cla claVar = coaVar.c0;
        if (claVar != null && i == 8) {
            claVar.b.g(1.0f, 0);
        }
        wma wmaVar = wmaVarArr[1];
        wmaVar.F = i;
        wmaVar.setVisibility(0);
        coaVar.g0();
        coaVar.z1(true);
        coaVar.k1 = z;
        coaVar.S0();
        coaVar.j(!coaVar.p0(i));
        coaVar.G1(true);
    }

    @Override
    public final void e() {
        int a;
        int K0;
        coa coaVar = this.a;
        wma[] wmaVarArr = coaVar.n0;
        int i = wmaVarArr[0].F;
        if (i != 0) {
            if (i != 1 && i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            a = gl.M(58.0f);
                        } else {
                            a = gl.M(60.0f);
                        }
                    }
                } else {
                    a = gl.M(100.0f);
                }
            }
            a = gl.M(56.0f);
        } else {
            a = goa.a(1);
        }
        wma wmaVar = wmaVarArr[0];
        int i2 = wmaVar.F;
        ela elaVar = wmaVar.x;
        if (i2 == 0) {
            K0 = (elaVar.K0() / coaVar.p1[0]) * a;
        } else {
            K0 = elaVar.K0() * a;
        }
        if (K0 >= wmaVarArr[0].h.getMeasuredHeight() * 1.2f) {
            kz6 kz6Var = wmaVarArr[0].E;
            kz6Var.b = 1;
            kz6Var.n(0, 0, false, false);
            return;
        }
        wmaVarArr[0].h.C0(0);
    }

    @Override
    public final boolean w0(int i, View view) {
        TLRPC.UserFull userFull;
        TLRPC.ProfileTab profileTab;
        coa coaVar = this.a;
        e eVar = coaVar.y1;
        if (eVar != null) {
            boolean m0 = coaVar.m0();
            if (coa.Y(i, m0) != null) {
                if (m0) {
                    if (ae2.w(5, eVar.getMessagesController().M0(Long.valueOf(coaVar.g1.id)))) {
                        profileTab = coaVar.g1.main_tab;
                        if (profileTab != null || (i != coa.Z(profileTab) && coaVar.V1 != i)) {
                            hx5 K = hx5.K(eVar, view);
                            K.Z(zsb.b0(gl.M(24.0f), zsb.w0(null, zsb.d6, false)));
                            K.b(2131232800, ue6.M0(2131746341, null), new z74(this, m0, i, (byte) 4), false);
                            K.c0();
                            return true;
                        }
                    }
                } else if (coaVar.m1 == eVar.getUserConfig().e() && (userFull = coaVar.h1) != null) {
                    profileTab = userFull.main_tab;
                    if (profileTab != null) {
                    }
                    hx5 K2 = hx5.K(eVar, view);
                    K2.Z(zsb.b0(gl.M(24.0f), zsb.w0(null, zsb.d6, false)));
                    K2.b(2131232800, ue6.M0(2131746341, null), new z74(this, m0, i, (byte) 4), false);
                    K2.c0();
                    return true;
                }
            }
        }
        return false;
    }
}
