package defpackage;

import android.view.View;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class tma implements l0a {
    public final uoa a;

    public tma(uoa uoaVar) {
        this.a = uoaVar;
    }

    @Override
    public final boolean B0(int i, View view) {
        TLRPC.UserFull userFull;
        TLRPC.ProfileTab profileTab;
        uoa uoaVar = this.a;
        e eVar = uoaVar.y1;
        if (eVar != null) {
            boolean p0 = uoaVar.p0();
            if (uoa.a0(i, p0) != null) {
                if (p0) {
                    if (oe2.w(5, eVar.getMessagesController().M0(Long.valueOf(uoaVar.g1.id)))) {
                        profileTab = uoaVar.g1.main_tab;
                        if (profileTab != null || (i != uoa.b0(profileTab) && uoaVar.X1 != i)) {
                            dy5 K = dy5.K(eVar, view);
                            K.Z(wtb.b0(pl.M(24.0f), wtb.w0(null, wtb.d6, false)));
                            K.b(2131232801, qf6.M0(2131746336, null), new v84(this, p0, i, (byte) 4), false);
                            K.c0();
                            return true;
                        }
                    }
                } else if (uoaVar.m1 == eVar.getUserConfig().e() && (userFull = uoaVar.h1) != null) {
                    profileTab = userFull.main_tab;
                    if (profileTab != null) {
                    }
                    dy5 K2 = dy5.K(eVar, view);
                    K2.Z(wtb.b0(pl.M(24.0f), wtb.w0(null, wtb.d6, false)));
                    K2.b(2131232801, qf6.M0(2131746336, null), new v84(this, p0, i, (byte) 4), false);
                    K2.c0();
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void a(float f) {
        pna pnaVar;
        int i;
        int i2;
        pna pnaVar2;
        uoa uoaVar = this.a;
        r7 r7Var = uoaVar.q0;
        pna[] pnaVarArr = uoaVar.n0;
        int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i3 != 0 || pnaVarArr[1].getVisibility() == 0) {
            if (uoaVar.k1) {
                pnaVarArr[0].setTranslationX((-f) * pnaVar2.getMeasuredWidth());
                pnaVarArr[1].setTranslationX(pnaVarArr[0].getMeasuredWidth() - (pnaVarArr[0].getMeasuredWidth() * f));
            } else {
                pnaVarArr[0].setTranslationX(pnaVar.getMeasuredWidth() * f);
                pnaVarArr[1].setTranslationX((pnaVarArr[0].getMeasuredWidth() * f) - pnaVarArr[0].getMeasuredWidth());
            }
            uoaVar.X0(uoaVar.getTabProgress());
            float W = uoaVar.W(f);
            uoaVar.s0 = W;
            ImageView imageView = uoaVar.u0;
            int i4 = 4;
            if (W != 0.0f && uoaVar.s() && !uoaVar.n0()) {
                i = 0;
            } else {
                i = 4;
            }
            imageView.setVisibility(i);
            if (r7Var != null && !uoaVar.s()) {
                if (uoaVar.w0()) {
                    i2 = 8;
                } else {
                    i2 = 4;
                }
                uoaVar.setSearchItemVisibility(i2);
                uoaVar.r0 = 0.0f;
            } else {
                uoaVar.r0 = uoaVar.X(f);
                uoaVar.Q1();
            }
            uoaVar.L1(false);
            if (i3 == 0) {
                pna pnaVar3 = pnaVarArr[0];
                pnaVarArr[0] = pnaVarArr[1];
                pnaVarArr[1] = pnaVar3;
                pnaVar3.setVisibility(8);
                if (r7Var != null && uoaVar.A0 == 2) {
                    if (uoaVar.w0()) {
                        i4 = 8;
                    }
                    uoaVar.setSearchItemVisibility(i4);
                }
                uoaVar.A0 = (byte) 0;
                uoaVar.u1();
            }
        }
    }

    @Override
    public final void c(int i, boolean z) {
        uoa uoaVar = this.a;
        pna[] pnaVarArr = uoaVar.n0;
        if (pnaVarArr[0].F == i) {
            return;
        }
        vla vlaVar = uoaVar.c0;
        if (vlaVar != null && i == 8) {
            vlaVar.b.g(1.0f, 0);
        }
        pna pnaVar = pnaVarArr[1];
        pnaVar.F = i;
        pnaVar.setVisibility(0);
        uoaVar.j0();
        uoaVar.E1(true);
        uoaVar.k1 = z;
        uoaVar.W0();
        uoaVar.m(!uoaVar.t0(i));
        uoaVar.L1(true);
    }

    @Override
    public final void e() {
        int a;
        int K0;
        uoa uoaVar = this.a;
        pna[] pnaVarArr = uoaVar.n0;
        int i = pnaVarArr[0].F;
        if (i != 0) {
            if (i != 1 && i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            a = pl.M(58.0f);
                        } else {
                            a = pl.M(60.0f);
                        }
                    }
                } else {
                    a = pl.M(100.0f);
                }
            }
            a = pl.M(56.0f);
        } else {
            a = zoa.a(1);
        }
        pna pnaVar = pnaVarArr[0];
        int i2 = pnaVar.F;
        xla xlaVar = pnaVar.x;
        if (i2 == 0) {
            K0 = (xlaVar.K0() / uoaVar.p1[0]) * a;
        } else {
            K0 = xlaVar.K0() * a;
        }
        if (K0 >= pnaVarArr[0].h.getMeasuredHeight() * 1.2f) {
            e07 e07Var = pnaVarArr[0].E;
            e07Var.b = 1;
            e07Var.n(0, 0, false, false);
            return;
        }
        pnaVarArr[0].h.C0(0);
    }
}
