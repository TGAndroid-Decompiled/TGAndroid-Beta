package defpackage;

import android.view.View;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class qza implements xca {
    public final s1b a;

    public qza(s1b s1bVar) {
        this.a = s1bVar;
    }

    @Override
    public final void a(float f) {
        o0b o0bVar;
        int i;
        int i2;
        o0b o0bVar2;
        s1b s1bVar = this.a;
        t7 t7Var = s1bVar.e0;
        o0b[] o0bVarArr = s1bVar.b0;
        int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i3 != 0 || o0bVarArr[1].getVisibility() == 0) {
            if (s1bVar.a1) {
                o0bVarArr[0].setTranslationX((-f) * o0bVar2.getMeasuredWidth());
                o0bVarArr[1].setTranslationX(o0bVarArr[0].getMeasuredWidth() - (o0bVarArr[0].getMeasuredWidth() * f));
            } else {
                o0bVarArr[0].setTranslationX(o0bVar.getMeasuredWidth() * f);
                o0bVarArr[1].setTranslationX((o0bVarArr[0].getMeasuredWidth() * f) - o0bVarArr[0].getMeasuredWidth());
            }
            s1bVar.Z0(s1bVar.getTabProgress());
            float V = s1bVar.V(f);
            s1bVar.g0 = V;
            ImageView imageView = s1bVar.i0;
            int i4 = 4;
            if (V != 0.0f && s1bVar.q() && !s1bVar.n0()) {
                i = 0;
            } else {
                i = 4;
            }
            imageView.setVisibility(i);
            if (t7Var != null && !s1bVar.q()) {
                if (s1bVar.y0()) {
                    i2 = 8;
                } else {
                    i2 = 4;
                }
                s1bVar.setSearchItemVisibility(i2);
                s1bVar.f0 = 0.0f;
            } else {
                s1bVar.f0 = s1bVar.W(f);
                s1bVar.Q1();
            }
            s1bVar.L1(false);
            if (i3 == 0) {
                o0b o0bVar3 = o0bVarArr[0];
                o0bVarArr[0] = o0bVarArr[1];
                o0bVarArr[1] = o0bVar3;
                o0bVar3.setVisibility(8);
                if (t7Var != null && s1bVar.o0 == 2) {
                    if (s1bVar.y0()) {
                        i4 = 8;
                    }
                    s1bVar.setSearchItemVisibility(i4);
                }
                s1bVar.o0 = (byte) 0;
                s1bVar.v1();
            }
        }
    }

    @Override
    public final void d(int i, boolean z) {
        s1b s1bVar = this.a;
        s1bVar.R0 = true;
        o0b[] o0bVarArr = s1bVar.b0;
        if (o0bVarArr[0].y == i) {
            return;
        }
        xya xyaVar = s1bVar.P;
        if (xyaVar != null && i == 8) {
            xyaVar.b.h(1.0f, 0);
        }
        o0b o0bVar = o0bVarArr[1];
        o0bVar.y = i;
        o0bVar.setVisibility(0);
        s1bVar.j0();
        s1bVar.D1(true);
        s1bVar.a1 = z;
        s1bVar.Y0();
        s1bVar.m(!s1bVar.v0(i));
        s1bVar.L1(true);
    }

    @Override
    public final void f() {
        int a;
        int K0;
        s1b s1bVar = this.a;
        s1bVar.R0 = true;
        s1bVar.w();
        o0b[] o0bVarArr = s1bVar.b0;
        int i = o0bVarArr[0].y;
        if (i != 0) {
            if (i != 1 && i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            a = an.M(58.0f);
                        } else {
                            a = an.M(60.0f);
                        }
                    }
                } else {
                    a = an.M(100.0f);
                }
            }
            a = an.M(56.0f);
        } else {
            a = w1b.a(1);
        }
        o0b o0bVar = o0bVarArr[0];
        int i2 = o0bVar.y;
        zya zyaVar = o0bVar.s;
        if (i2 == 0) {
            K0 = (zyaVar.K0() / s1bVar.f1[0]) * a;
        } else {
            K0 = zyaVar.K0() * a;
        }
        if (K0 >= o0bVarArr[0].h.getMeasuredHeight() * 1.2f) {
            j97 j97Var = o0bVarArr[0].x;
            j97Var.b = 1;
            j97Var.d(0, 0, false, false);
            return;
        }
        o0bVarArr[0].h.E0(0);
    }

    @Override
    public final boolean p1(int i, View view) {
        TLRPC.UserFull userFull;
        e7c e7cVar;
        s1b s1bVar = this.a;
        e eVar = s1bVar.k1;
        if (eVar != null) {
            boolean p0 = s1bVar.p0();
            if (s1b.Z(i, p0) != null) {
                if (p0) {
                    if (yg2.w(5, eVar.getMessagesController().O0(Long.valueOf(s1bVar.W0.id)))) {
                        e7cVar = s1bVar.W0.main_tab;
                        if (e7cVar != null || (i != s1b.a0(e7cVar) && s1bVar.I1 != i)) {
                            y66 K = y66.K(eVar, view);
                            K.Z(ord.Z(an.M(24.0f), ord.u0(ord.X5, s1bVar.u1)));
                            K.b(2131232813, qo6.M0(2131746186, null), new ud4(this, p0, i, (byte) 5), false);
                            K.c0();
                            return true;
                        }
                    }
                } else if (s1bVar.c1 == eVar.getUserConfig().e() && (userFull = s1bVar.X0) != null) {
                    e7cVar = userFull.main_tab;
                    if (e7cVar != null) {
                    }
                    y66 K2 = y66.K(eVar, view);
                    K2.Z(ord.Z(an.M(24.0f), ord.u0(ord.X5, s1bVar.u1)));
                    K2.b(2131232813, qo6.M0(2131746186, null), new ud4(this, p0, i, (byte) 5), false);
                    K2.c0();
                    return true;
                }
            }
        }
        return false;
    }
}
