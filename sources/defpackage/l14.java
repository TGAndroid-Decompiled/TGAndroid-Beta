package defpackage;

import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;
public final class l14 implements b25, cc9, f0a, ta4 {
    public final byte a;
    public final s44 b;

    public l14(s44 s44Var, byte b) {
        this.a = b;
        this.b = s44Var;
    }

    @Override
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        this.b.S();
    }

    @Override
    public final void a(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        f44 f44Var;
        byte b = this.a;
        s44 s44Var = this.b;
        switch (b) {
            case 2:
                y34 y34Var = s44Var.j0;
                int i7 = s44Var.d1;
                x34 x34Var = s44Var.o0;
                a44 a44Var = s44Var.l0;
                if (i != s44Var.t0 || !x34Var.y.isEmpty()) {
                    s44Var.i0.G0();
                    s44Var.q0.k(i, 0);
                    if (i != s44Var.s0 && i != s44Var.t0) {
                        ArrayList arrayList = ah7.s1(i7).A3;
                        s44Var.k0.H((String) arrayList.get(i - s44Var.u0));
                        int i8 = i - s44Var.u0;
                        if (i8 > 0) {
                            a44Var.a((String) arrayList.get(i8 - 1), true);
                        }
                        if (i - s44Var.u0 < arrayList.size() - 1) {
                            a44Var.a((String) arrayList.get((i - s44Var.u0) + 1), true);
                        }
                    } else {
                        s44Var.p0.d.setText("");
                        if (i == s44Var.t0 && (i3 = x34Var.J) >= 1) {
                            y34Var.g1(i3, -pl.M(4.0f));
                        } else {
                            t34 t34Var = s44Var.u1;
                            if (t34Var != null && t34Var.A()) {
                                i2 = 0;
                            } else {
                                i2 = 1;
                            }
                            y34Var.g1(i2, 0);
                        }
                        if (i == s44Var.t0) {
                            ArrayList arrayList2 = ah7.s1(i7).A3;
                            if (!arrayList2.isEmpty()) {
                                a44Var.a((String) arrayList2.get(0), true);
                            }
                        }
                    }
                    s44Var.C(2);
                    return;
                }
                return;
            default:
                e24 e24Var = s44Var.H0;
                ArrayList arrayList3 = s44Var.e1;
                f24 f24Var = s44Var.C0;
                k44 k44Var = s44Var.z0;
                a24 a24Var = s44Var.E0;
                if (!s44Var.T0) {
                    if (i == s44Var.I1) {
                        s44Var.u1.g(new bcc(s44Var.getContext(), new n24(s44Var), s44Var.y1, s44Var.z1, s44Var.A1, null, s44Var.a2));
                        return;
                    }
                    if (e24Var != null && (f44Var = e24Var.r) != null && f44Var.getSelectedCategory() != null) {
                        e24Var.b(null, false);
                        f44Var.P1(null);
                    }
                    if (i == s44Var.G1) {
                        a24Var.G0();
                        s44Var.F(k44Var.E("recent"), 0);
                        s44Var.C(0);
                        int i9 = s44Var.G1;
                        if (i9 > 0) {
                            i6 = i9;
                        } else {
                            i6 = s44Var.F1;
                        }
                        f24Var.k(i9, i6);
                        return;
                    } else if (i == s44Var.H1) {
                        a24Var.G0();
                        s44Var.F(k44Var.E("fav"), 0);
                        s44Var.C(0);
                        int i10 = s44Var.H1;
                        if (i10 > 0) {
                            i5 = i10;
                        } else {
                            i5 = s44Var.F1;
                        }
                        f24Var.k(i10, i5);
                        return;
                    } else if (i == s44Var.J1) {
                        a24Var.G0();
                        s44Var.F(k44Var.E("premium"), 0);
                        s44Var.C(0);
                        int i11 = s44Var.J1;
                        if (i11 > 0) {
                            i4 = i11;
                        } else {
                            i4 = s44Var.F1;
                        }
                        f24Var.k(i11, i4);
                        return;
                    } else {
                        int i12 = i - s44Var.F1;
                        if (i12 < arrayList3.size()) {
                            if (i12 >= arrayList3.size()) {
                                i12 = arrayList3.size() - 1;
                            }
                            s44Var.J0 = false;
                            a24Var.G0();
                            s44Var.F(k44Var.E(arrayList3.get(i12)), 0);
                            s44Var.C(0);
                            s44Var.m(0);
                            int i13 = s44Var.H1;
                            if (i13 <= 0 && (i13 = s44Var.G1) <= 0) {
                                i13 = s44Var.F1;
                            }
                            f24Var.k(i, i13);
                            s44Var.Y1 = false;
                            s44Var.Z();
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
        s44 s44Var = this.b;
        int i7 = s44Var.D1;
        int[] iArr = s44Var.E1;
        f34 f34Var = s44Var.Q;
        fz3 fz3Var = s44Var.C1;
        if (view instanceof b44) {
            b44 b44Var = (b44) view;
            pd9 pd9Var = null;
            if (b44Var.c) {
                View G = f34Var.G(view);
                if (G != null) {
                    pd9Var = f34Var.U(G);
                }
                if (pd9Var != null && pd9Var.b() <= s44Var.getRecentEmoji().size()) {
                    s44Var.u1.n();
                }
                f34Var.H1(view);
                return true;
            } else if (b44Var.getSpan() == null && (str = (String) b44Var.getTag()) != null) {
                String replace = str.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                if (!b44Var.c) {
                    str2 = (String) tx3.j.get(replace);
                } else {
                    str2 = null;
                }
                if (ft2.a(replace, null, null) != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z || nz3.l.contains(replace)) {
                    s44Var.S1 = b44Var;
                    s44Var.V1 = s44Var.T1;
                    s44Var.W1 = s44Var.U1;
                    if (z) {
                        replace = s44.c(replace, str2);
                    } else {
                        int indexOf = ft2.a.indexOf(str2) + 1;
                        ez3 ez3Var = fz3Var.c;
                        int[] iArr2 = ez3Var.n;
                        if (iArr2[0] != indexOf) {
                            iArr2[0] = indexOf;
                            ez3Var.invalidate();
                        }
                    }
                    fz3Var.getClass();
                    ez3 ez3Var2 = fz3Var.c;
                    int i8 = fz3Var.e;
                    if (ft2.a(replace, null, null) != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    fz3Var.d = z2;
                    int i9 = 3;
                    Drawable[] drawableArr = ez3Var2.b;
                    int[] iArr3 = ez3Var2.n;
                    ez3Var2.f = z2;
                    ez3Var2.e = replace;
                    int i10 = 5;
                    if (z2) {
                        drawableArr[0] = ft2.a(replace, -1, -1);
                        drawableArr[1] = ft2.a(ez3Var2.e, 0, -2);
                        drawableArr[2] = ft2.a(ez3Var2.e, 1, -2);
                        drawableArr[3] = ft2.a(ez3Var2.e, 2, -2);
                        drawableArr[4] = ft2.a(ez3Var2.e, 3, -2);
                        drawableArr[5] = ft2.a(ez3Var2.e, 4, -2);
                        drawableArr[6] = ft2.a(ez3Var2.e, -2, 0);
                        drawableArr[7] = ft2.a(ez3Var2.e, -2, 1);
                        drawableArr[8] = ft2.a(ez3Var2.e, -2, 2);
                        drawableArr[9] = ft2.a(ez3Var2.e, -2, 3);
                        drawableArr[10] = ft2.a(ez3Var2.e, -2, 4);
                        Pair c = ft2.c(replace);
                        if (c != null) {
                            int intValue = ((Integer) c.first).intValue();
                            if (iArr3[0] != intValue) {
                                iArr3[0] = intValue;
                                ez3Var2.invalidate();
                            }
                            int intValue2 = ((Integer) c.second).intValue();
                            if (iArr3[1] != intValue2) {
                                iArr3[1] = intValue2;
                                ez3Var2.invalidate();
                            }
                            if (iArr3[0] == iArr3[1]) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            ez3Var2.H = z3;
                        }
                        ez3Var2.J = true;
                    } else {
                        for (int i11 = 0; i11 < 6; i11++) {
                            if (i11 != 0) {
                                str3 = s44.c(replace, (String) ft2.a.get(i11 - 1));
                            } else {
                                str3 = replace;
                            }
                            drawableArr[i11] = tx3.f(str3);
                        }
                    }
                    ez3Var2.invalidate();
                    int i12 = i8 * 6;
                    if (fz3Var.d) {
                        i2 = 3;
                    } else {
                        i2 = 0;
                    }
                    fz3Var.setWidth(pl.M(i2 + 30) + i12);
                    float f3 = 15.0f;
                    if (fz3Var.d) {
                        f = 11.66f;
                    } else {
                        f = 15.0f;
                    }
                    int M = pl.M(f);
                    if (fz3Var.d) {
                        i3 = 2;
                    } else {
                        i3 = 1;
                    }
                    fz3Var.setHeight((i3 * i8) + M);
                    int i13 = i8 * 6;
                    if (!fz3Var.d) {
                        i9 = 0;
                    }
                    int M2 = pl.M(i9 + 30) + i13;
                    if (fz3Var.d) {
                        f3 = 11.66f;
                    }
                    int M3 = pl.M(f3);
                    if (fz3Var.d) {
                        i4 = 2;
                    } else {
                        i4 = 1;
                    }
                    int i14 = (i4 * i8) + M3;
                    b44Var.getLocationOnScreen(iArr);
                    if (!fz3Var.d) {
                        int i15 = ez3Var2.n[0];
                        int i16 = i15 * i7;
                        int i17 = i15 << 2;
                        if (!pl.Q1()) {
                            i10 = 1;
                        }
                        i5 = pl.M(i17 - i10) + i16;
                    } else {
                        i5 = 0;
                    }
                    if (iArr[0] - i5 < pl.M(5.0f)) {
                        i5 = a10.A(5.0f, iArr[0] - i5, i5);
                    } else {
                        int i18 = (iArr[0] - i5) + M2;
                        Point point = pl.q;
                        if (i18 > point.x - pl.M(5.0f)) {
                            i5 += ((iArr[0] - i5) + M2) - (point.x - pl.M(5.0f));
                        }
                    }
                    int i19 = -i5;
                    if (b44Var.getTop() < 0) {
                        i6 = b44Var.getTop();
                    } else {
                        i6 = 0;
                    }
                    if (pl.Q1()) {
                        f2 = 30.0f;
                    } else {
                        f2 = 22.0f;
                    }
                    ez3Var2.setArrowX((pl.M(f2) - i19) + ((int) pl.O(0.5f)));
                    fz3Var.setFocusable(true);
                    fz3Var.showAsDropDown(view, i19, (((view.getMeasuredHeight() - i7) / 2) + ((-view.getMeasuredHeight()) - i14)) - i6);
                    s44Var.h.requestDisallowInterceptTouchEvent(true);
                    f34Var.i1(true);
                    f34Var.H1(view);
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void o(int i) {
        s44 s44Var = this.b;
        vs3 vs3Var = s44Var.k2;
        if (Build.VERSION.SDK_INT >= 31 && vs3Var != null) {
            if (a0e.a(i, 4)) {
                vs3Var.h(s44Var.n2.e());
            }
            vs3Var.e(s44Var.l2, s44Var.getWidth(), s44Var.getHeight());
        }
    }

    @Override
    public final void G(float f, int i) {
    }
}
