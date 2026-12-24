package defpackage;

import android.view.View;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class isa implements v5a {
    public final kua a;

    public isa(kua kuaVar) {
        this.a = kuaVar;
    }

    @Override
    public final boolean H0(int i, View view) {
        TLRPC.UserFull userFull;
        TLRPC.ProfileTab profileTab;
        kua kuaVar = this.a;
        e eVar = kuaVar.h1;
        if (eVar != null) {
            boolean p0 = kuaVar.p0();
            if (kua.Z(i, p0) != null) {
                if (p0) {
                    if (bf2.w(5, eVar.getMessagesController().M0(Long.valueOf(kuaVar.T0.id)))) {
                        profileTab = kuaVar.T0.main_tab;
                        if (profileTab != null || (i != kua.a0(profileTab) && kuaVar.F1 != i)) {
                            g16 K = g16.K(eVar, view);
                            K.Z(p0c.Z(bm.M(24.0f), p0c.u0(p0c.X5, kuaVar.r1)));
                            K.b(2131232812, wi6.M0(2131746214, null), new p94(this, p0, i, (byte) 4), false);
                            K.c0();
                            return true;
                        }
                    }
                } else if (kuaVar.Z0 == eVar.getUserConfig().e() && (userFull = kuaVar.U0) != null) {
                    profileTab = userFull.main_tab;
                    if (profileTab != null) {
                    }
                    g16 K2 = g16.K(eVar, view);
                    K2.Z(p0c.Z(bm.M(24.0f), p0c.u0(p0c.X5, kuaVar.r1)));
                    K2.b(2131232812, wi6.M0(2131746214, null), new p94(this, p0, i, (byte) 4), false);
                    K2.c0();
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void a(float f) {
        gta gtaVar;
        int i;
        int i2;
        gta gtaVar2;
        kua kuaVar = this.a;
        t7 t7Var = kuaVar.b0;
        gta[] gtaVarArr = kuaVar.V;
        int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i3 != 0 || gtaVarArr[1].getVisibility() == 0) {
            if (kuaVar.X0) {
                gtaVarArr[0].setTranslationX((-f) * gtaVar2.getMeasuredWidth());
                gtaVarArr[1].setTranslationX(gtaVarArr[0].getMeasuredWidth() - (gtaVarArr[0].getMeasuredWidth() * f));
            } else {
                gtaVarArr[0].setTranslationX(gtaVar.getMeasuredWidth() * f);
                gtaVarArr[1].setTranslationX((gtaVarArr[0].getMeasuredWidth() * f) - gtaVarArr[0].getMeasuredWidth());
            }
            kuaVar.Z0(kuaVar.getTabProgress());
            float V = kuaVar.V(f);
            kuaVar.d0 = V;
            ImageView imageView = kuaVar.f0;
            int i4 = 4;
            if (V != 0.0f && kuaVar.q() && !kuaVar.n0()) {
                i = 0;
            } else {
                i = 4;
            }
            imageView.setVisibility(i);
            if (t7Var != null && !kuaVar.q()) {
                if (kuaVar.y0()) {
                    i2 = 8;
                } else {
                    i2 = 4;
                }
                kuaVar.setSearchItemVisibility(i2);
                kuaVar.c0 = 0.0f;
            } else {
                kuaVar.c0 = kuaVar.W(f);
                kuaVar.Q1();
            }
            kuaVar.L1(false);
            if (i3 == 0) {
                gta gtaVar3 = gtaVarArr[0];
                gtaVarArr[0] = gtaVarArr[1];
                gtaVarArr[1] = gtaVar3;
                gtaVar3.setVisibility(8);
                if (t7Var != null && kuaVar.l0 == 2) {
                    if (kuaVar.y0()) {
                        i4 = 8;
                    }
                    kuaVar.setSearchItemVisibility(i4);
                }
                kuaVar.l0 = (byte) 0;
                kuaVar.v1();
            }
        }
    }

    @Override
    public final void c(int i, boolean z) {
        kua kuaVar = this.a;
        kuaVar.O0 = true;
        gta[] gtaVarArr = kuaVar.V;
        if (gtaVarArr[0].y == i) {
            return;
        }
        pra praVar = kuaVar.M;
        if (praVar != null && i == 8) {
            praVar.b.h(1.0f, 0);
        }
        gta gtaVar = gtaVarArr[1];
        gtaVar.y = i;
        gtaVar.setVisibility(0);
        kuaVar.j0();
        kuaVar.D1(true);
        kuaVar.X0 = z;
        kuaVar.Y0();
        kuaVar.m(!kuaVar.v0(i));
        kuaVar.L1(true);
    }

    @Override
    public final void e() {
        int a;
        int K0;
        kua kuaVar = this.a;
        kuaVar.O0 = true;
        kuaVar.w();
        gta[] gtaVarArr = kuaVar.V;
        int i = gtaVarArr[0].y;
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
            a = oua.a(1);
        }
        gta gtaVar = gtaVarArr[0];
        int i2 = gtaVar.y;
        rra rraVar = gtaVar.s;
        if (i2 == 0) {
            K0 = (rraVar.K0() / kuaVar.c1[0]) * a;
        } else {
            K0 = rraVar.K0() * a;
        }
        if (K0 >= gtaVarArr[0].h.getMeasuredHeight() * 1.2f) {
            q37 q37Var = gtaVarArr[0].x;
            q37Var.b = 1;
            q37Var.d(0, 0, false, false);
            return;
        }
        gtaVarArr[0].h.E0(0);
    }
}
