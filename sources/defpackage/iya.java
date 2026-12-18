package defpackage;

import android.view.View;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class iya implements rba {
    public final m0b a;

    public iya(m0b m0bVar) {
        this.a = m0bVar;
    }

    @Override
    public final boolean V0(int i, View view) {
        TLRPC.UserFull userFull;
        TLRPC.ProfileTab profileTab;
        m0b m0bVar = this.a;
        e eVar = m0bVar.i1;
        if (eVar != null) {
            boolean o0 = m0bVar.o0();
            if (m0b.Y(i, o0) != null) {
                if (o0) {
                    if (dg2.w(5, eVar.getMessagesController().M0(Long.valueOf(m0bVar.U0.id)))) {
                        profileTab = m0bVar.U0.main_tab;
                        if (profileTab != null || (i != m0b.Z(profileTab) && m0bVar.G1 != i)) {
                            y56 K = y56.K(eVar, view);
                            K.Z(j6c.Y(cm.M(24.0f), j6c.r0(m0bVar.s1)));
                            K.b(2131232812, on6.M0(2131746228, null), new wc4(this, o0, i, (byte) 4), false);
                            K.c0();
                            return true;
                        }
                    }
                } else if (m0bVar.a1 == eVar.getUserConfig().e() && (userFull = m0bVar.V0) != null) {
                    profileTab = userFull.main_tab;
                    if (profileTab != null) {
                    }
                    y56 K2 = y56.K(eVar, view);
                    K2.Z(j6c.Y(cm.M(24.0f), j6c.r0(m0bVar.s1)));
                    K2.b(2131232812, on6.M0(2131746228, null), new wc4(this, o0, i, (byte) 4), false);
                    K2.c0();
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void a(float f) {
        hza hzaVar;
        int i;
        int i2;
        hza hzaVar2;
        m0b m0bVar = this.a;
        t7 t7Var = m0bVar.e0;
        hza[] hzaVarArr = m0bVar.b0;
        int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i3 != 0 || hzaVarArr[1].getVisibility() == 0) {
            if (m0bVar.Y0) {
                hzaVarArr[0].setTranslationX((-f) * hzaVar2.getMeasuredWidth());
                hzaVarArr[1].setTranslationX(hzaVarArr[0].getMeasuredWidth() - (hzaVarArr[0].getMeasuredWidth() * f));
            } else {
                hzaVarArr[0].setTranslationX(hzaVar.getMeasuredWidth() * f);
                hzaVarArr[1].setTranslationX((hzaVarArr[0].getMeasuredWidth() * f) - hzaVarArr[0].getMeasuredWidth());
            }
            m0bVar.Y0(m0bVar.getTabProgress());
            float U = m0bVar.U(f);
            m0bVar.g0 = U;
            ImageView imageView = m0bVar.i0;
            int i4 = 4;
            if (U != 0.0f && m0bVar.q() && !m0bVar.m0()) {
                i = 0;
            } else {
                i = 4;
            }
            imageView.setVisibility(i);
            if (t7Var != null && !m0bVar.q()) {
                if (m0bVar.x0()) {
                    i2 = 8;
                } else {
                    i2 = 4;
                }
                m0bVar.setSearchItemVisibility(i2);
                m0bVar.f0 = 0.0f;
            } else {
                m0bVar.f0 = m0bVar.V(f);
                m0bVar.P1();
            }
            m0bVar.K1(false);
            if (i3 == 0) {
                hza hzaVar3 = hzaVarArr[0];
                hzaVarArr[0] = hzaVarArr[1];
                hzaVarArr[1] = hzaVar3;
                hzaVar3.setVisibility(8);
                if (t7Var != null && m0bVar.o0 == 2) {
                    if (m0bVar.x0()) {
                        i4 = 8;
                    }
                    m0bVar.setSearchItemVisibility(i4);
                }
                m0bVar.o0 = (byte) 0;
                m0bVar.u1();
            }
        }
    }

    @Override
    public final void d(int i, boolean z) {
        m0b m0bVar = this.a;
        hza[] hzaVarArr = m0bVar.b0;
        if (hzaVarArr[0].y == i) {
            return;
        }
        pxa pxaVar = m0bVar.P;
        if (pxaVar != null && i == 8) {
            pxaVar.b.h(1.0f, 0);
        }
        hza hzaVar = hzaVarArr[1];
        hzaVar.y = i;
        hzaVar.setVisibility(0);
        m0bVar.i0();
        m0bVar.C1(true);
        m0bVar.Y0 = z;
        m0bVar.X0();
        m0bVar.m(!m0bVar.u0(i));
        m0bVar.K1(true);
    }

    @Override
    public final void e() {
        int a;
        int K0;
        m0b m0bVar = this.a;
        m0bVar.w();
        hza[] hzaVarArr = m0bVar.b0;
        int i = hzaVarArr[0].y;
        if (i != 0) {
            if (i != 1 && i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            a = cm.M(58.0f);
                        } else {
                            a = cm.M(60.0f);
                        }
                    }
                } else {
                    a = cm.M(100.0f);
                }
            }
            a = cm.M(56.0f);
        } else {
            a = q0b.a(1);
        }
        hza hzaVar = hzaVarArr[0];
        int i2 = hzaVar.y;
        rxa rxaVar = hzaVar.s;
        if (i2 == 0) {
            K0 = (rxaVar.K0() / m0bVar.d1[0]) * a;
        } else {
            K0 = rxaVar.K0() * a;
        }
        if (K0 >= hzaVarArr[0].h.getMeasuredHeight() * 1.2f) {
            f87 f87Var = hzaVarArr[0].x;
            f87Var.b = 1;
            f87Var.d(0, 0, false, false);
            return;
        }
        hzaVarArr[0].h.E0(0);
    }
}
