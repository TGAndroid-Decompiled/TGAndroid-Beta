package defpackage;

import android.view.View;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class boa implements s1a {
    public final bqa a;

    public boa(bqa bqaVar) {
        this.a = bqaVar;
    }

    @Override
    public final void a(float f) {
        xoa xoaVar;
        int i;
        int i2;
        xoa xoaVar2;
        bqa bqaVar = this.a;
        s7 s7Var = bqaVar.q0;
        xoa[] xoaVarArr = bqaVar.n0;
        int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i3 != 0 || xoaVarArr[1].getVisibility() == 0) {
            if (bqaVar.k1) {
                xoaVarArr[0].setTranslationX((-f) * xoaVar2.getMeasuredWidth());
                xoaVarArr[1].setTranslationX(xoaVarArr[0].getMeasuredWidth() - (xoaVarArr[0].getMeasuredWidth() * f));
            } else {
                xoaVarArr[0].setTranslationX(xoaVar.getMeasuredWidth() * f);
                xoaVarArr[1].setTranslationX((xoaVarArr[0].getMeasuredWidth() * f) - xoaVarArr[0].getMeasuredWidth());
            }
            bqaVar.X0(bqaVar.getTabProgress());
            float W = bqaVar.W(f);
            bqaVar.s0 = W;
            ImageView imageView = bqaVar.u0;
            int i4 = 4;
            if (W != 0.0f && bqaVar.s() && !bqaVar.n0()) {
                i = 0;
            } else {
                i = 4;
            }
            imageView.setVisibility(i);
            if (s7Var != null && !bqaVar.s()) {
                if (bqaVar.w0()) {
                    i2 = 8;
                } else {
                    i2 = 4;
                }
                bqaVar.setSearchItemVisibility(i2);
                bqaVar.r0 = 0.0f;
            } else {
                bqaVar.r0 = bqaVar.X(f);
                bqaVar.Q1();
            }
            bqaVar.L1(false);
            if (i3 == 0) {
                xoa xoaVar3 = xoaVarArr[0];
                xoaVarArr[0] = xoaVarArr[1];
                xoaVarArr[1] = xoaVar3;
                xoaVar3.setVisibility(8);
                if (s7Var != null && bqaVar.A0 == 2) {
                    if (bqaVar.w0()) {
                        i4 = 8;
                    }
                    bqaVar.setSearchItemVisibility(i4);
                }
                bqaVar.A0 = (byte) 0;
                bqaVar.u1();
            }
        }
    }

    @Override
    public final void c(int i, boolean z) {
        bqa bqaVar = this.a;
        xoa[] xoaVarArr = bqaVar.n0;
        if (xoaVarArr[0].F == i) {
            return;
        }
        dna dnaVar = bqaVar.c0;
        if (dnaVar != null && i == 8) {
            dnaVar.b.g(1.0f, 0);
        }
        xoa xoaVar = xoaVarArr[1];
        xoaVar.F = i;
        xoaVar.setVisibility(0);
        bqaVar.j0();
        bqaVar.E1(true);
        bqaVar.k1 = z;
        bqaVar.W0();
        bqaVar.m(!bqaVar.t0(i));
        bqaVar.L1(true);
    }

    @Override
    public final void e() {
        int a;
        int K0;
        bqa bqaVar = this.a;
        xoa[] xoaVarArr = bqaVar.n0;
        int i = xoaVarArr[0].F;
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
            a = gqa.a(1);
        }
        xoa xoaVar = xoaVarArr[0];
        int i2 = xoaVar.F;
        fna fnaVar = xoaVar.x;
        if (i2 == 0) {
            K0 = (fnaVar.K0() / bqaVar.p1[0]) * a;
        } else {
            K0 = fnaVar.K0() * a;
        }
        if (K0 >= xoaVarArr[0].h.getMeasuredHeight() * 1.2f) {
            p07 p07Var = xoaVarArr[0].E;
            p07Var.b = 1;
            p07Var.n(0, 0, false, false);
            return;
        }
        xoaVarArr[0].h.C0(0);
    }

    @Override
    public final boolean x0(int i, View view) {
        TLRPC.UserFull userFull;
        TLRPC.ProfileTab profileTab;
        bqa bqaVar = this.a;
        e eVar = bqaVar.y1;
        if (eVar != null) {
            boolean p0 = bqaVar.p0();
            if (bqa.a0(i, p0) != null) {
                if (p0) {
                    if (ne2.w(5, eVar.getMessagesController().M0(Long.valueOf(bqaVar.g1.id)))) {
                        profileTab = bqaVar.g1.main_tab;
                        if (profileTab != null || (i != bqa.b0(profileTab) && bqaVar.X1 != i)) {
                            ny5 K = ny5.K(eVar, view);
                            K.Z(lvb.b0(pl.M(24.0f), lvb.w0(null, lvb.d6, false)));
                            K.b(2131232805, ag6.M0(2131746296, null), new u84(this, p0, i, (byte) 4), false);
                            K.c0();
                            return true;
                        }
                    }
                } else if (bqaVar.m1 == eVar.getUserConfig().e() && (userFull = bqaVar.h1) != null) {
                    profileTab = userFull.main_tab;
                    if (profileTab != null) {
                    }
                    ny5 K2 = ny5.K(eVar, view);
                    K2.Z(lvb.b0(pl.M(24.0f), lvb.w0(null, lvb.d6, false)));
                    K2.b(2131232805, ag6.M0(2131746296, null), new u84(this, p0, i, (byte) 4), false);
                    K2.c0();
                    return true;
                }
            }
        }
        return false;
    }
}
