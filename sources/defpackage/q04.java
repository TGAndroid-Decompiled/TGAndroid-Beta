package defpackage;

import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;
public final class q04 implements g15, jb9, oz9, z94 {
    public final byte a;
    public final x34 b;

    public q04(x34 x34Var, byte b) {
        this.a = b;
        this.b = x34Var;
    }

    @Override
    public final void a(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        k34 k34Var;
        byte b = this.a;
        x34 x34Var = this.b;
        switch (b) {
            case 2:
                d34 d34Var = x34Var.j0;
                int i7 = x34Var.d1;
                c34 c34Var = x34Var.o0;
                f34 f34Var = x34Var.l0;
                if (i != x34Var.t0 || !c34Var.y.isEmpty()) {
                    x34Var.i0.G0();
                    x34Var.q0.k(i, 0);
                    if (i != x34Var.s0 && i != x34Var.t0) {
                        ArrayList arrayList = fg7.s1(i7).y3;
                        x34Var.k0.H((String) arrayList.get(i - x34Var.u0));
                        int i8 = i - x34Var.u0;
                        if (i8 > 0) {
                            f34Var.a((String) arrayList.get(i8 - 1), true);
                        }
                        if (i - x34Var.u0 < arrayList.size() - 1) {
                            f34Var.a((String) arrayList.get((i - x34Var.u0) + 1), true);
                        }
                    } else {
                        x34Var.p0.d.setText("");
                        if (i == x34Var.t0 && (i3 = c34Var.J) >= 1) {
                            d34Var.g1(i3, -gl.M(4.0f));
                        } else {
                            y24 y24Var = x34Var.u1;
                            if (y24Var != null && y24Var.A()) {
                                i2 = 0;
                            } else {
                                i2 = 1;
                            }
                            d34Var.g1(i2, 0);
                        }
                        if (i == x34Var.t0) {
                            ArrayList arrayList2 = fg7.s1(i7).y3;
                            if (!arrayList2.isEmpty()) {
                                f34Var.a((String) arrayList2.get(0), true);
                            }
                        }
                    }
                    x34Var.E(2);
                    return;
                }
                return;
            default:
                j14 j14Var = x34Var.H0;
                ArrayList arrayList3 = x34Var.e1;
                k14 k14Var = x34Var.C0;
                p34 p34Var = x34Var.z0;
                f14 f14Var = x34Var.E0;
                if (!x34Var.T0) {
                    if (i == x34Var.I1) {
                        x34Var.u1.g(new fbc(x34Var.getContext(), new s14(x34Var), x34Var.y1, x34Var.z1, x34Var.A1, null, x34Var.a2));
                        return;
                    }
                    if (j14Var != null && (k34Var = j14Var.r) != null && k34Var.getSelectedCategory() != null) {
                        j14Var.b(null, false);
                        k34Var.O1(null);
                    }
                    if (i == x34Var.G1) {
                        f14Var.G0();
                        x34Var.G(p34Var.E("recent"), 0);
                        x34Var.E(0);
                        int i9 = x34Var.G1;
                        if (i9 > 0) {
                            i6 = i9;
                        } else {
                            i6 = x34Var.F1;
                        }
                        k14Var.k(i9, i6);
                        return;
                    } else if (i == x34Var.H1) {
                        f14Var.G0();
                        x34Var.G(p34Var.E("fav"), 0);
                        x34Var.E(0);
                        int i10 = x34Var.H1;
                        if (i10 > 0) {
                            i5 = i10;
                        } else {
                            i5 = x34Var.F1;
                        }
                        k14Var.k(i10, i5);
                        return;
                    } else if (i == x34Var.J1) {
                        f14Var.G0();
                        x34Var.G(p34Var.E("premium"), 0);
                        x34Var.E(0);
                        int i11 = x34Var.J1;
                        if (i11 > 0) {
                            i4 = i11;
                        } else {
                            i4 = x34Var.F1;
                        }
                        k14Var.k(i11, i4);
                        return;
                    } else {
                        int i12 = i - x34Var.F1;
                        if (i12 < arrayList3.size()) {
                            if (i12 >= arrayList3.size()) {
                                i12 = arrayList3.size() - 1;
                            }
                            x34Var.J0 = false;
                            f14Var.G0();
                            x34Var.G(p34Var.E(arrayList3.get(i12)), 0);
                            x34Var.E(0);
                            x34Var.m(0);
                            int i13 = x34Var.H1;
                            if (i13 <= 0 && (i13 = x34Var.G1) <= 0) {
                                i13 = x34Var.F1;
                            }
                            k14Var.k(i, i13);
                            x34Var.Y1 = false;
                            x34Var.Z();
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
        x34 x34Var = this.b;
        int i7 = x34Var.D1;
        int[] iArr = x34Var.E1;
        k24 k24Var = x34Var.Q;
        ly3 ly3Var = x34Var.C1;
        if (view instanceof g34) {
            g34 g34Var = (g34) view;
            yc9 yc9Var = null;
            if (g34Var.c) {
                View G = k24Var.G(view);
                if (G != null) {
                    yc9Var = k24Var.U(G);
                }
                if (yc9Var != null && yc9Var.b() <= x34Var.getRecentEmoji().size()) {
                    x34Var.u1.n();
                }
                k24Var.G1(view);
                return true;
            } else if (g34Var.getSpan() == null && (str = (String) g34Var.getTag()) != null) {
                String replace = str.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                if (!g34Var.c) {
                    str2 = (String) zw3.j.get(replace);
                } else {
                    str2 = null;
                }
                if (ms2.a(replace, null, null) != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z || ty3.l.contains(replace)) {
                    x34Var.S1 = g34Var;
                    x34Var.V1 = x34Var.T1;
                    x34Var.W1 = x34Var.U1;
                    if (z) {
                        replace = x34.c(replace, str2);
                    } else {
                        int indexOf = ms2.a.indexOf(str2) + 1;
                        ky3 ky3Var = ly3Var.c;
                        int[] iArr2 = ky3Var.n;
                        if (iArr2[0] != indexOf) {
                            iArr2[0] = indexOf;
                            ky3Var.invalidate();
                        }
                    }
                    ly3Var.getClass();
                    ky3 ky3Var2 = ly3Var.c;
                    int i8 = ly3Var.e;
                    if (ms2.a(replace, null, null) != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ly3Var.d = z2;
                    int i9 = 3;
                    Drawable[] drawableArr = ky3Var2.b;
                    int[] iArr3 = ky3Var2.n;
                    ky3Var2.f = z2;
                    ky3Var2.e = replace;
                    int i10 = 5;
                    if (z2) {
                        drawableArr[0] = ms2.a(replace, -1, -1);
                        drawableArr[1] = ms2.a(ky3Var2.e, 0, -2);
                        drawableArr[2] = ms2.a(ky3Var2.e, 1, -2);
                        drawableArr[3] = ms2.a(ky3Var2.e, 2, -2);
                        drawableArr[4] = ms2.a(ky3Var2.e, 3, -2);
                        drawableArr[5] = ms2.a(ky3Var2.e, 4, -2);
                        drawableArr[6] = ms2.a(ky3Var2.e, -2, 0);
                        drawableArr[7] = ms2.a(ky3Var2.e, -2, 1);
                        drawableArr[8] = ms2.a(ky3Var2.e, -2, 2);
                        drawableArr[9] = ms2.a(ky3Var2.e, -2, 3);
                        drawableArr[10] = ms2.a(ky3Var2.e, -2, 4);
                        Pair c = ms2.c(replace);
                        if (c != null) {
                            int intValue = ((Integer) c.first).intValue();
                            if (iArr3[0] != intValue) {
                                iArr3[0] = intValue;
                                ky3Var2.invalidate();
                            }
                            int intValue2 = ((Integer) c.second).intValue();
                            if (iArr3[1] != intValue2) {
                                iArr3[1] = intValue2;
                                ky3Var2.invalidate();
                            }
                            if (iArr3[0] == iArr3[1]) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            ky3Var2.H = z3;
                        }
                        ky3Var2.J = true;
                    } else {
                        for (int i11 = 0; i11 < 6; i11++) {
                            if (i11 != 0) {
                                str3 = x34.c(replace, (String) ms2.a.get(i11 - 1));
                            } else {
                                str3 = replace;
                            }
                            drawableArr[i11] = zw3.f(str3);
                        }
                    }
                    ky3Var2.invalidate();
                    int i12 = i8 * 6;
                    if (ly3Var.d) {
                        i2 = 3;
                    } else {
                        i2 = 0;
                    }
                    ly3Var.setWidth(gl.M(i2 + 30) + i12);
                    float f3 = 15.0f;
                    if (ly3Var.d) {
                        f = 11.66f;
                    } else {
                        f = 15.0f;
                    }
                    int M = gl.M(f);
                    if (ly3Var.d) {
                        i3 = 2;
                    } else {
                        i3 = 1;
                    }
                    ly3Var.setHeight((i3 * i8) + M);
                    int i13 = i8 * 6;
                    if (!ly3Var.d) {
                        i9 = 0;
                    }
                    int M2 = gl.M(i9 + 30) + i13;
                    if (ly3Var.d) {
                        f3 = 11.66f;
                    }
                    int M3 = gl.M(f3);
                    if (ly3Var.d) {
                        i4 = 2;
                    } else {
                        i4 = 1;
                    }
                    int i14 = (i4 * i8) + M3;
                    g34Var.getLocationOnScreen(iArr);
                    if (!ly3Var.d) {
                        int i15 = ky3Var2.n[0];
                        int i16 = i15 * i7;
                        int i17 = i15 << 2;
                        if (!gl.P1()) {
                            i10 = 1;
                        }
                        i5 = gl.M(i17 - i10) + i16;
                    } else {
                        i5 = 0;
                    }
                    if (iArr[0] - i5 < gl.M(5.0f)) {
                        i5 = m00.A(5.0f, iArr[0] - i5, i5);
                    } else {
                        int i18 = (iArr[0] - i5) + M2;
                        Point point = gl.q;
                        if (i18 > point.x - gl.M(5.0f)) {
                            i5 += ((iArr[0] - i5) + M2) - (point.x - gl.M(5.0f));
                        }
                    }
                    int i19 = -i5;
                    if (g34Var.getTop() < 0) {
                        i6 = g34Var.getTop();
                    } else {
                        i6 = 0;
                    }
                    if (gl.P1()) {
                        f2 = 30.0f;
                    } else {
                        f2 = 22.0f;
                    }
                    ky3Var2.setArrowX((gl.M(f2) - i19) + ((int) gl.O(0.5f)));
                    ly3Var.setFocusable(true);
                    ly3Var.showAsDropDown(view, i19, (((view.getMeasuredHeight() - i7) / 2) + ((-view.getMeasuredHeight()) - i14)) - i6);
                    x34Var.h.requestDisallowInterceptTouchEvent(true);
                    k24Var.i1(true);
                    k24Var.G1(view);
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void o(int i) {
        x34 x34Var = this.b;
        bs3 bs3Var = x34Var.k2;
        if (Build.VERSION.SDK_INT >= 31 && bs3Var != null) {
            if (azd.a(i, 4)) {
                bs3Var.h(x34Var.n2.e());
            }
            bs3Var.e(x34Var.l2, x34Var.getWidth(), x34Var.getHeight());
        }
    }

    @Override
    public final void v(int i, float f, float f2, aa4 aa4Var) {
        this.b.S();
    }

    @Override
    public final void D(float f, int i) {
    }
}
