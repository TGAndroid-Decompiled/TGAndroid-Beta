package defpackage;

import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;
public final class tz3 implements j05, ha9, my9, d94 {
    public final byte a;
    public final a34 b;

    public tz3(a34 a34Var, byte b) {
        this.a = b;
        this.b = a34Var;
    }

    @Override
    public final void B(int i, float f, float f2, e94 e94Var) {
        this.b.R();
    }

    @Override
    public final void a(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        n24 n24Var;
        byte b = this.a;
        a34 a34Var = this.b;
        switch (b) {
            case 2:
                g24 g24Var = a34Var.j0;
                int i7 = a34Var.d1;
                f24 f24Var = a34Var.o0;
                i24 i24Var = a34Var.l0;
                if (i != a34Var.t0 || !f24Var.y.isEmpty()) {
                    a34Var.i0.F0();
                    a34Var.q0.k(i, 0);
                    if (i != a34Var.s0 && i != a34Var.t0) {
                        ArrayList arrayList = ef7.s1(i7).y3;
                        a34Var.k0.H((String) arrayList.get(i - a34Var.u0));
                        int i8 = i - a34Var.u0;
                        if (i8 > 0) {
                            i24Var.a((String) arrayList.get(i8 - 1), true);
                        }
                        if (i - a34Var.u0 < arrayList.size() - 1) {
                            i24Var.a((String) arrayList.get((i - a34Var.u0) + 1), true);
                        }
                    } else {
                        a34Var.p0.d.setText("");
                        if (i == a34Var.t0 && (i3 = f24Var.J) >= 1) {
                            g24Var.g1(i3, -hl.M(4.0f));
                        } else {
                            b24 b24Var = a34Var.u1;
                            if (b24Var != null && b24Var.A()) {
                                i2 = 0;
                            } else {
                                i2 = 1;
                            }
                            g24Var.g1(i2, 0);
                        }
                        if (i == a34Var.t0) {
                            ArrayList arrayList2 = ef7.s1(i7).y3;
                            if (!arrayList2.isEmpty()) {
                                i24Var.a((String) arrayList2.get(0), true);
                            }
                        }
                    }
                    a34Var.D(2);
                    return;
                }
                return;
            default:
                m04 m04Var = a34Var.H0;
                ArrayList arrayList3 = a34Var.e1;
                n04 n04Var = a34Var.C0;
                s24 s24Var = a34Var.z0;
                i04 i04Var = a34Var.E0;
                if (!a34Var.T0) {
                    if (i == a34Var.I1) {
                        a34Var.u1.g(new aac(a34Var.getContext(), new v04(a34Var), a34Var.y1, a34Var.z1, a34Var.A1, null, a34Var.a2));
                        return;
                    }
                    if (m04Var != null && (n24Var = m04Var.r) != null && n24Var.getSelectedCategory() != null) {
                        m04Var.b(null, false);
                        n24Var.L1(null);
                    }
                    if (i == a34Var.G1) {
                        i04Var.F0();
                        a34Var.F(s24Var.E("recent"), 0);
                        a34Var.D(0);
                        int i9 = a34Var.G1;
                        if (i9 > 0) {
                            i6 = i9;
                        } else {
                            i6 = a34Var.F1;
                        }
                        n04Var.k(i9, i6);
                        return;
                    } else if (i == a34Var.H1) {
                        i04Var.F0();
                        a34Var.F(s24Var.E("fav"), 0);
                        a34Var.D(0);
                        int i10 = a34Var.H1;
                        if (i10 > 0) {
                            i5 = i10;
                        } else {
                            i5 = a34Var.F1;
                        }
                        n04Var.k(i10, i5);
                        return;
                    } else if (i == a34Var.J1) {
                        i04Var.F0();
                        a34Var.F(s24Var.E("premium"), 0);
                        a34Var.D(0);
                        int i11 = a34Var.J1;
                        if (i11 > 0) {
                            i4 = i11;
                        } else {
                            i4 = a34Var.F1;
                        }
                        n04Var.k(i11, i4);
                        return;
                    } else {
                        int i12 = i - a34Var.F1;
                        if (i12 < arrayList3.size()) {
                            if (i12 >= arrayList3.size()) {
                                i12 = arrayList3.size() - 1;
                            }
                            a34Var.J0 = false;
                            i04Var.F0();
                            a34Var.F(s24Var.E(arrayList3.get(i12)), 0);
                            a34Var.D(0);
                            a34Var.m(0);
                            int i13 = a34Var.H1;
                            if (i13 <= 0 && (i13 = a34Var.G1) <= 0) {
                                i13 = a34Var.F1;
                            }
                            n04Var.k(i, i13);
                            a34Var.Y1 = false;
                            a34Var.Z();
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
        a34 a34Var = this.b;
        int i7 = a34Var.D1;
        int[] iArr = a34Var.E1;
        n14 n14Var = a34Var.Q;
        nx3 nx3Var = a34Var.C1;
        if (view instanceof j24) {
            j24 j24Var = (j24) view;
            ub9 ub9Var = null;
            if (j24Var.c) {
                View G = n14Var.G(view);
                if (G != null) {
                    ub9Var = n14Var.U(G);
                }
                if (ub9Var != null && ub9Var.b() <= a34Var.getRecentEmoji().size()) {
                    a34Var.u1.n();
                }
                n14Var.D1(view);
                return true;
            } else if (j24Var.getSpan() == null && (str = (String) j24Var.getTag()) != null) {
                String replace = str.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                if (!j24Var.c) {
                    str2 = (String) bw3.j.get(replace);
                } else {
                    str2 = null;
                }
                if (tr2.a(replace, null, null) != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z || vx3.l.contains(replace)) {
                    a34Var.S1 = j24Var;
                    a34Var.V1 = a34Var.T1;
                    a34Var.W1 = a34Var.U1;
                    if (z) {
                        replace = a34.c(replace, str2);
                    } else {
                        int indexOf = tr2.a.indexOf(str2) + 1;
                        mx3 mx3Var = nx3Var.c;
                        int[] iArr2 = mx3Var.n;
                        if (iArr2[0] != indexOf) {
                            iArr2[0] = indexOf;
                            mx3Var.invalidate();
                        }
                    }
                    nx3Var.getClass();
                    mx3 mx3Var2 = nx3Var.c;
                    int i8 = nx3Var.e;
                    if (tr2.a(replace, null, null) != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    nx3Var.d = z2;
                    int i9 = 3;
                    Drawable[] drawableArr = mx3Var2.b;
                    int[] iArr3 = mx3Var2.n;
                    mx3Var2.f = z2;
                    mx3Var2.e = replace;
                    int i10 = 5;
                    if (z2) {
                        drawableArr[0] = tr2.a(replace, -1, -1);
                        drawableArr[1] = tr2.a(mx3Var2.e, 0, -2);
                        drawableArr[2] = tr2.a(mx3Var2.e, 1, -2);
                        drawableArr[3] = tr2.a(mx3Var2.e, 2, -2);
                        drawableArr[4] = tr2.a(mx3Var2.e, 3, -2);
                        drawableArr[5] = tr2.a(mx3Var2.e, 4, -2);
                        drawableArr[6] = tr2.a(mx3Var2.e, -2, 0);
                        drawableArr[7] = tr2.a(mx3Var2.e, -2, 1);
                        drawableArr[8] = tr2.a(mx3Var2.e, -2, 2);
                        drawableArr[9] = tr2.a(mx3Var2.e, -2, 3);
                        drawableArr[10] = tr2.a(mx3Var2.e, -2, 4);
                        Pair c = tr2.c(replace);
                        if (c != null) {
                            int intValue = ((Integer) c.first).intValue();
                            if (iArr3[0] != intValue) {
                                iArr3[0] = intValue;
                                mx3Var2.invalidate();
                            }
                            int intValue2 = ((Integer) c.second).intValue();
                            if (iArr3[1] != intValue2) {
                                iArr3[1] = intValue2;
                                mx3Var2.invalidate();
                            }
                            if (iArr3[0] == iArr3[1]) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            mx3Var2.H = z3;
                        }
                        mx3Var2.J = true;
                    } else {
                        for (int i11 = 0; i11 < 6; i11++) {
                            if (i11 != 0) {
                                str3 = a34.c(replace, (String) tr2.a.get(i11 - 1));
                            } else {
                                str3 = replace;
                            }
                            drawableArr[i11] = bw3.f(str3);
                        }
                    }
                    mx3Var2.invalidate();
                    int i12 = i8 * 6;
                    if (nx3Var.d) {
                        i2 = 3;
                    } else {
                        i2 = 0;
                    }
                    nx3Var.setWidth(hl.M(i2 + 30) + i12);
                    float f3 = 15.0f;
                    if (nx3Var.d) {
                        f = 11.66f;
                    } else {
                        f = 15.0f;
                    }
                    int M = hl.M(f);
                    if (nx3Var.d) {
                        i3 = 2;
                    } else {
                        i3 = 1;
                    }
                    nx3Var.setHeight((i3 * i8) + M);
                    int i13 = i8 * 6;
                    if (!nx3Var.d) {
                        i9 = 0;
                    }
                    int M2 = hl.M(i9 + 30) + i13;
                    if (nx3Var.d) {
                        f3 = 11.66f;
                    }
                    int M3 = hl.M(f3);
                    if (nx3Var.d) {
                        i4 = 2;
                    } else {
                        i4 = 1;
                    }
                    int i14 = (i4 * i8) + M3;
                    j24Var.getLocationOnScreen(iArr);
                    if (!nx3Var.d) {
                        int i15 = mx3Var2.n[0];
                        int i16 = i15 * i7;
                        int i17 = i15 << 2;
                        if (!hl.P1()) {
                            i10 = 1;
                        }
                        i5 = hl.M(i17 - i10) + i16;
                    } else {
                        i5 = 0;
                    }
                    if (iArr[0] - i5 < hl.M(5.0f)) {
                        i5 = b00.A(5.0f, iArr[0] - i5, i5);
                    } else {
                        int i18 = (iArr[0] - i5) + M2;
                        Point point = hl.q;
                        if (i18 > point.x - hl.M(5.0f)) {
                            i5 += ((iArr[0] - i5) + M2) - (point.x - hl.M(5.0f));
                        }
                    }
                    int i19 = -i5;
                    if (j24Var.getTop() < 0) {
                        i6 = j24Var.getTop();
                    } else {
                        i6 = 0;
                    }
                    if (hl.P1()) {
                        f2 = 30.0f;
                    } else {
                        f2 = 22.0f;
                    }
                    mx3Var2.setArrowX((hl.M(f2) - i19) + ((int) hl.O(0.5f)));
                    nx3Var.setFocusable(true);
                    nx3Var.showAsDropDown(view, i19, (((view.getMeasuredHeight() - i7) / 2) + ((-view.getMeasuredHeight()) - i14)) - i6);
                    a34Var.h.requestDisallowInterceptTouchEvent(true);
                    n14Var.h1(true);
                    n14Var.D1(view);
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void j(int i) {
        a34 a34Var = this.b;
        gr3 gr3Var = a34Var.k2;
        if (Build.VERSION.SDK_INT >= 31 && gr3Var != null) {
            if (uxd.a(i, 4)) {
                gr3Var.h(a34Var.n2.e());
            }
            gr3Var.e(a34Var.l2, a34Var.getWidth(), a34Var.getHeight());
        }
    }

    @Override
    public final void X(float f, int i) {
    }
}
