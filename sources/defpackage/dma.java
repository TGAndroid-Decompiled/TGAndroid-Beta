package defpackage;

import android.view.View;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class dma implements vz9 {
    public final foa a;

    public dma(foa foaVar) {
        this.a = foaVar;
    }

    @Override
    public final void a(float f) {
        zma zmaVar;
        int i;
        int i2;
        zma zmaVar2;
        foa foaVar = this.a;
        r7 r7Var = foaVar.q0;
        zma[] zmaVarArr = foaVar.n0;
        int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i3 != 0 || zmaVarArr[1].getVisibility() == 0) {
            if (foaVar.k1) {
                zmaVarArr[0].setTranslationX((-f) * zmaVar2.getMeasuredWidth());
                zmaVarArr[1].setTranslationX(zmaVarArr[0].getMeasuredWidth() - (zmaVarArr[0].getMeasuredWidth() * f));
            } else {
                zmaVarArr[0].setTranslationX(zmaVar.getMeasuredWidth() * f);
                zmaVarArr[1].setTranslationX((zmaVarArr[0].getMeasuredWidth() * f) - zmaVarArr[0].getMeasuredWidth());
            }
            foaVar.T0(foaVar.getTabProgress());
            float U = foaVar.U(f);
            foaVar.s0 = U;
            ImageView imageView = foaVar.u0;
            int i4 = 4;
            if (U != 0.0f && foaVar.q() && !foaVar.k0()) {
                i = 0;
            } else {
                i = 4;
            }
            imageView.setVisibility(i);
            if (r7Var != null && !foaVar.q()) {
                if (foaVar.s0()) {
                    i2 = 8;
                } else {
                    i2 = 4;
                }
                foaVar.setSearchItemVisibility(i2);
                foaVar.r0 = 0.0f;
            } else {
                foaVar.r0 = foaVar.V(f);
                foaVar.L1();
            }
            foaVar.G1(false);
            if (i3 == 0) {
                zma zmaVar3 = zmaVarArr[0];
                zmaVarArr[0] = zmaVarArr[1];
                zmaVarArr[1] = zmaVar3;
                zmaVar3.setVisibility(8);
                if (r7Var != null && foaVar.A0 == 2) {
                    if (foaVar.s0()) {
                        i4 = 8;
                    }
                    foaVar.setSearchItemVisibility(i4);
                }
                foaVar.A0 = (byte) 0;
                foaVar.q1();
            }
        }
    }

    @Override
    public final void c(int i, boolean z) {
        foa foaVar = this.a;
        zma[] zmaVarArr = foaVar.n0;
        if (zmaVarArr[0].F == i) {
            return;
        }
        fla flaVar = foaVar.c0;
        if (flaVar != null && i == 8) {
            flaVar.b.g(1.0f, 0);
        }
        zma zmaVar = zmaVarArr[1];
        zmaVar.F = i;
        zmaVar.setVisibility(0);
        foaVar.g0();
        foaVar.z1(true);
        foaVar.k1 = z;
        foaVar.S0();
        foaVar.j(!foaVar.p0(i));
        foaVar.G1(true);
    }

    @Override
    public final void e() {
        int a;
        int K0;
        foa foaVar = this.a;
        zma[] zmaVarArr = foaVar.n0;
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
            a = koa.a(1);
        }
        zma zmaVar = zmaVarArr[0];
        int i2 = zmaVar.F;
        hla hlaVar = zmaVar.x;
        if (i2 == 0) {
            K0 = (hlaVar.K0() / foaVar.p1[0]) * a;
        } else {
            K0 = hlaVar.K0() * a;
        }
        if (K0 >= zmaVarArr[0].h.getMeasuredHeight() * 1.2f) {
            kz6 kz6Var = zmaVarArr[0].E;
            kz6Var.b = 1;
            kz6Var.o(0, 0, false, false);
            return;
        }
        zmaVarArr[0].h.C0(0);
    }

    @Override
    public final boolean w0(int i, View view) {
        TLRPC.UserFull userFull;
        TLRPC.ProfileTab profileTab;
        foa foaVar = this.a;
        e eVar = foaVar.y1;
        if (eVar != null) {
            boolean m0 = foaVar.m0();
            if (foa.Y(i, m0) != null) {
                if (m0) {
                    if (ae2.w(5, eVar.getMessagesController().M0(Long.valueOf(foaVar.g1.id)))) {
                        profileTab = foaVar.g1.main_tab;
                        if (profileTab != null || (i != foa.Z(profileTab) && foaVar.V1 != i)) {
                            hx5 K = hx5.K(eVar, view);
                            K.Z(etb.b0(gl.M(24.0f), etb.w0(null, etb.d6, false)));
                            K.b(2131232801, ue6.M0(2131746339, null), new z74(this, m0, i, (byte) 4), false);
                            K.c0();
                            return true;
                        }
                    }
                } else if (foaVar.m1 == eVar.getUserConfig().e() && (userFull = foaVar.h1) != null) {
                    profileTab = userFull.main_tab;
                    if (profileTab != null) {
                    }
                    hx5 K2 = hx5.K(eVar, view);
                    K2.Z(etb.b0(gl.M(24.0f), etb.w0(null, etb.d6, false)));
                    K2.b(2131232801, ue6.M0(2131746339, null), new z74(this, m0, i, (byte) 4), false);
                    K2.c0();
                    return true;
                }
            }
        }
        return false;
    }
}
