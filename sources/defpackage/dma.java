package defpackage;

import android.view.View;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class dma implements uz9 {
    public final eoa a;

    public dma(eoa eoaVar) {
        this.a = eoaVar;
    }

    @Override
    public final void a(float f) {
        zma zmaVar;
        int i;
        int i2;
        zma zmaVar2;
        eoa eoaVar = this.a;
        r7 r7Var = eoaVar.q0;
        zma[] zmaVarArr = eoaVar.n0;
        int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i3 != 0 || zmaVarArr[1].getVisibility() == 0) {
            if (eoaVar.k1) {
                zmaVarArr[0].setTranslationX((-f) * zmaVar2.getMeasuredWidth());
                zmaVarArr[1].setTranslationX(zmaVarArr[0].getMeasuredWidth() - (zmaVarArr[0].getMeasuredWidth() * f));
            } else {
                zmaVarArr[0].setTranslationX(zmaVar.getMeasuredWidth() * f);
                zmaVarArr[1].setTranslationX((zmaVarArr[0].getMeasuredWidth() * f) - zmaVarArr[0].getMeasuredWidth());
            }
            eoaVar.T0(eoaVar.getTabProgress());
            float U = eoaVar.U(f);
            eoaVar.s0 = U;
            ImageView imageView = eoaVar.u0;
            int i4 = 4;
            if (U != 0.0f && eoaVar.q() && !eoaVar.k0()) {
                i = 0;
            } else {
                i = 4;
            }
            imageView.setVisibility(i);
            if (r7Var != null && !eoaVar.q()) {
                if (eoaVar.s0()) {
                    i2 = 8;
                } else {
                    i2 = 4;
                }
                eoaVar.setSearchItemVisibility(i2);
                eoaVar.r0 = 0.0f;
            } else {
                eoaVar.r0 = eoaVar.V(f);
                eoaVar.L1();
            }
            eoaVar.G1(false);
            if (i3 == 0) {
                zma zmaVar3 = zmaVarArr[0];
                zmaVarArr[0] = zmaVarArr[1];
                zmaVarArr[1] = zmaVar3;
                zmaVar3.setVisibility(8);
                if (r7Var != null && eoaVar.A0 == 2) {
                    if (eoaVar.s0()) {
                        i4 = 8;
                    }
                    eoaVar.setSearchItemVisibility(i4);
                }
                eoaVar.A0 = (byte) 0;
                eoaVar.q1();
            }
        }
    }

    @Override
    public final void c(int i, boolean z) {
        eoa eoaVar = this.a;
        zma[] zmaVarArr = eoaVar.n0;
        if (zmaVarArr[0].F == i) {
            return;
        }
        fla flaVar = eoaVar.c0;
        if (flaVar != null && i == 8) {
            flaVar.b.g(1.0f, 0);
        }
        zma zmaVar = zmaVarArr[1];
        zmaVar.F = i;
        zmaVar.setVisibility(0);
        eoaVar.g0();
        eoaVar.z1(true);
        eoaVar.k1 = z;
        eoaVar.S0();
        eoaVar.j(!eoaVar.p0(i));
        eoaVar.G1(true);
    }

    @Override
    public final void e() {
        int a;
        int K0;
        eoa eoaVar = this.a;
        zma[] zmaVarArr = eoaVar.n0;
        int i = zmaVarArr[0].F;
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
            a = joa.a(1);
        }
        zma zmaVar = zmaVarArr[0];
        int i2 = zmaVar.F;
        hla hlaVar = zmaVar.x;
        if (i2 == 0) {
            K0 = (hlaVar.K0() / eoaVar.p1[0]) * a;
        } else {
            K0 = hlaVar.K0() * a;
        }
        if (K0 >= zmaVarArr[0].h.getMeasuredHeight() * 1.2f) {
            lz6 lz6Var = zmaVarArr[0].E;
            lz6Var.b = 1;
            lz6Var.n(0, 0, false, false);
            return;
        }
        zmaVarArr[0].h.C0(0);
    }

    @Override
    public final boolean w0(int i, View view) {
        TLRPC.UserFull userFull;
        TLRPC.ProfileTab profileTab;
        eoa eoaVar = this.a;
        e eVar = eoaVar.y1;
        if (eVar != null) {
            boolean m0 = eoaVar.m0();
            if (eoa.Y(i, m0) != null) {
                if (m0) {
                    if (ae2.w(5, eVar.getMessagesController().M0(Long.valueOf(eoaVar.g1.id)))) {
                        profileTab = eoaVar.g1.main_tab;
                        if (profileTab != null || (i != eoa.Z(profileTab) && eoaVar.V1 != i)) {
                            ix5 K = ix5.K(eVar, view);
                            K.Z(ctb.b0(gl.M(24.0f), ctb.w0(null, ctb.d6, false)));
                            K.b(2131232800, ve6.M0(2131746341, null), new a84(this, m0, i, (byte) 4), false);
                            K.c0();
                            return true;
                        }
                    }
                } else if (eoaVar.m1 == eVar.getUserConfig().e() && (userFull = eoaVar.h1) != null) {
                    profileTab = userFull.main_tab;
                    if (profileTab != null) {
                    }
                    ix5 K2 = ix5.K(eVar, view);
                    K2.Z(ctb.b0(gl.M(24.0f), ctb.w0(null, ctb.d6, false)));
                    K2.b(2131232800, ve6.M0(2131746341, null), new a84(this, m0, i, (byte) 4), false);
                    K2.c0();
                    return true;
                }
            }
        }
        return false;
    }
}
