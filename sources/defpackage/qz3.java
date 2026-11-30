package defpackage;

import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;
public final class qz3 implements oz4, b99, fx9, b94 {
    public final byte a;
    public final x24 b;

    public qz3(x24 x24Var, byte b) {
        this.a = b;
        this.b = x24Var;
    }

    @Override
    public final void a(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        k24 k24Var;
        byte b = this.a;
        x24 x24Var = this.b;
        switch (b) {
            case 2:
                d24 d24Var = x24Var.j0;
                int i7 = x24Var.d1;
                c24 c24Var = x24Var.o0;
                f24 f24Var = x24Var.l0;
                if (i != x24Var.t0 || !c24Var.y.isEmpty()) {
                    x24Var.i0.F0();
                    x24Var.q0.k(i, 0);
                    if (i != x24Var.s0 && i != x24Var.t0) {
                        ArrayList arrayList = ce7.s1(i7).y3;
                        x24Var.k0.H((String) arrayList.get(i - x24Var.u0));
                        int i8 = i - x24Var.u0;
                        if (i8 > 0) {
                            f24Var.a((String) arrayList.get(i8 - 1), true);
                        }
                        if (i - x24Var.u0 < arrayList.size() - 1) {
                            f24Var.a((String) arrayList.get((i - x24Var.u0) + 1), true);
                        }
                    } else {
                        x24Var.p0.d.setText("");
                        if (i == x24Var.t0 && (i3 = c24Var.J) >= 1) {
                            d24Var.g1(i3, -gl.M(4.0f));
                        } else {
                            y14 y14Var = x24Var.u1;
                            if (y14Var != null && y14Var.A()) {
                                i2 = 0;
                            } else {
                                i2 = 1;
                            }
                            d24Var.g1(i2, 0);
                        }
                        if (i == x24Var.t0) {
                            ArrayList arrayList2 = ce7.s1(i7).y3;
                            if (!arrayList2.isEmpty()) {
                                f24Var.a((String) arrayList2.get(0), true);
                            }
                        }
                    }
                    x24Var.D(2);
                    return;
                }
                return;
            default:
                j04 j04Var = x24Var.H0;
                ArrayList arrayList3 = x24Var.e1;
                k04 k04Var = x24Var.C0;
                p24 p24Var = x24Var.z0;
                f04 f04Var = x24Var.E0;
                if (!x24Var.T0) {
                    if (i == x24Var.I1) {
                        x24Var.u1.g(new t8c(x24Var.getContext(), new s04(x24Var), x24Var.y1, x24Var.z1, x24Var.A1, null, x24Var.a2));
                        return;
                    }
                    if (j04Var != null && (k24Var = j04Var.r) != null && k24Var.getSelectedCategory() != null) {
                        j04Var.b(null, false);
                        k24Var.L1(null);
                    }
                    if (i == x24Var.G1) {
                        f04Var.F0();
                        x24Var.F(p24Var.E("recent"), 0);
                        x24Var.D(0);
                        int i9 = x24Var.G1;
                        if (i9 > 0) {
                            i6 = i9;
                        } else {
                            i6 = x24Var.F1;
                        }
                        k04Var.k(i9, i6);
                        return;
                    } else if (i == x24Var.H1) {
                        f04Var.F0();
                        x24Var.F(p24Var.E("fav"), 0);
                        x24Var.D(0);
                        int i10 = x24Var.H1;
                        if (i10 > 0) {
                            i5 = i10;
                        } else {
                            i5 = x24Var.F1;
                        }
                        k04Var.k(i10, i5);
                        return;
                    } else if (i == x24Var.J1) {
                        f04Var.F0();
                        x24Var.F(p24Var.E("premium"), 0);
                        x24Var.D(0);
                        int i11 = x24Var.J1;
                        if (i11 > 0) {
                            i4 = i11;
                        } else {
                            i4 = x24Var.F1;
                        }
                        k04Var.k(i11, i4);
                        return;
                    } else {
                        int i12 = i - x24Var.F1;
                        if (i12 < arrayList3.size()) {
                            if (i12 >= arrayList3.size()) {
                                i12 = arrayList3.size() - 1;
                            }
                            x24Var.J0 = false;
                            f04Var.F0();
                            x24Var.F(p24Var.E(arrayList3.get(i12)), 0);
                            x24Var.D(0);
                            x24Var.m(0);
                            int i13 = x24Var.H1;
                            if (i13 <= 0 && (i13 = x24Var.G1) <= 0) {
                                i13 = x24Var.F1;
                            }
                            k04Var.k(i, i13);
                            x24Var.Y1 = false;
                            x24Var.Y();
                            return;
                        }
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final boolean e(int i, View view) {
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
        x24 x24Var = this.b;
        int i7 = x24Var.D1;
        int[] iArr = x24Var.E1;
        k14 k14Var = x24Var.Q;
        kx3 kx3Var = x24Var.C1;
        if (view instanceof g24) {
            g24 g24Var = (g24) view;
            na9 na9Var = null;
            if (g24Var.c) {
                View G = k14Var.G(view);
                if (G != null) {
                    na9Var = k14Var.U(G);
                }
                if (na9Var != null && na9Var.b() <= x24Var.getRecentEmoji().size()) {
                    x24Var.u1.n();
                }
                k14Var.D1(view);
                return true;
            } else if (g24Var.getSpan() == null && (str = (String) g24Var.getTag()) != null) {
                String replace = str.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                if (!g24Var.c) {
                    str2 = (String) yv3.j.get(replace);
                } else {
                    str2 = null;
                }
                if (sr2.a(replace, null, null) != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z || sx3.l.contains(replace)) {
                    x24Var.S1 = g24Var;
                    x24Var.V1 = x24Var.T1;
                    x24Var.W1 = x24Var.U1;
                    if (z) {
                        replace = x24.c(replace, str2);
                    } else {
                        int indexOf = sr2.a.indexOf(str2) + 1;
                        jx3 jx3Var = kx3Var.c;
                        int[] iArr2 = jx3Var.n;
                        if (iArr2[0] != indexOf) {
                            iArr2[0] = indexOf;
                            jx3Var.invalidate();
                        }
                    }
                    kx3Var.getClass();
                    jx3 jx3Var2 = kx3Var.c;
                    int i8 = kx3Var.e;
                    if (sr2.a(replace, null, null) != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    kx3Var.d = z2;
                    int i9 = 3;
                    Drawable[] drawableArr = jx3Var2.b;
                    int[] iArr3 = jx3Var2.n;
                    jx3Var2.f = z2;
                    jx3Var2.e = replace;
                    int i10 = 5;
                    if (z2) {
                        drawableArr[0] = sr2.a(replace, -1, -1);
                        drawableArr[1] = sr2.a(jx3Var2.e, 0, -2);
                        drawableArr[2] = sr2.a(jx3Var2.e, 1, -2);
                        drawableArr[3] = sr2.a(jx3Var2.e, 2, -2);
                        drawableArr[4] = sr2.a(jx3Var2.e, 3, -2);
                        drawableArr[5] = sr2.a(jx3Var2.e, 4, -2);
                        drawableArr[6] = sr2.a(jx3Var2.e, -2, 0);
                        drawableArr[7] = sr2.a(jx3Var2.e, -2, 1);
                        drawableArr[8] = sr2.a(jx3Var2.e, -2, 2);
                        drawableArr[9] = sr2.a(jx3Var2.e, -2, 3);
                        drawableArr[10] = sr2.a(jx3Var2.e, -2, 4);
                        Pair c = sr2.c(replace);
                        if (c != null) {
                            int intValue = ((Integer) c.first).intValue();
                            if (iArr3[0] != intValue) {
                                iArr3[0] = intValue;
                                jx3Var2.invalidate();
                            }
                            int intValue2 = ((Integer) c.second).intValue();
                            if (iArr3[1] != intValue2) {
                                iArr3[1] = intValue2;
                                jx3Var2.invalidate();
                            }
                            if (iArr3[0] == iArr3[1]) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            jx3Var2.H = z3;
                        }
                        jx3Var2.J = true;
                    } else {
                        for (int i11 = 0; i11 < 6; i11++) {
                            if (i11 != 0) {
                                str3 = x24.c(replace, (String) sr2.a.get(i11 - 1));
                            } else {
                                str3 = replace;
                            }
                            drawableArr[i11] = yv3.f(str3);
                        }
                    }
                    jx3Var2.invalidate();
                    int i12 = i8 * 6;
                    if (kx3Var.d) {
                        i2 = 3;
                    } else {
                        i2 = 0;
                    }
                    kx3Var.setWidth(gl.M(i2 + 30) + i12);
                    float f3 = 15.0f;
                    if (kx3Var.d) {
                        f = 11.66f;
                    } else {
                        f = 15.0f;
                    }
                    int M = gl.M(f);
                    if (kx3Var.d) {
                        i3 = 2;
                    } else {
                        i3 = 1;
                    }
                    kx3Var.setHeight((i3 * i8) + M);
                    int i13 = i8 * 6;
                    if (!kx3Var.d) {
                        i9 = 0;
                    }
                    int M2 = gl.M(i9 + 30) + i13;
                    if (kx3Var.d) {
                        f3 = 11.66f;
                    }
                    int M3 = gl.M(f3);
                    if (kx3Var.d) {
                        i4 = 2;
                    } else {
                        i4 = 1;
                    }
                    int i14 = (i4 * i8) + M3;
                    g24Var.getLocationOnScreen(iArr);
                    if (!kx3Var.d) {
                        int i15 = jx3Var2.n[0];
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
                        i5 = b00.A(5.0f, iArr[0] - i5, i5);
                    } else {
                        int i18 = (iArr[0] - i5) + M2;
                        Point point = gl.q;
                        if (i18 > point.x - gl.M(5.0f)) {
                            i5 += ((iArr[0] - i5) + M2) - (point.x - gl.M(5.0f));
                        }
                    }
                    int i19 = -i5;
                    if (g24Var.getTop() < 0) {
                        i6 = g24Var.getTop();
                    } else {
                        i6 = 0;
                    }
                    if (gl.P1()) {
                        f2 = 30.0f;
                    } else {
                        f2 = 22.0f;
                    }
                    jx3Var2.setArrowX((gl.M(f2) - i19) + ((int) gl.O(0.5f)));
                    kx3Var.setFocusable(true);
                    kx3Var.showAsDropDown(view, i19, (((view.getMeasuredHeight() - i7) / 2) + ((-view.getMeasuredHeight()) - i14)) - i6);
                    x24Var.h.requestDisallowInterceptTouchEvent(true);
                    k14Var.h1(true);
                    k14Var.D1(view);
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void q(int i) {
        x24 x24Var = this.b;
        dr3 dr3Var = x24Var.k2;
        if (Build.VERSION.SDK_INT >= 31 && dr3Var != null) {
            if (svd.a(i, 4)) {
                dr3Var.h(x24Var.n2.e());
            }
            dr3Var.e(x24Var.l2, x24Var.getWidth(), x24Var.getHeight());
        }
    }

    @Override
    public final void t(int i, float f, float f2, c94 c94Var) {
        this.b.R();
    }

    @Override
    public final void v0(float f, int i) {
    }
}
