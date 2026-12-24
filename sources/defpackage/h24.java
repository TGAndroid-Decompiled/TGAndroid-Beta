package defpackage;

import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;
public final class h24 implements t45, rh9, p5a, nb4 {
    public final byte a;
    public final n54 b;

    public h24(n54 n54Var, byte b) {
        this.a = b;
        this.b = n54Var;
    }

    @Override
    public final void a(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        a54 a54Var;
        byte b = this.a;
        n54 n54Var = this.b;
        switch (b) {
            case 2:
                t44 t44Var = n54Var.j0;
                int i7 = n54Var.d1;
                s44 s44Var = n54Var.o0;
                v44 v44Var = n54Var.l0;
                if (i != n54Var.t0 || !s44Var.y.isEmpty()) {
                    n54Var.i0.I0();
                    n54Var.q0.k(i, 0);
                    if (i != n54Var.s0 && i != n54Var.t0) {
                        ArrayList arrayList = pk7.u1(i7).A3;
                        n54Var.k0.H((String) arrayList.get(i - n54Var.u0));
                        int i8 = i - n54Var.u0;
                        if (i8 > 0) {
                            v44Var.a((String) arrayList.get(i8 - 1), true);
                        }
                        if (i - n54Var.u0 < arrayList.size() - 1) {
                            v44Var.a((String) arrayList.get((i - n54Var.u0) + 1), true);
                        }
                    } else {
                        n54Var.p0.d.setText("");
                        if (i == n54Var.t0 && (i3 = s44Var.J) >= 1) {
                            t44Var.g1(i3, -bm.M(4.0f));
                        } else {
                            o44 o44Var = n54Var.u1;
                            if (o44Var != null && o44Var.A()) {
                                i2 = 0;
                            } else {
                                i2 = 1;
                            }
                            t44Var.g1(i2, 0);
                        }
                        if (i == n54Var.t0) {
                            ArrayList arrayList2 = pk7.u1(i7).A3;
                            if (!arrayList2.isEmpty()) {
                                v44Var.a((String) arrayList2.get(0), true);
                            }
                        }
                    }
                    n54Var.D(2);
                    return;
                }
                return;
            default:
                a34 a34Var = n54Var.H0;
                ArrayList arrayList3 = n54Var.e1;
                b34 b34Var = n54Var.C0;
                f54 f54Var = n54Var.z0;
                w24 w24Var = n54Var.E0;
                if (!n54Var.T0) {
                    if (i == n54Var.I1) {
                        n54Var.u1.g(new djc(n54Var.getContext(), new j34(n54Var), n54Var.y1, n54Var.z1, n54Var.A1, null, n54Var.a2));
                        return;
                    }
                    if (a34Var != null && (a54Var = a34Var.r) != null && a54Var.getSelectedCategory() != null) {
                        a34Var.b(null, false);
                        a54Var.Q1(null);
                    }
                    if (i == n54Var.G1) {
                        w24Var.I0();
                        n54Var.F(f54Var.E("recent"), 0);
                        n54Var.D(0);
                        int i9 = n54Var.G1;
                        if (i9 > 0) {
                            i6 = i9;
                        } else {
                            i6 = n54Var.F1;
                        }
                        b34Var.k(i9, i6);
                        return;
                    } else if (i == n54Var.H1) {
                        w24Var.I0();
                        n54Var.F(f54Var.E("fav"), 0);
                        n54Var.D(0);
                        int i10 = n54Var.H1;
                        if (i10 > 0) {
                            i5 = i10;
                        } else {
                            i5 = n54Var.F1;
                        }
                        b34Var.k(i10, i5);
                        return;
                    } else if (i == n54Var.J1) {
                        w24Var.I0();
                        n54Var.F(f54Var.E("premium"), 0);
                        n54Var.D(0);
                        int i11 = n54Var.J1;
                        if (i11 > 0) {
                            i4 = i11;
                        } else {
                            i4 = n54Var.F1;
                        }
                        b34Var.k(i11, i4);
                        return;
                    } else {
                        int i12 = i - n54Var.F1;
                        if (i12 < arrayList3.size()) {
                            if (i12 >= arrayList3.size()) {
                                i12 = arrayList3.size() - 1;
                            }
                            n54Var.J0 = false;
                            w24Var.I0();
                            n54Var.F(f54Var.E(arrayList3.get(i12)), 0);
                            n54Var.D(0);
                            n54Var.m(0);
                            int i13 = n54Var.H1;
                            if (i13 <= 0 && (i13 = n54Var.G1) <= 0) {
                                i13 = n54Var.F1;
                            }
                            b34Var.k(i, i13);
                            n54Var.Y1 = false;
                            n54Var.Y();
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
        n54 n54Var = this.b;
        int i7 = n54Var.D1;
        int[] iArr = n54Var.E1;
        a44 a44Var = n54Var.Q;
        d04 d04Var = n54Var.C1;
        if (view instanceof w44) {
            w44 w44Var = (w44) view;
            cj9 cj9Var = null;
            if (w44Var.b) {
                View I = a44Var.I(view);
                if (I != null) {
                    cj9Var = a44Var.W(I);
                }
                if (cj9Var != null && cj9Var.b() <= n54Var.getRecentEmoji().size()) {
                    n54Var.u1.n();
                }
                a44Var.I1(view);
                return true;
            } else if (w44Var.getSpan() == null && (str = (String) w44Var.getTag()) != null) {
                String replace = str.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                if (!w44Var.b) {
                    str2 = (String) sy3.j.get(replace);
                } else {
                    str2 = null;
                }
                if (xt2.a(replace, null, null) != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z || l04.k.contains(replace)) {
                    n54Var.S1 = w44Var;
                    n54Var.V1 = n54Var.T1;
                    n54Var.W1 = n54Var.U1;
                    if (z) {
                        replace = n54.a(replace, str2);
                    } else {
                        int indexOf = xt2.a.indexOf(str2) + 1;
                        c04 c04Var = d04Var.c;
                        int[] iArr2 = c04Var.n;
                        if (iArr2[0] != indexOf) {
                            iArr2[0] = indexOf;
                            c04Var.invalidate();
                        }
                    }
                    d04Var.getClass();
                    c04 c04Var2 = d04Var.c;
                    int i8 = d04Var.e;
                    if (xt2.a(replace, null, null) != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    d04Var.d = z2;
                    int i9 = 3;
                    Drawable[] drawableArr = c04Var2.b;
                    int[] iArr3 = c04Var2.n;
                    c04Var2.f = z2;
                    c04Var2.e = replace;
                    int i10 = 5;
                    if (z2) {
                        drawableArr[0] = xt2.a(replace, -1, -1);
                        drawableArr[1] = xt2.a(c04Var2.e, 0, -2);
                        drawableArr[2] = xt2.a(c04Var2.e, 1, -2);
                        drawableArr[3] = xt2.a(c04Var2.e, 2, -2);
                        drawableArr[4] = xt2.a(c04Var2.e, 3, -2);
                        drawableArr[5] = xt2.a(c04Var2.e, 4, -2);
                        drawableArr[6] = xt2.a(c04Var2.e, -2, 0);
                        drawableArr[7] = xt2.a(c04Var2.e, -2, 1);
                        drawableArr[8] = xt2.a(c04Var2.e, -2, 2);
                        drawableArr[9] = xt2.a(c04Var2.e, -2, 3);
                        drawableArr[10] = xt2.a(c04Var2.e, -2, 4);
                        Pair c = xt2.c(replace);
                        if (c != null) {
                            int intValue = ((Integer) c.first).intValue();
                            if (iArr3[0] != intValue) {
                                iArr3[0] = intValue;
                                c04Var2.invalidate();
                            }
                            int intValue2 = ((Integer) c.second).intValue();
                            if (iArr3[1] != intValue2) {
                                iArr3[1] = intValue2;
                                c04Var2.invalidate();
                            }
                            if (iArr3[0] == iArr3[1]) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            c04Var2.H = z3;
                        }
                        c04Var2.J = true;
                    } else {
                        for (int i11 = 0; i11 < 6; i11++) {
                            if (i11 != 0) {
                                str3 = n54.a(replace, (String) xt2.a.get(i11 - 1));
                            } else {
                                str3 = replace;
                            }
                            drawableArr[i11] = sy3.f(str3);
                        }
                    }
                    c04Var2.invalidate();
                    int i12 = i8 * 6;
                    if (d04Var.d) {
                        i2 = 3;
                    } else {
                        i2 = 0;
                    }
                    d04Var.setWidth(bm.M(i2 + 30) + i12);
                    float f3 = 15.0f;
                    if (d04Var.d) {
                        f = 11.66f;
                    } else {
                        f = 15.0f;
                    }
                    int M = bm.M(f);
                    if (d04Var.d) {
                        i3 = 2;
                    } else {
                        i3 = 1;
                    }
                    d04Var.setHeight((i3 * i8) + M);
                    int i13 = i8 * 6;
                    if (!d04Var.d) {
                        i9 = 0;
                    }
                    int M2 = bm.M(i9 + 30) + i13;
                    if (d04Var.d) {
                        f3 = 11.66f;
                    }
                    int M3 = bm.M(f3);
                    if (d04Var.d) {
                        i4 = 2;
                    } else {
                        i4 = 1;
                    }
                    int i14 = (i4 * i8) + M3;
                    w44Var.getLocationOnScreen(iArr);
                    if (!d04Var.d) {
                        int i15 = c04Var2.n[0];
                        int i16 = i15 * i7;
                        int i17 = i15 << 2;
                        if (!bm.S1()) {
                            i10 = 1;
                        }
                        i5 = bm.M(i17 - i10) + i16;
                    } else {
                        i5 = 0;
                    }
                    if (iArr[0] - i5 < bm.M(5.0f)) {
                        i5 = xr1.k(5.0f, iArr[0] - i5, i5);
                    } else {
                        int i18 = (iArr[0] - i5) + M2;
                        Point point = bm.q;
                        if (i18 > point.x - bm.M(5.0f)) {
                            i5 += ((iArr[0] - i5) + M2) - (point.x - bm.M(5.0f));
                        }
                    }
                    int i19 = -i5;
                    if (w44Var.getTop() < 0) {
                        i6 = w44Var.getTop();
                    } else {
                        i6 = 0;
                    }
                    if (bm.S1()) {
                        f2 = 30.0f;
                    } else {
                        f2 = 22.0f;
                    }
                    c04Var2.setArrowX((bm.M(f2) - i19) + ((int) bm.O(0.5f)));
                    d04Var.setFocusable(true);
                    d04Var.showAsDropDown(view, i19, (((view.getMeasuredHeight() - i7) / 2) + ((-view.getMeasuredHeight()) - i14)) - i6);
                    n54Var.h.requestDisallowInterceptTouchEvent(true);
                    a44Var.j1(true);
                    a44Var.I1(view);
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void o(int i) {
        n54 n54Var = this.b;
        wt3 wt3Var = n54Var.j2;
        if (Build.VERSION.SDK_INT >= 31 && wt3Var != null) {
            if (q7e.a(i, 4)) {
                wt3Var.h(n54Var.m2.e());
            }
            wt3Var.e(n54Var.k2, n54Var.getWidth(), n54Var.getHeight());
        }
    }

    @Override
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        this.b.R();
    }

    @Override
    public final void o0(float f, int i) {
    }
}
