package defpackage;

import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;
public final class k14 implements z15, bc9, e0a, sa4 {
    public final byte a;
    public final r44 b;

    public k14(r44 r44Var, byte b) {
        this.a = b;
        this.b = r44Var;
    }

    @Override
    public final void D(int i, float f, float f2, ta4 ta4Var) {
        this.b.S();
    }

    @Override
    public final void a(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        e44 e44Var;
        byte b = this.a;
        r44 r44Var = this.b;
        switch (b) {
            case 2:
                x34 x34Var = r44Var.j0;
                int i7 = r44Var.d1;
                w34 w34Var = r44Var.o0;
                z34 z34Var = r44Var.l0;
                if (i != r44Var.t0 || !w34Var.y.isEmpty()) {
                    r44Var.i0.G0();
                    r44Var.q0.k(i, 0);
                    if (i != r44Var.s0 && i != r44Var.t0) {
                        ArrayList arrayList = yg7.s1(i7).y3;
                        r44Var.k0.H((String) arrayList.get(i - r44Var.u0));
                        int i8 = i - r44Var.u0;
                        if (i8 > 0) {
                            z34Var.a((String) arrayList.get(i8 - 1), true);
                        }
                        if (i - r44Var.u0 < arrayList.size() - 1) {
                            z34Var.a((String) arrayList.get((i - r44Var.u0) + 1), true);
                        }
                    } else {
                        r44Var.p0.d.setText("");
                        if (i == r44Var.t0 && (i3 = w34Var.J) >= 1) {
                            x34Var.g1(i3, -ol.M(4.0f));
                        } else {
                            s34 s34Var = r44Var.u1;
                            if (s34Var != null && s34Var.A()) {
                                i2 = 0;
                            } else {
                                i2 = 1;
                            }
                            x34Var.g1(i2, 0);
                        }
                        if (i == r44Var.t0) {
                            ArrayList arrayList2 = yg7.s1(i7).y3;
                            if (!arrayList2.isEmpty()) {
                                z34Var.a((String) arrayList2.get(0), true);
                            }
                        }
                    }
                    r44Var.C(2);
                    return;
                }
                return;
            default:
                d24 d24Var = r44Var.H0;
                ArrayList arrayList3 = r44Var.e1;
                e24 e24Var = r44Var.C0;
                j44 j44Var = r44Var.z0;
                z14 z14Var = r44Var.E0;
                if (!r44Var.T0) {
                    if (i == r44Var.I1) {
                        r44Var.u1.g(new acc(r44Var.getContext(), new m24(r44Var), r44Var.y1, r44Var.z1, r44Var.A1, null, r44Var.a2));
                        return;
                    }
                    if (d24Var != null && (e44Var = d24Var.r) != null && e44Var.getSelectedCategory() != null) {
                        d24Var.b(null, false);
                        e44Var.P1(null);
                    }
                    if (i == r44Var.G1) {
                        z14Var.G0();
                        r44Var.F(j44Var.E("recent"), 0);
                        r44Var.C(0);
                        int i9 = r44Var.G1;
                        if (i9 > 0) {
                            i6 = i9;
                        } else {
                            i6 = r44Var.F1;
                        }
                        e24Var.k(i9, i6);
                        return;
                    } else if (i == r44Var.H1) {
                        z14Var.G0();
                        r44Var.F(j44Var.E("fav"), 0);
                        r44Var.C(0);
                        int i10 = r44Var.H1;
                        if (i10 > 0) {
                            i5 = i10;
                        } else {
                            i5 = r44Var.F1;
                        }
                        e24Var.k(i10, i5);
                        return;
                    } else if (i == r44Var.J1) {
                        z14Var.G0();
                        r44Var.F(j44Var.E("premium"), 0);
                        r44Var.C(0);
                        int i11 = r44Var.J1;
                        if (i11 > 0) {
                            i4 = i11;
                        } else {
                            i4 = r44Var.F1;
                        }
                        e24Var.k(i11, i4);
                        return;
                    } else {
                        int i12 = i - r44Var.F1;
                        if (i12 < arrayList3.size()) {
                            if (i12 >= arrayList3.size()) {
                                i12 = arrayList3.size() - 1;
                            }
                            r44Var.J0 = false;
                            z14Var.G0();
                            r44Var.F(j44Var.E(arrayList3.get(i12)), 0);
                            r44Var.C(0);
                            r44Var.m(0);
                            int i13 = r44Var.H1;
                            if (i13 <= 0 && (i13 = r44Var.G1) <= 0) {
                                i13 = r44Var.F1;
                            }
                            e24Var.k(i, i13);
                            r44Var.Y1 = false;
                            r44Var.Z();
                            return;
                        }
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final boolean c(int i, View view) {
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
        r44 r44Var = this.b;
        int i7 = r44Var.D1;
        int[] iArr = r44Var.E1;
        e34 e34Var = r44Var.Q;
        ez3 ez3Var = r44Var.C1;
        if (view instanceof a44) {
            a44 a44Var = (a44) view;
            od9 od9Var = null;
            if (a44Var.c) {
                View G = e34Var.G(view);
                if (G != null) {
                    od9Var = e34Var.U(G);
                }
                if (od9Var != null && od9Var.b() <= r44Var.getRecentEmoji().size()) {
                    r44Var.u1.n();
                }
                e34Var.H1(view);
                return true;
            } else if (a44Var.getSpan() == null && (str = (String) a44Var.getTag()) != null) {
                String replace = str.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                if (!a44Var.c) {
                    str2 = (String) sx3.j.get(replace);
                } else {
                    str2 = null;
                }
                if (et2.a(replace, null, null) != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z || mz3.l.contains(replace)) {
                    r44Var.S1 = a44Var;
                    r44Var.V1 = r44Var.T1;
                    r44Var.W1 = r44Var.U1;
                    if (z) {
                        replace = r44.c(replace, str2);
                    } else {
                        int indexOf = et2.a.indexOf(str2) + 1;
                        dz3 dz3Var = ez3Var.c;
                        int[] iArr2 = dz3Var.n;
                        if (iArr2[0] != indexOf) {
                            iArr2[0] = indexOf;
                            dz3Var.invalidate();
                        }
                    }
                    ez3Var.getClass();
                    dz3 dz3Var2 = ez3Var.c;
                    int i8 = ez3Var.e;
                    if (et2.a(replace, null, null) != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ez3Var.d = z2;
                    int i9 = 3;
                    Drawable[] drawableArr = dz3Var2.b;
                    int[] iArr3 = dz3Var2.n;
                    dz3Var2.f = z2;
                    dz3Var2.e = replace;
                    int i10 = 5;
                    if (z2) {
                        drawableArr[0] = et2.a(replace, -1, -1);
                        drawableArr[1] = et2.a(dz3Var2.e, 0, -2);
                        drawableArr[2] = et2.a(dz3Var2.e, 1, -2);
                        drawableArr[3] = et2.a(dz3Var2.e, 2, -2);
                        drawableArr[4] = et2.a(dz3Var2.e, 3, -2);
                        drawableArr[5] = et2.a(dz3Var2.e, 4, -2);
                        drawableArr[6] = et2.a(dz3Var2.e, -2, 0);
                        drawableArr[7] = et2.a(dz3Var2.e, -2, 1);
                        drawableArr[8] = et2.a(dz3Var2.e, -2, 2);
                        drawableArr[9] = et2.a(dz3Var2.e, -2, 3);
                        drawableArr[10] = et2.a(dz3Var2.e, -2, 4);
                        Pair c = et2.c(replace);
                        if (c != null) {
                            int intValue = ((Integer) c.first).intValue();
                            if (iArr3[0] != intValue) {
                                iArr3[0] = intValue;
                                dz3Var2.invalidate();
                            }
                            int intValue2 = ((Integer) c.second).intValue();
                            if (iArr3[1] != intValue2) {
                                iArr3[1] = intValue2;
                                dz3Var2.invalidate();
                            }
                            if (iArr3[0] == iArr3[1]) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            dz3Var2.H = z3;
                        }
                        dz3Var2.J = true;
                    } else {
                        for (int i11 = 0; i11 < 6; i11++) {
                            if (i11 != 0) {
                                str3 = r44.c(replace, (String) et2.a.get(i11 - 1));
                            } else {
                                str3 = replace;
                            }
                            drawableArr[i11] = sx3.f(str3);
                        }
                    }
                    dz3Var2.invalidate();
                    int i12 = i8 * 6;
                    if (ez3Var.d) {
                        i2 = 3;
                    } else {
                        i2 = 0;
                    }
                    ez3Var.setWidth(ol.M(i2 + 30) + i12);
                    float f3 = 15.0f;
                    if (ez3Var.d) {
                        f = 11.66f;
                    } else {
                        f = 15.0f;
                    }
                    int M = ol.M(f);
                    if (ez3Var.d) {
                        i3 = 2;
                    } else {
                        i3 = 1;
                    }
                    ez3Var.setHeight((i3 * i8) + M);
                    int i13 = i8 * 6;
                    if (!ez3Var.d) {
                        i9 = 0;
                    }
                    int M2 = ol.M(i9 + 30) + i13;
                    if (ez3Var.d) {
                        f3 = 11.66f;
                    }
                    int M3 = ol.M(f3);
                    if (ez3Var.d) {
                        i4 = 2;
                    } else {
                        i4 = 1;
                    }
                    int i14 = (i4 * i8) + M3;
                    a44Var.getLocationOnScreen(iArr);
                    if (!ez3Var.d) {
                        int i15 = dz3Var2.n[0];
                        int i16 = i15 * i7;
                        int i17 = i15 << 2;
                        if (!ol.P1()) {
                            i10 = 1;
                        }
                        i5 = ol.M(i17 - i10) + i16;
                    } else {
                        i5 = 0;
                    }
                    if (iArr[0] - i5 < ol.M(5.0f)) {
                        i5 = z00.A(5.0f, iArr[0] - i5, i5);
                    } else {
                        int i18 = (iArr[0] - i5) + M2;
                        Point point = ol.q;
                        if (i18 > point.x - ol.M(5.0f)) {
                            i5 += ((iArr[0] - i5) + M2) - (point.x - ol.M(5.0f));
                        }
                    }
                    int i19 = -i5;
                    if (a44Var.getTop() < 0) {
                        i6 = a44Var.getTop();
                    } else {
                        i6 = 0;
                    }
                    if (ol.P1()) {
                        f2 = 30.0f;
                    } else {
                        f2 = 22.0f;
                    }
                    dz3Var2.setArrowX((ol.M(f2) - i19) + ((int) ol.O(0.5f)));
                    ez3Var.setFocusable(true);
                    ez3Var.showAsDropDown(view, i19, (((view.getMeasuredHeight() - i7) / 2) + ((-view.getMeasuredHeight()) - i14)) - i6);
                    r44Var.h.requestDisallowInterceptTouchEvent(true);
                    e34Var.i1(true);
                    e34Var.H1(view);
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void o(int i) {
        r44 r44Var = this.b;
        us3 us3Var = r44Var.k2;
        if (Build.VERSION.SDK_INT >= 31 && us3Var != null) {
            if (a0e.a(i, 4)) {
                us3Var.h(r44Var.n2.e());
            }
            us3Var.e(r44Var.l2, r44Var.getWidth(), r44Var.getHeight());
        }
    }

    @Override
    public final void G(float f, int i) {
    }
}
