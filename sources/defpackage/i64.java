package defpackage;

import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;
public final class i64 implements ea5, kn9, zba, fg4 {
    public final byte a;
    public final n94 b;

    public i64(n94 n94Var, byte b) {
        this.a = b;
        this.b = n94Var;
    }

    @Override
    public final void a(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        a94 a94Var;
        byte b = this.a;
        n94 n94Var = this.b;
        switch (b) {
            case 2:
                t84 t84Var = n94Var.m0;
                int i7 = n94Var.g1;
                s84 s84Var = n94Var.r0;
                v84 v84Var = n94Var.o0;
                if (i != n94Var.w0 || !s84Var.y.isEmpty()) {
                    n94Var.l0.I0();
                    n94Var.t0.k(i, 0);
                    if (i != n94Var.v0 && i != n94Var.w0) {
                        ArrayList arrayList = cq7.w1(i7).D3;
                        n94Var.n0.H((String) arrayList.get(i - n94Var.x0));
                        int i8 = i - n94Var.x0;
                        if (i8 > 0) {
                            v84Var.a((String) arrayList.get(i8 - 1), true);
                        }
                        if (i - n94Var.x0 < arrayList.size() - 1) {
                            v84Var.a((String) arrayList.get((i - n94Var.x0) + 1), true);
                        }
                    } else {
                        n94Var.s0.d.setText("");
                        if (i == n94Var.w0 && (i3 = s84Var.M) >= 1) {
                            t84Var.g1(i3, -cn.M(4.0f));
                        } else {
                            o84 o84Var = n94Var.x1;
                            if (o84Var != null && o84Var.A()) {
                                i2 = 0;
                            } else {
                                i2 = 1;
                            }
                            t84Var.g1(i2, 0);
                        }
                        if (i == n94Var.w0) {
                            ArrayList arrayList2 = cq7.w1(i7).D3;
                            if (!arrayList2.isEmpty()) {
                                v84Var.a((String) arrayList2.get(0), true);
                            }
                        }
                    }
                    n94Var.D(2);
                    return;
                }
                return;
            default:
                a74 a74Var = n94Var.K0;
                ArrayList arrayList3 = n94Var.h1;
                b74 b74Var = n94Var.F0;
                f94 f94Var = n94Var.C0;
                x64 x64Var = n94Var.H0;
                if (!n94Var.W0) {
                    if (i == n94Var.L1) {
                        n94Var.x1.g(new aqc(n94Var.getContext(), new j74(n94Var), n94Var.B1, n94Var.C1, n94Var.D1, null, n94Var.d2));
                        return;
                    }
                    if (a74Var != null && (a94Var = a74Var.r) != null && a94Var.getSelectedCategory() != null) {
                        a74Var.b(null, false);
                        a94Var.R1(null);
                    }
                    if (i == n94Var.J1) {
                        x64Var.I0();
                        n94Var.F(f94Var.E("recent"), 0);
                        n94Var.D(0);
                        int i9 = n94Var.J1;
                        if (i9 > 0) {
                            i6 = i9;
                        } else {
                            i6 = n94Var.I1;
                        }
                        b74Var.k(i9, i6);
                        return;
                    } else if (i == n94Var.K1) {
                        x64Var.I0();
                        n94Var.F(f94Var.E("fav"), 0);
                        n94Var.D(0);
                        int i10 = n94Var.K1;
                        if (i10 > 0) {
                            i5 = i10;
                        } else {
                            i5 = n94Var.I1;
                        }
                        b74Var.k(i10, i5);
                        return;
                    } else if (i == n94Var.M1) {
                        x64Var.I0();
                        n94Var.F(f94Var.E("premium"), 0);
                        n94Var.D(0);
                        int i11 = n94Var.M1;
                        if (i11 > 0) {
                            i4 = i11;
                        } else {
                            i4 = n94Var.I1;
                        }
                        b74Var.k(i11, i4);
                        return;
                    } else {
                        int i12 = i - n94Var.I1;
                        if (i12 < arrayList3.size()) {
                            if (i12 >= arrayList3.size()) {
                                i12 = arrayList3.size() - 1;
                            }
                            n94Var.M0 = false;
                            x64Var.I0();
                            n94Var.F(f94Var.E(arrayList3.get(i12)), 0);
                            n94Var.D(0);
                            n94Var.m(0);
                            int i13 = n94Var.K1;
                            if (i13 <= 0 && (i13 = n94Var.J1) <= 0) {
                                i13 = n94Var.I1;
                            }
                            b74Var.k(i, i13);
                            n94Var.b2 = false;
                            n94Var.Y();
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
        n94 n94Var = this.b;
        int i7 = n94Var.G1;
        int[] iArr = n94Var.H1;
        a84 a84Var = n94Var.T;
        d44 d44Var = n94Var.F1;
        if (view instanceof w84) {
            w84 w84Var = (w84) view;
            vo9 vo9Var = null;
            if (w84Var.b) {
                View I = a84Var.I(view);
                if (I != null) {
                    vo9Var = a84Var.W(I);
                }
                if (vo9Var != null && vo9Var.b() <= n94Var.getRecentEmoji().size()) {
                    n94Var.x1.n();
                }
                a84Var.J1(view);
                return true;
            } else if (w84Var.getSpan() == null && (str = (String) w84Var.getTag()) != null) {
                String replace = str.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                if (!w84Var.b) {
                    str2 = (String) s24.j.get(replace);
                } else {
                    str2 = null;
                }
                if (gw2.a(replace, null, null) != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z || l44.k.contains(replace)) {
                    n94Var.V1 = w84Var;
                    n94Var.Y1 = n94Var.W1;
                    n94Var.Z1 = n94Var.X1;
                    if (z) {
                        replace = n94.c(replace, str2);
                    } else {
                        int indexOf = gw2.a.indexOf(str2) + 1;
                        c44 c44Var = d44Var.c;
                        int[] iArr2 = c44Var.n;
                        if (iArr2[0] != indexOf) {
                            iArr2[0] = indexOf;
                            c44Var.invalidate();
                        }
                    }
                    d44Var.getClass();
                    c44 c44Var2 = d44Var.c;
                    int i8 = d44Var.e;
                    if (gw2.a(replace, null, null) != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    d44Var.d = z2;
                    int i9 = 3;
                    Drawable[] drawableArr = c44Var2.b;
                    int[] iArr3 = c44Var2.n;
                    c44Var2.f = z2;
                    c44Var2.e = replace;
                    int i10 = 5;
                    if (z2) {
                        drawableArr[0] = gw2.a(replace, -1, -1);
                        drawableArr[1] = gw2.a(c44Var2.e, 0, -2);
                        drawableArr[2] = gw2.a(c44Var2.e, 1, -2);
                        drawableArr[3] = gw2.a(c44Var2.e, 2, -2);
                        drawableArr[4] = gw2.a(c44Var2.e, 3, -2);
                        drawableArr[5] = gw2.a(c44Var2.e, 4, -2);
                        drawableArr[6] = gw2.a(c44Var2.e, -2, 0);
                        drawableArr[7] = gw2.a(c44Var2.e, -2, 1);
                        drawableArr[8] = gw2.a(c44Var2.e, -2, 2);
                        drawableArr[9] = gw2.a(c44Var2.e, -2, 3);
                        drawableArr[10] = gw2.a(c44Var2.e, -2, 4);
                        Pair c = gw2.c(replace);
                        if (c != null) {
                            int intValue = ((Integer) c.first).intValue();
                            if (iArr3[0] != intValue) {
                                iArr3[0] = intValue;
                                c44Var2.invalidate();
                            }
                            int intValue2 = ((Integer) c.second).intValue();
                            if (iArr3[1] != intValue2) {
                                iArr3[1] = intValue2;
                                c44Var2.invalidate();
                            }
                            if (iArr3[0] == iArr3[1]) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            c44Var2.K = z3;
                        }
                        c44Var2.M = true;
                    } else {
                        for (int i11 = 0; i11 < 6; i11++) {
                            if (i11 != 0) {
                                str3 = n94.c(replace, (String) gw2.a.get(i11 - 1));
                            } else {
                                str3 = replace;
                            }
                            drawableArr[i11] = s24.f(str3);
                        }
                    }
                    c44Var2.invalidate();
                    int i12 = i8 * 6;
                    if (d44Var.d) {
                        i2 = 3;
                    } else {
                        i2 = 0;
                    }
                    d44Var.setWidth(cn.M(i2 + 30) + i12);
                    float f3 = 15.0f;
                    if (d44Var.d) {
                        f = 11.66f;
                    } else {
                        f = 15.0f;
                    }
                    int M = cn.M(f);
                    if (d44Var.d) {
                        i3 = 2;
                    } else {
                        i3 = 1;
                    }
                    d44Var.setHeight((i3 * i8) + M);
                    int i13 = i8 * 6;
                    if (!d44Var.d) {
                        i9 = 0;
                    }
                    int M2 = cn.M(i9 + 30) + i13;
                    if (d44Var.d) {
                        f3 = 11.66f;
                    }
                    int M3 = cn.M(f3);
                    if (d44Var.d) {
                        i4 = 2;
                    } else {
                        i4 = 1;
                    }
                    int i14 = (i4 * i8) + M3;
                    w84Var.getLocationOnScreen(iArr);
                    if (!d44Var.d) {
                        int i15 = c44Var2.n[0];
                        int i16 = i15 * i7;
                        int i17 = i15 << 2;
                        if (!cn.S1()) {
                            i10 = 1;
                        }
                        i5 = cn.M(i17 - i10) + i16;
                    } else {
                        i5 = 0;
                    }
                    if (iArr[0] - i5 < cn.M(5.0f)) {
                        i5 = bs1.h(5.0f, iArr[0] - i5, i5);
                    } else {
                        int i18 = (iArr[0] - i5) + M2;
                        Point point = cn.q;
                        if (i18 > point.x - cn.M(5.0f)) {
                            i5 += ((iArr[0] - i5) + M2) - (point.x - cn.M(5.0f));
                        }
                    }
                    int i19 = -i5;
                    if (w84Var.getTop() < 0) {
                        i6 = w84Var.getTop();
                    } else {
                        i6 = 0;
                    }
                    if (cn.S1()) {
                        f2 = 30.0f;
                    } else {
                        f2 = 22.0f;
                    }
                    c44Var2.setArrowX((cn.M(f2) - i19) + ((int) cn.O(0.5f)));
                    d44Var.setFocusable(true);
                    d44Var.showAsDropDown(view, i19, (((view.getMeasuredHeight() - i7) / 2) + ((-view.getMeasuredHeight()) - i14)) - i6);
                    n94Var.h.requestDisallowInterceptTouchEvent(true);
                    a84Var.j1(true);
                    a84Var.J1(view);
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void l(int i) {
        n94 n94Var = this.b;
        ox3 ox3Var = n94Var.m2;
        if (Build.VERSION.SDK_INT >= 31 && ox3Var != null) {
            if (pge.a(i, 4)) {
                ox3Var.h(n94Var.p2.e());
            }
            ox3Var.e(n94Var.n2, n94Var.getWidth(), n94Var.getHeight());
        }
    }

    @Override
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        this.b.R();
    }

    @Override
    public final void u0(float f, int i) {
    }
}
