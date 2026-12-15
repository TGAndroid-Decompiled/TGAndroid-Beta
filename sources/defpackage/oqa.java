package defpackage;

import android.view.View;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class oqa implements z3a {
    public final rsa a;

    public oqa(rsa rsaVar) {
        this.a = rsaVar;
    }

    @Override
    public final void a(float f) {
        lra lraVar;
        int i;
        int i2;
        lra lraVar2;
        rsa rsaVar = this.a;
        t7 t7Var = rsaVar.q0;
        lra[] lraVarArr = rsaVar.n0;
        int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i3 != 0 || lraVarArr[1].getVisibility() == 0) {
            if (rsaVar.k1) {
                lraVarArr[0].setTranslationX((-f) * lraVar2.getMeasuredWidth());
                lraVarArr[1].setTranslationX(lraVarArr[0].getMeasuredWidth() - (lraVarArr[0].getMeasuredWidth() * f));
            } else {
                lraVarArr[0].setTranslationX(lraVar.getMeasuredWidth() * f);
                lraVarArr[1].setTranslationX((lraVarArr[0].getMeasuredWidth() * f) - lraVarArr[0].getMeasuredWidth());
            }
            rsaVar.X0(rsaVar.getTabProgress());
            float W = rsaVar.W(f);
            rsaVar.s0 = W;
            ImageView imageView = rsaVar.u0;
            int i4 = 4;
            if (W != 0.0f && rsaVar.s() && !rsaVar.n0()) {
                i = 0;
            } else {
                i = 4;
            }
            imageView.setVisibility(i);
            if (t7Var != null && !rsaVar.s()) {
                if (rsaVar.w0()) {
                    i2 = 8;
                } else {
                    i2 = 4;
                }
                rsaVar.setSearchItemVisibility(i2);
                rsaVar.r0 = 0.0f;
            } else {
                rsaVar.r0 = rsaVar.X(f);
                rsaVar.Q1();
            }
            rsaVar.L1(false);
            if (i3 == 0) {
                lra lraVar3 = lraVarArr[0];
                lraVarArr[0] = lraVarArr[1];
                lraVarArr[1] = lraVar3;
                lraVar3.setVisibility(8);
                if (t7Var != null && rsaVar.A0 == 2) {
                    if (rsaVar.w0()) {
                        i4 = 8;
                    }
                    rsaVar.setSearchItemVisibility(i4);
                }
                rsaVar.A0 = (byte) 0;
                rsaVar.u1();
            }
        }
    }

    @Override
    public final void c(int i, boolean z) {
        rsa rsaVar = this.a;
        lra[] lraVarArr = rsaVar.n0;
        if (lraVarArr[0].F == i) {
            return;
        }
        qpa qpaVar = rsaVar.c0;
        if (qpaVar != null && i == 8) {
            qpaVar.b.h(1.0f, 0);
        }
        lra lraVar = lraVarArr[1];
        lraVar.F = i;
        lraVar.setVisibility(0);
        rsaVar.j0();
        rsaVar.E1(true);
        rsaVar.k1 = z;
        rsaVar.W0();
        rsaVar.m(!rsaVar.t0(i));
        rsaVar.L1(true);
    }

    @Override
    public final void d() {
        int a;
        int K0;
        rsa rsaVar = this.a;
        lra[] lraVarArr = rsaVar.n0;
        int i = lraVarArr[0].F;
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
            a = vsa.a(1);
        }
        lra lraVar = lraVarArr[0];
        int i2 = lraVar.F;
        spa spaVar = lraVar.x;
        if (i2 == 0) {
            K0 = (spaVar.K0() / rsaVar.p1[0]) * a;
        } else {
            K0 = spaVar.K0() * a;
        }
        if (K0 >= lraVarArr[0].h.getMeasuredHeight() * 1.2f) {
            l27 l27Var = lraVarArr[0].E;
            l27Var.b = 1;
            l27Var.d(0, 0, false, false);
            return;
        }
        lraVarArr[0].h.D0(0);
    }

    @Override
    public final boolean o2(int i, View view) {
        TLRPC.UserFull userFull;
        TLRPC.ProfileTab profileTab;
        rsa rsaVar = this.a;
        e eVar = rsaVar.y1;
        if (eVar != null) {
            boolean p0 = rsaVar.p0();
            if (rsa.a0(i, p0) != null) {
                if (p0) {
                    if (bf2.w(5, eVar.getMessagesController().M0(Long.valueOf(rsaVar.g1.id)))) {
                        profileTab = rsaVar.g1.main_tab;
                        if (profileTab != null || (i != rsa.b0(profileTab) && rsaVar.X1 != i)) {
                            t06 K = t06.K(eVar, view);
                            K.Z(eyb.Y(bm.M(24.0f), eyb.r0(rsaVar.I1)));
                            K.b(2131232808, ii6.M0(2131746264, null), new s94(this, p0, i, (byte) 4), false);
                            K.c0();
                            return true;
                        }
                    }
                } else if (rsaVar.m1 == eVar.getUserConfig().e() && (userFull = rsaVar.h1) != null) {
                    profileTab = userFull.main_tab;
                    if (profileTab != null) {
                    }
                    t06 K2 = t06.K(eVar, view);
                    K2.Z(eyb.Y(bm.M(24.0f), eyb.r0(rsaVar.I1)));
                    K2.b(2131232808, ii6.M0(2131746264, null), new s94(this, p0, i, (byte) 4), false);
                    K2.c0();
                    return true;
                }
            }
        }
        return false;
    }
}
