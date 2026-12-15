package defpackage;

import android.view.View;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class qqa implements b4a {
    public final tsa a;

    public qqa(tsa tsaVar) {
        this.a = tsaVar;
    }

    @Override
    public final void a(float f) {
        nra nraVar;
        int i;
        int i2;
        nra nraVar2;
        tsa tsaVar = this.a;
        t7 t7Var = tsaVar.q0;
        nra[] nraVarArr = tsaVar.n0;
        int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i3 != 0 || nraVarArr[1].getVisibility() == 0) {
            if (tsaVar.k1) {
                nraVarArr[0].setTranslationX((-f) * nraVar2.getMeasuredWidth());
                nraVarArr[1].setTranslationX(nraVarArr[0].getMeasuredWidth() - (nraVarArr[0].getMeasuredWidth() * f));
            } else {
                nraVarArr[0].setTranslationX(nraVar.getMeasuredWidth() * f);
                nraVarArr[1].setTranslationX((nraVarArr[0].getMeasuredWidth() * f) - nraVarArr[0].getMeasuredWidth());
            }
            tsaVar.X0(tsaVar.getTabProgress());
            float W = tsaVar.W(f);
            tsaVar.s0 = W;
            ImageView imageView = tsaVar.u0;
            int i4 = 4;
            if (W != 0.0f && tsaVar.s() && !tsaVar.n0()) {
                i = 0;
            } else {
                i = 4;
            }
            imageView.setVisibility(i);
            if (t7Var != null && !tsaVar.s()) {
                if (tsaVar.w0()) {
                    i2 = 8;
                } else {
                    i2 = 4;
                }
                tsaVar.setSearchItemVisibility(i2);
                tsaVar.r0 = 0.0f;
            } else {
                tsaVar.r0 = tsaVar.X(f);
                tsaVar.Q1();
            }
            tsaVar.L1(false);
            if (i3 == 0) {
                nra nraVar3 = nraVarArr[0];
                nraVarArr[0] = nraVarArr[1];
                nraVarArr[1] = nraVar3;
                nraVar3.setVisibility(8);
                if (t7Var != null && tsaVar.A0 == 2) {
                    if (tsaVar.w0()) {
                        i4 = 8;
                    }
                    tsaVar.setSearchItemVisibility(i4);
                }
                tsaVar.A0 = (byte) 0;
                tsaVar.u1();
            }
        }
    }

    @Override
    public final void c(int i, boolean z) {
        tsa tsaVar = this.a;
        nra[] nraVarArr = tsaVar.n0;
        if (nraVarArr[0].F == i) {
            return;
        }
        spa spaVar = tsaVar.c0;
        if (spaVar != null && i == 8) {
            spaVar.b.h(1.0f, 0);
        }
        nra nraVar = nraVarArr[1];
        nraVar.F = i;
        nraVar.setVisibility(0);
        tsaVar.j0();
        tsaVar.E1(true);
        tsaVar.k1 = z;
        tsaVar.W0();
        tsaVar.m(!tsaVar.t0(i));
        tsaVar.L1(true);
    }

    @Override
    public final void d() {
        int a;
        int K0;
        tsa tsaVar = this.a;
        nra[] nraVarArr = tsaVar.n0;
        int i = nraVarArr[0].F;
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
            a = xsa.a(1);
        }
        nra nraVar = nraVarArr[0];
        int i2 = nraVar.F;
        upa upaVar = nraVar.x;
        if (i2 == 0) {
            K0 = (upaVar.K0() / tsaVar.p1[0]) * a;
        } else {
            K0 = upaVar.K0() * a;
        }
        if (K0 >= nraVarArr[0].h.getMeasuredHeight() * 1.2f) {
            n27 n27Var = nraVarArr[0].E;
            n27Var.b = 1;
            n27Var.d(0, 0, false, false);
            return;
        }
        nraVarArr[0].h.D0(0);
    }

    @Override
    public final boolean o2(int i, View view) {
        TLRPC.UserFull userFull;
        TLRPC.ProfileTab profileTab;
        tsa tsaVar = this.a;
        e eVar = tsaVar.y1;
        if (eVar != null) {
            boolean p0 = tsaVar.p0();
            if (tsa.a0(i, p0) != null) {
                if (p0) {
                    if (bf2.w(5, eVar.getMessagesController().M0(Long.valueOf(tsaVar.g1.id)))) {
                        profileTab = tsaVar.g1.main_tab;
                        if (profileTab != null || (i != tsa.b0(profileTab) && tsaVar.X1 != i)) {
                            v06 K = v06.K(eVar, view);
                            K.Z(gyb.Y(bm.M(24.0f), gyb.r0(tsaVar.I1)));
                            K.b(2131232808, ki6.M0(2131746264, null), new s94(this, p0, i, (byte) 4), false);
                            K.c0();
                            return true;
                        }
                    }
                } else if (tsaVar.m1 == eVar.getUserConfig().e() && (userFull = tsaVar.h1) != null) {
                    profileTab = userFull.main_tab;
                    if (profileTab != null) {
                    }
                    v06 K2 = v06.K(eVar, view);
                    K2.Z(gyb.Y(bm.M(24.0f), gyb.r0(tsaVar.I1)));
                    K2.b(2131232808, ki6.M0(2131746264, null), new s94(this, p0, i, (byte) 4), false);
                    K2.c0();
                    return true;
                }
            }
        }
        return false;
    }
}
