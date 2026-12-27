package defpackage;

import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;
public final class e64 implements aa5, eo9, rca, ag4 {
    public final byte a;
    public final j94 b;

    public e64(j94 j94Var, byte b) {
        this.a = b;
        this.b = j94Var;
    }

    @Override
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        this.b.R();
    }

    @Override
    public final void a(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        w84 w84Var;
        byte b = this.a;
        j94 j94Var = this.b;
        switch (b) {
            case 2:
                p84 p84Var = j94Var.m0;
                int i7 = j94Var.g1;
                o84 o84Var = j94Var.r0;
                r84 r84Var = j94Var.o0;
                if (i != j94Var.w0 || !o84Var.y.isEmpty()) {
                    j94Var.l0.I0();
                    j94Var.t0.k(i, 0);
                    if (i != j94Var.v0 && i != j94Var.w0) {
                        ArrayList arrayList = kq7.w1(i7).D3;
                        j94Var.n0.H((String) arrayList.get(i - j94Var.x0));
                        int i8 = i - j94Var.x0;
                        if (i8 > 0) {
                            r84Var.a((String) arrayList.get(i8 - 1), true);
                        }
                        if (i - j94Var.x0 < arrayList.size() - 1) {
                            r84Var.a((String) arrayList.get((i - j94Var.x0) + 1), true);
                        }
                    } else {
                        j94Var.s0.d.setText("");
                        if (i == j94Var.w0 && (i3 = o84Var.M) >= 1) {
                            p84Var.g1(i3, -an.M(4.0f));
                        } else {
                            k84 k84Var = j94Var.x1;
                            if (k84Var != null && k84Var.A()) {
                                i2 = 0;
                            } else {
                                i2 = 1;
                            }
                            p84Var.g1(i2, 0);
                        }
                        if (i == j94Var.w0) {
                            ArrayList arrayList2 = kq7.w1(i7).D3;
                            if (!arrayList2.isEmpty()) {
                                r84Var.a((String) arrayList2.get(0), true);
                            }
                        }
                    }
                    j94Var.C(2);
                    return;
                }
                return;
            default:
                w64 w64Var = j94Var.K0;
                ArrayList arrayList3 = j94Var.h1;
                x64 x64Var = j94Var.F0;
                b94 b94Var = j94Var.C0;
                t64 t64Var = j94Var.H0;
                if (!j94Var.W0) {
                    if (i == j94Var.L1) {
                        j94Var.x1.g(new nae(j94Var.getContext(), new f74(j94Var), j94Var.B1, j94Var.C1, j94Var.D1, null, j94Var.d2));
                        return;
                    }
                    if (w64Var != null && (w84Var = w64Var.r) != null && w84Var.getSelectedCategory() != null) {
                        w64Var.b(null, false);
                        w84Var.R1(null);
                    }
                    if (i == j94Var.J1) {
                        t64Var.I0();
                        j94Var.E(b94Var.E("recent"), 0);
                        j94Var.C(0);
                        int i9 = j94Var.J1;
                        if (i9 > 0) {
                            i6 = i9;
                        } else {
                            i6 = j94Var.I1;
                        }
                        x64Var.k(i9, i6);
                        return;
                    } else if (i == j94Var.K1) {
                        t64Var.I0();
                        j94Var.E(b94Var.E("fav"), 0);
                        j94Var.C(0);
                        int i10 = j94Var.K1;
                        if (i10 > 0) {
                            i5 = i10;
                        } else {
                            i5 = j94Var.I1;
                        }
                        x64Var.k(i10, i5);
                        return;
                    } else if (i == j94Var.M1) {
                        t64Var.I0();
                        j94Var.E(b94Var.E("premium"), 0);
                        j94Var.C(0);
                        int i11 = j94Var.M1;
                        if (i11 > 0) {
                            i4 = i11;
                        } else {
                            i4 = j94Var.I1;
                        }
                        x64Var.k(i11, i4);
                        return;
                    } else {
                        int i12 = i - j94Var.I1;
                        if (i12 < arrayList3.size()) {
                            if (i12 >= arrayList3.size()) {
                                i12 = arrayList3.size() - 1;
                            }
                            j94Var.M0 = false;
                            t64Var.I0();
                            j94Var.E(b94Var.E(arrayList3.get(i12)), 0);
                            j94Var.C(0);
                            j94Var.m(0);
                            int i13 = j94Var.K1;
                            if (i13 <= 0 && (i13 = j94Var.J1) <= 0) {
                                i13 = j94Var.I1;
                            }
                            x64Var.k(i, i13);
                            j94Var.b2 = false;
                            j94Var.Y();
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
        j94 j94Var = this.b;
        int i7 = j94Var.G1;
        int[] iArr = j94Var.H1;
        w74 w74Var = j94Var.T;
        a44 a44Var = j94Var.F1;
        if (view instanceof s84) {
            s84 s84Var = (s84) view;
            pp9 pp9Var = null;
            if (s84Var.b) {
                View I = w74Var.I(view);
                if (I != null) {
                    pp9Var = w74Var.W(I);
                }
                if (pp9Var != null && pp9Var.b() <= j94Var.getRecentEmoji().size()) {
                    j94Var.x1.n();
                }
                w74Var.J1(view);
                return true;
            } else if (s84Var.getSpan() == null && (str = (String) s84Var.getTag()) != null) {
                String replace = str.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                if (!s84Var.b) {
                    str2 = (String) p24.j.get(replace);
                } else {
                    str2 = null;
                }
                if (aw2.a(replace, null, null) != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z || i44.k.contains(replace)) {
                    j94Var.V1 = s84Var;
                    j94Var.Y1 = j94Var.W1;
                    j94Var.Z1 = j94Var.X1;
                    if (z) {
                        replace = j94.a(replace, str2);
                    } else {
                        int indexOf = aw2.a.indexOf(str2) + 1;
                        z34 z34Var = a44Var.c;
                        int[] iArr2 = z34Var.n;
                        if (iArr2[0] != indexOf) {
                            iArr2[0] = indexOf;
                            z34Var.invalidate();
                        }
                    }
                    a44Var.getClass();
                    z34 z34Var2 = a44Var.c;
                    int i8 = a44Var.e;
                    if (aw2.a(replace, null, null) != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    a44Var.d = z2;
                    int i9 = 3;
                    Drawable[] drawableArr = z34Var2.b;
                    int[] iArr3 = z34Var2.n;
                    z34Var2.f = z2;
                    z34Var2.e = replace;
                    int i10 = 5;
                    if (z2) {
                        drawableArr[0] = aw2.a(replace, -1, -1);
                        drawableArr[1] = aw2.a(z34Var2.e, 0, -2);
                        drawableArr[2] = aw2.a(z34Var2.e, 1, -2);
                        drawableArr[3] = aw2.a(z34Var2.e, 2, -2);
                        drawableArr[4] = aw2.a(z34Var2.e, 3, -2);
                        drawableArr[5] = aw2.a(z34Var2.e, 4, -2);
                        drawableArr[6] = aw2.a(z34Var2.e, -2, 0);
                        drawableArr[7] = aw2.a(z34Var2.e, -2, 1);
                        drawableArr[8] = aw2.a(z34Var2.e, -2, 2);
                        drawableArr[9] = aw2.a(z34Var2.e, -2, 3);
                        drawableArr[10] = aw2.a(z34Var2.e, -2, 4);
                        Pair c = aw2.c(replace);
                        if (c != null) {
                            int intValue = ((Integer) c.first).intValue();
                            if (iArr3[0] != intValue) {
                                iArr3[0] = intValue;
                                z34Var2.invalidate();
                            }
                            int intValue2 = ((Integer) c.second).intValue();
                            if (iArr3[1] != intValue2) {
                                iArr3[1] = intValue2;
                                z34Var2.invalidate();
                            }
                            if (iArr3[0] == iArr3[1]) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            z34Var2.K = z3;
                        }
                        z34Var2.M = true;
                    } else {
                        for (int i11 = 0; i11 < 6; i11++) {
                            if (i11 != 0) {
                                str3 = j94.a(replace, (String) aw2.a.get(i11 - 1));
                            } else {
                                str3 = replace;
                            }
                            drawableArr[i11] = p24.f(str3);
                        }
                    }
                    z34Var2.invalidate();
                    int i12 = i8 * 6;
                    if (a44Var.d) {
                        i2 = 3;
                    } else {
                        i2 = 0;
                    }
                    a44Var.setWidth(an.M(i2 + 30) + i12);
                    float f3 = 15.0f;
                    if (a44Var.d) {
                        f = 11.66f;
                    } else {
                        f = 15.0f;
                    }
                    int M = an.M(f);
                    if (a44Var.d) {
                        i3 = 2;
                    } else {
                        i3 = 1;
                    }
                    a44Var.setHeight((i3 * i8) + M);
                    int i13 = i8 * 6;
                    if (!a44Var.d) {
                        i9 = 0;
                    }
                    int M2 = an.M(i9 + 30) + i13;
                    if (a44Var.d) {
                        f3 = 11.66f;
                    }
                    int M3 = an.M(f3);
                    if (a44Var.d) {
                        i4 = 2;
                    } else {
                        i4 = 1;
                    }
                    int i14 = (i4 * i8) + M3;
                    s84Var.getLocationOnScreen(iArr);
                    if (!a44Var.d) {
                        int i15 = z34Var2.n[0];
                        int i16 = i15 * i7;
                        int i17 = i15 << 2;
                        if (!an.S1()) {
                            i10 = 1;
                        }
                        i5 = an.M(i17 - i10) + i16;
                    } else {
                        i5 = 0;
                    }
                    if (iArr[0] - i5 < an.M(5.0f)) {
                        i5 = xr1.h(5.0f, iArr[0] - i5, i5);
                    } else {
                        int i18 = (iArr[0] - i5) + M2;
                        Point point = an.q;
                        if (i18 > point.x - an.M(5.0f)) {
                            i5 += ((iArr[0] - i5) + M2) - (point.x - an.M(5.0f));
                        }
                    }
                    int i19 = -i5;
                    if (s84Var.getTop() < 0) {
                        i6 = s84Var.getTop();
                    } else {
                        i6 = 0;
                    }
                    if (an.S1()) {
                        f2 = 30.0f;
                    } else {
                        f2 = 22.0f;
                    }
                    z34Var2.setArrowX((an.M(f2) - i19) + ((int) an.O(0.5f)));
                    a44Var.setFocusable(true);
                    a44Var.showAsDropDown(view, i19, (((view.getMeasuredHeight() - i7) / 2) + ((-view.getMeasuredHeight()) - i14)) - i6);
                    j94Var.h.requestDisallowInterceptTouchEvent(true);
                    w74Var.j1(true);
                    w74Var.J1(view);
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void r(int i) {
        j94 j94Var = this.b;
        kx3 kx3Var = j94Var.m2;
        if (Build.VERSION.SDK_INT >= 31 && kx3Var != null) {
            if (e1g.a(i, 4)) {
                kx3Var.h(j94Var.p2.e());
            }
            kx3Var.e(j94Var.n2, j94Var.getWidth(), j94Var.getHeight());
        }
    }

    @Override
    public final void e0(float f, int i) {
    }
}
