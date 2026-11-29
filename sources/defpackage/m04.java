package defpackage;

import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;
public final class m04 implements k05, k99, nx9, v94 {
    public final byte a;
    public final t34 b;

    public m04(t34 t34Var, byte b) {
        this.a = b;
        this.b = t34Var;
    }

    @Override
    public final void B(int i, float f, float f2, w94 w94Var) {
        this.b.R();
    }

    @Override
    public final void a(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        g34 g34Var;
        byte b = this.a;
        t34 t34Var = this.b;
        switch (b) {
            case 2:
                z24 z24Var = t34Var.j0;
                int i7 = t34Var.d1;
                y24 y24Var = t34Var.o0;
                b34 b34Var = t34Var.l0;
                if (i != t34Var.t0 || !y24Var.y.isEmpty()) {
                    t34Var.i0.E0();
                    t34Var.q0.k(i, 0);
                    if (i != t34Var.s0 && i != t34Var.t0) {
                        ArrayList arrayList = ye7.t1(i7).y3;
                        t34Var.k0.H((String) arrayList.get(i - t34Var.u0));
                        int i8 = i - t34Var.u0;
                        if (i8 > 0) {
                            b34Var.a((String) arrayList.get(i8 - 1), true);
                        }
                        if (i - t34Var.u0 < arrayList.size() - 1) {
                            b34Var.a((String) arrayList.get((i - t34Var.u0) + 1), true);
                        }
                    } else {
                        t34Var.p0.d.setText("");
                        if (i == t34Var.t0 && (i3 = y24Var.J) >= 1) {
                            z24Var.g1(i3, -hm.L(4.0f));
                        } else {
                            u24 u24Var = t34Var.u1;
                            if (u24Var != null && u24Var.A()) {
                                i2 = 0;
                            } else {
                                i2 = 1;
                            }
                            z24Var.g1(i2, 0);
                        }
                        if (i == t34Var.t0) {
                            ArrayList arrayList2 = ye7.t1(i7).y3;
                            if (!arrayList2.isEmpty()) {
                                b34Var.a((String) arrayList2.get(0), true);
                            }
                        }
                    }
                    t34Var.D(2);
                    return;
                }
                return;
            default:
                f14 f14Var = t34Var.H0;
                ArrayList arrayList3 = t34Var.e1;
                g14 g14Var = t34Var.C0;
                l34 l34Var = t34Var.z0;
                b14 b14Var = t34Var.E0;
                if (!t34Var.T0) {
                    if (i == t34Var.I1) {
                        t34Var.u1.g(new e9c(t34Var.getContext(), new o14(t34Var), t34Var.y1, t34Var.z1, t34Var.A1, null, t34Var.a2));
                        return;
                    }
                    if (f14Var != null && (g34Var = f14Var.r) != null && g34Var.getSelectedCategory() != null) {
                        f14Var.b(null, false);
                        g34Var.K1(null);
                    }
                    if (i == t34Var.G1) {
                        b14Var.E0();
                        t34Var.F(l34Var.E("recent"), 0);
                        t34Var.D(0);
                        int i9 = t34Var.G1;
                        if (i9 > 0) {
                            i6 = i9;
                        } else {
                            i6 = t34Var.F1;
                        }
                        g14Var.k(i9, i6);
                        return;
                    } else if (i == t34Var.H1) {
                        b14Var.E0();
                        t34Var.F(l34Var.E("fav"), 0);
                        t34Var.D(0);
                        int i10 = t34Var.H1;
                        if (i10 > 0) {
                            i5 = i10;
                        } else {
                            i5 = t34Var.F1;
                        }
                        g14Var.k(i10, i5);
                        return;
                    } else if (i == t34Var.J1) {
                        b14Var.E0();
                        t34Var.F(l34Var.E("premium"), 0);
                        t34Var.D(0);
                        int i11 = t34Var.J1;
                        if (i11 > 0) {
                            i4 = i11;
                        } else {
                            i4 = t34Var.F1;
                        }
                        g14Var.k(i11, i4);
                        return;
                    } else {
                        int i12 = i - t34Var.F1;
                        if (i12 < arrayList3.size()) {
                            if (i12 >= arrayList3.size()) {
                                i12 = arrayList3.size() - 1;
                            }
                            t34Var.J0 = false;
                            b14Var.E0();
                            t34Var.F(l34Var.E(arrayList3.get(i12)), 0);
                            t34Var.D(0);
                            t34Var.m(0);
                            int i13 = t34Var.H1;
                            if (i13 <= 0 && (i13 = t34Var.G1) <= 0) {
                                i13 = t34Var.F1;
                            }
                            g14Var.k(i, i13);
                            t34Var.Y1 = false;
                            t34Var.Z();
                            return;
                        }
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final boolean d(int i, View view) {
        String str;
        String str2;
        boolean z;
        boolean z2;
        String str3;
        int i2;
        float f;
        int i3;
        int i4;
        int i5;
        int i6;
        float f2;
        boolean z3;
        t34 t34Var = this.b;
        int i7 = t34Var.D1;
        int[] iArr = t34Var.E1;
        g24 g24Var = t34Var.Q;
        hy3 hy3Var = t34Var.C1;
        if (view instanceof c34) {
            c34 c34Var = (c34) view;
            xa9 xa9Var = null;
            if (c34Var.c) {
                View G = g24Var.G(view);
                if (G != null) {
                    xa9Var = g24Var.U(G);
                }
                if (xa9Var != null && xa9Var.b() <= t34Var.getRecentEmoji().size()) {
                    t34Var.u1.n();
                }
                g24Var.C1(view);
                return true;
            } else if (c34Var.getSpan() == null && (str = (String) c34Var.getTag()) != null) {
                String replace = str.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                if (!c34Var.c) {
                    str2 = (String) uw3.j.get(replace);
                } else {
                    str2 = null;
                }
                if (ps2.a(replace, null, null) != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z || py3.l.contains(replace)) {
                    t34Var.S1 = c34Var;
                    t34Var.V1 = t34Var.T1;
                    t34Var.W1 = t34Var.U1;
                    if (z) {
                        replace = t34.c(replace, str2);
                    } else {
                        int indexOf = ps2.a.indexOf(str2) + 1;
                        gy3 gy3Var = hy3Var.c;
                        int[] iArr2 = gy3Var.n;
                        if (iArr2[0] != indexOf) {
                            iArr2[0] = indexOf;
                            gy3Var.invalidate();
                        }
                    }
                    hy3Var.getClass();
                    gy3 gy3Var2 = hy3Var.c;
                    int i8 = hy3Var.e;
                    if (ps2.a(replace, null, null) != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    hy3Var.d = z2;
                    int i9 = 3;
                    Drawable[] drawableArr = gy3Var2.b;
                    int[] iArr3 = gy3Var2.n;
                    gy3Var2.f = z2;
                    gy3Var2.e = replace;
                    int i10 = 5;
                    if (z2) {
                        drawableArr[0] = ps2.a(replace, -1, -1);
                        drawableArr[1] = ps2.a(gy3Var2.e, 0, -2);
                        drawableArr[2] = ps2.a(gy3Var2.e, 1, -2);
                        drawableArr[3] = ps2.a(gy3Var2.e, 2, -2);
                        drawableArr[4] = ps2.a(gy3Var2.e, 3, -2);
                        drawableArr[5] = ps2.a(gy3Var2.e, 4, -2);
                        drawableArr[6] = ps2.a(gy3Var2.e, -2, 0);
                        drawableArr[7] = ps2.a(gy3Var2.e, -2, 1);
                        drawableArr[8] = ps2.a(gy3Var2.e, -2, 2);
                        drawableArr[9] = ps2.a(gy3Var2.e, -2, 3);
                        drawableArr[10] = ps2.a(gy3Var2.e, -2, 4);
                        Pair c = ps2.c(replace);
                        if (c != null) {
                            int intValue = ((Integer) c.first).intValue();
                            if (iArr3[0] != intValue) {
                                iArr3[0] = intValue;
                                gy3Var2.invalidate();
                            }
                            int intValue2 = ((Integer) c.second).intValue();
                            if (iArr3[1] != intValue2) {
                                iArr3[1] = intValue2;
                                gy3Var2.invalidate();
                            }
                            if (iArr3[0] == iArr3[1]) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            gy3Var2.H = z3;
                        }
                        gy3Var2.J = true;
                    } else {
                        for (int i11 = 0; i11 < 6; i11++) {
                            if (i11 != 0) {
                                str3 = t34.c(replace, (String) ps2.a.get(i11 - 1));
                            } else {
                                str3 = replace;
                            }
                            drawableArr[i11] = uw3.f(str3);
                        }
                    }
                    gy3Var2.invalidate();
                    int i12 = i8 * 6;
                    if (hy3Var.d) {
                        i2 = 3;
                    } else {
                        i2 = 0;
                    }
                    hy3Var.setWidth(hm.L(i2 + 30) + i12);
                    float f3 = 15.0f;
                    if (hy3Var.d) {
                        f = 11.66f;
                    } else {
                        f = 15.0f;
                    }
                    int L = hm.L(f);
                    if (hy3Var.d) {
                        i3 = 2;
                    } else {
                        i3 = 1;
                    }
                    hy3Var.setHeight((i3 * i8) + L);
                    int i13 = i8 * 6;
                    if (!hy3Var.d) {
                        i9 = 0;
                    }
                    int L2 = hm.L(i9 + 30) + i13;
                    if (hy3Var.d) {
                        f3 = 11.66f;
                    }
                    int L3 = hm.L(f3);
                    if (hy3Var.d) {
                        i4 = 2;
                    } else {
                        i4 = 1;
                    }
                    int i14 = (i4 * i8) + L3;
                    c34Var.getLocationOnScreen(iArr);
                    if (!hy3Var.d) {
                        int i15 = gy3Var2.n[0];
                        int i16 = i15 * i7;
                        int i17 = i15 << 2;
                        if (!hm.O1()) {
                            i10 = 1;
                        }
                        i5 = hm.L(i17 - i10) + i16;
                    } else {
                        i5 = 0;
                    }
                    if (iArr[0] - i5 < hm.L(5.0f)) {
                        i5 = b10.A(5.0f, iArr[0] - i5, i5);
                    } else {
                        int i18 = (iArr[0] - i5) + L2;
                        Point point = hm.q;
                        if (i18 > point.x - hm.L(5.0f)) {
                            i5 += ((iArr[0] - i5) + L2) - (point.x - hm.L(5.0f));
                        }
                    }
                    int i19 = -i5;
                    if (c34Var.getTop() < 0) {
                        i6 = c34Var.getTop();
                    } else {
                        i6 = 0;
                    }
                    if (hm.O1()) {
                        f2 = 30.0f;
                    } else {
                        f2 = 22.0f;
                    }
                    gy3Var2.setArrowX((hm.L(f2) - i19) + ((int) hm.N(0.5f)));
                    hy3Var.setFocusable(true);
                    hy3Var.showAsDropDown(view, i19, (((view.getMeasuredHeight() - i7) / 2) + ((-view.getMeasuredHeight()) - i14)) - i6);
                    t34Var.h.requestDisallowInterceptTouchEvent(true);
                    g24Var.g1(true);
                    g24Var.C1(view);
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void p(int i) {
        t34 t34Var = this.b;
        as3 as3Var = t34Var.k2;
        if (Build.VERSION.SDK_INT >= 31 && as3Var != null) {
            if (nwd.a(i, 4)) {
                as3Var.h(t34Var.n2.e());
            }
            as3Var.e(t34Var.l2, t34Var.getWidth(), t34Var.getHeight());
        }
    }

    @Override
    public final void X(float f, int i) {
    }
}
