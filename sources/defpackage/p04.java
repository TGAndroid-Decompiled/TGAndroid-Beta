package defpackage;

import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;
public final class p04 implements f15, gb9, lz9, y94 {
    public final byte a;
    public final w34 b;

    public p04(w34 w34Var, byte b) {
        this.a = b;
        this.b = w34Var;
    }

    @Override
    public final void a(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        j34 j34Var;
        byte b = this.a;
        w34 w34Var = this.b;
        switch (b) {
            case 2:
                c34 c34Var = w34Var.j0;
                int i7 = w34Var.d1;
                b34 b34Var = w34Var.o0;
                e34 e34Var = w34Var.l0;
                if (i != w34Var.t0 || !b34Var.y.isEmpty()) {
                    w34Var.i0.G0();
                    w34Var.q0.k(i, 0);
                    if (i != w34Var.s0 && i != w34Var.t0) {
                        ArrayList arrayList = fg7.s1(i7).y3;
                        w34Var.k0.H((String) arrayList.get(i - w34Var.u0));
                        int i8 = i - w34Var.u0;
                        if (i8 > 0) {
                            e34Var.a((String) arrayList.get(i8 - 1), true);
                        }
                        if (i - w34Var.u0 < arrayList.size() - 1) {
                            e34Var.a((String) arrayList.get((i - w34Var.u0) + 1), true);
                        }
                    } else {
                        w34Var.p0.d.setText("");
                        if (i == w34Var.t0 && (i3 = b34Var.J) >= 1) {
                            c34Var.g1(i3, -gl.M(4.0f));
                        } else {
                            x24 x24Var = w34Var.u1;
                            if (x24Var != null && x24Var.A()) {
                                i2 = 0;
                            } else {
                                i2 = 1;
                            }
                            c34Var.g1(i2, 0);
                        }
                        if (i == w34Var.t0) {
                            ArrayList arrayList2 = fg7.s1(i7).y3;
                            if (!arrayList2.isEmpty()) {
                                e34Var.a((String) arrayList2.get(0), true);
                            }
                        }
                    }
                    w34Var.E(2);
                    return;
                }
                return;
            default:
                i14 i14Var = w34Var.H0;
                ArrayList arrayList3 = w34Var.e1;
                j14 j14Var = w34Var.C0;
                o34 o34Var = w34Var.z0;
                e14 e14Var = w34Var.E0;
                if (!w34Var.T0) {
                    if (i == w34Var.I1) {
                        w34Var.u1.g(new cbc(w34Var.getContext(), new r14(w34Var), w34Var.y1, w34Var.z1, w34Var.A1, null, w34Var.a2));
                        return;
                    }
                    if (i14Var != null && (j34Var = i14Var.r) != null && j34Var.getSelectedCategory() != null) {
                        i14Var.b(null, false);
                        j34Var.O1(null);
                    }
                    if (i == w34Var.G1) {
                        e14Var.G0();
                        w34Var.G(o34Var.E("recent"), 0);
                        w34Var.E(0);
                        int i9 = w34Var.G1;
                        if (i9 > 0) {
                            i6 = i9;
                        } else {
                            i6 = w34Var.F1;
                        }
                        j14Var.k(i9, i6);
                        return;
                    } else if (i == w34Var.H1) {
                        e14Var.G0();
                        w34Var.G(o34Var.E("fav"), 0);
                        w34Var.E(0);
                        int i10 = w34Var.H1;
                        if (i10 > 0) {
                            i5 = i10;
                        } else {
                            i5 = w34Var.F1;
                        }
                        j14Var.k(i10, i5);
                        return;
                    } else if (i == w34Var.J1) {
                        e14Var.G0();
                        w34Var.G(o34Var.E("premium"), 0);
                        w34Var.E(0);
                        int i11 = w34Var.J1;
                        if (i11 > 0) {
                            i4 = i11;
                        } else {
                            i4 = w34Var.F1;
                        }
                        j14Var.k(i11, i4);
                        return;
                    } else {
                        int i12 = i - w34Var.F1;
                        if (i12 < arrayList3.size()) {
                            if (i12 >= arrayList3.size()) {
                                i12 = arrayList3.size() - 1;
                            }
                            w34Var.J0 = false;
                            e14Var.G0();
                            w34Var.G(o34Var.E(arrayList3.get(i12)), 0);
                            w34Var.E(0);
                            w34Var.m(0);
                            int i13 = w34Var.H1;
                            if (i13 <= 0 && (i13 = w34Var.G1) <= 0) {
                                i13 = w34Var.F1;
                            }
                            j14Var.k(i, i13);
                            w34Var.Y1 = false;
                            w34Var.Z();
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
        w34 w34Var = this.b;
        int i7 = w34Var.D1;
        int[] iArr = w34Var.E1;
        j24 j24Var = w34Var.Q;
        ky3 ky3Var = w34Var.C1;
        if (view instanceof f34) {
            f34 f34Var = (f34) view;
            vc9 vc9Var = null;
            if (f34Var.c) {
                View G = j24Var.G(view);
                if (G != null) {
                    vc9Var = j24Var.U(G);
                }
                if (vc9Var != null && vc9Var.b() <= w34Var.getRecentEmoji().size()) {
                    w34Var.u1.n();
                }
                j24Var.G1(view);
                return true;
            } else if (f34Var.getSpan() == null && (str = (String) f34Var.getTag()) != null) {
                String replace = str.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                if (!f34Var.c) {
                    str2 = (String) yw3.j.get(replace);
                } else {
                    str2 = null;
                }
                if (ms2.a(replace, null, null) != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z || sy3.l.contains(replace)) {
                    w34Var.S1 = f34Var;
                    w34Var.V1 = w34Var.T1;
                    w34Var.W1 = w34Var.U1;
                    if (z) {
                        replace = w34.c(replace, str2);
                    } else {
                        int indexOf = ms2.a.indexOf(str2) + 1;
                        jy3 jy3Var = ky3Var.c;
                        int[] iArr2 = jy3Var.n;
                        if (iArr2[0] != indexOf) {
                            iArr2[0] = indexOf;
                            jy3Var.invalidate();
                        }
                    }
                    ky3Var.getClass();
                    jy3 jy3Var2 = ky3Var.c;
                    int i8 = ky3Var.e;
                    if (ms2.a(replace, null, null) != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ky3Var.d = z2;
                    int i9 = 3;
                    Drawable[] drawableArr = jy3Var2.b;
                    int[] iArr3 = jy3Var2.n;
                    jy3Var2.f = z2;
                    jy3Var2.e = replace;
                    int i10 = 5;
                    if (z2) {
                        drawableArr[0] = ms2.a(replace, -1, -1);
                        drawableArr[1] = ms2.a(jy3Var2.e, 0, -2);
                        drawableArr[2] = ms2.a(jy3Var2.e, 1, -2);
                        drawableArr[3] = ms2.a(jy3Var2.e, 2, -2);
                        drawableArr[4] = ms2.a(jy3Var2.e, 3, -2);
                        drawableArr[5] = ms2.a(jy3Var2.e, 4, -2);
                        drawableArr[6] = ms2.a(jy3Var2.e, -2, 0);
                        drawableArr[7] = ms2.a(jy3Var2.e, -2, 1);
                        drawableArr[8] = ms2.a(jy3Var2.e, -2, 2);
                        drawableArr[9] = ms2.a(jy3Var2.e, -2, 3);
                        drawableArr[10] = ms2.a(jy3Var2.e, -2, 4);
                        Pair c = ms2.c(replace);
                        if (c != null) {
                            int intValue = ((Integer) c.first).intValue();
                            if (iArr3[0] != intValue) {
                                iArr3[0] = intValue;
                                jy3Var2.invalidate();
                            }
                            int intValue2 = ((Integer) c.second).intValue();
                            if (iArr3[1] != intValue2) {
                                iArr3[1] = intValue2;
                                jy3Var2.invalidate();
                            }
                            if (iArr3[0] == iArr3[1]) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            jy3Var2.H = z3;
                        }
                        jy3Var2.J = true;
                    } else {
                        for (int i11 = 0; i11 < 6; i11++) {
                            if (i11 != 0) {
                                str3 = w34.c(replace, (String) ms2.a.get(i11 - 1));
                            } else {
                                str3 = replace;
                            }
                            drawableArr[i11] = yw3.f(str3);
                        }
                    }
                    jy3Var2.invalidate();
                    int i12 = i8 * 6;
                    if (ky3Var.d) {
                        i2 = 3;
                    } else {
                        i2 = 0;
                    }
                    ky3Var.setWidth(gl.M(i2 + 30) + i12);
                    float f3 = 15.0f;
                    if (ky3Var.d) {
                        f = 11.66f;
                    } else {
                        f = 15.0f;
                    }
                    int M = gl.M(f);
                    if (ky3Var.d) {
                        i3 = 2;
                    } else {
                        i3 = 1;
                    }
                    ky3Var.setHeight((i3 * i8) + M);
                    int i13 = i8 * 6;
                    if (!ky3Var.d) {
                        i9 = 0;
                    }
                    int M2 = gl.M(i9 + 30) + i13;
                    if (ky3Var.d) {
                        f3 = 11.66f;
                    }
                    int M3 = gl.M(f3);
                    if (ky3Var.d) {
                        i4 = 2;
                    } else {
                        i4 = 1;
                    }
                    int i14 = (i4 * i8) + M3;
                    f34Var.getLocationOnScreen(iArr);
                    if (!ky3Var.d) {
                        int i15 = jy3Var2.n[0];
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
                    if (f34Var.getTop() < 0) {
                        i6 = f34Var.getTop();
                    } else {
                        i6 = 0;
                    }
                    if (gl.P1()) {
                        f2 = 30.0f;
                    } else {
                        f2 = 22.0f;
                    }
                    jy3Var2.setArrowX((gl.M(f2) - i19) + ((int) gl.O(0.5f)));
                    ky3Var.setFocusable(true);
                    ky3Var.showAsDropDown(view, i19, (((view.getMeasuredHeight() - i7) / 2) + ((-view.getMeasuredHeight()) - i14)) - i6);
                    w34Var.h.requestDisallowInterceptTouchEvent(true);
                    j24Var.i1(true);
                    j24Var.G1(view);
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void o(int i) {
        w34 w34Var = this.b;
        as3 as3Var = w34Var.k2;
        if (Build.VERSION.SDK_INT >= 31 && as3Var != null) {
            if (xyd.a(i, 4)) {
                as3Var.h(w34Var.n2.e());
            }
            as3Var.e(w34Var.l2, w34Var.getWidth(), w34Var.getHeight());
        }
    }

    @Override
    public final void v(int i, float f, float f2, z94 z94Var) {
        this.b.S();
    }

    @Override
    public final void D(float f, int i) {
    }
}
