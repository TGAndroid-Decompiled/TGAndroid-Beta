package defpackage;

import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;
public final class h24 implements h45, tf9, s3a, pb4 {
    public final byte a;
    public final o54 b;

    public h24(o54 o54Var, byte b) {
        this.a = b;
        this.b = o54Var;
    }

    @Override
    public final void a(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        b54 b54Var;
        byte b = this.a;
        o54 o54Var = this.b;
        switch (b) {
            case 2:
                u44 u44Var = o54Var.j0;
                int i7 = o54Var.d1;
                t44 t44Var = o54Var.o0;
                w44 w44Var = o54Var.l0;
                if (i != o54Var.t0 || !t44Var.y.isEmpty()) {
                    o54Var.i0.H0();
                    o54Var.q0.k(i, 0);
                    if (i != o54Var.s0 && i != o54Var.t0) {
                        ArrayList arrayList = lj7.s1(i7).A3;
                        o54Var.k0.H((String) arrayList.get(i - o54Var.u0));
                        int i8 = i - o54Var.u0;
                        if (i8 > 0) {
                            w44Var.a((String) arrayList.get(i8 - 1), true);
                        }
                        if (i - o54Var.u0 < arrayList.size() - 1) {
                            w44Var.a((String) arrayList.get((i - o54Var.u0) + 1), true);
                        }
                    } else {
                        o54Var.p0.d.setText("");
                        if (i == o54Var.t0 && (i3 = t44Var.J) >= 1) {
                            u44Var.g1(i3, -bm.M(4.0f));
                        } else {
                            p44 p44Var = o54Var.u1;
                            if (p44Var != null && p44Var.A()) {
                                i2 = 0;
                            } else {
                                i2 = 1;
                            }
                            u44Var.g1(i2, 0);
                        }
                        if (i == o54Var.t0) {
                            ArrayList arrayList2 = lj7.s1(i7).A3;
                            if (!arrayList2.isEmpty()) {
                                w44Var.a((String) arrayList2.get(0), true);
                            }
                        }
                    }
                    o54Var.D(2);
                    return;
                }
                return;
            default:
                a34 a34Var = o54Var.H0;
                ArrayList arrayList3 = o54Var.e1;
                b34 b34Var = o54Var.C0;
                g54 g54Var = o54Var.z0;
                w24 w24Var = o54Var.E0;
                if (!o54Var.T0) {
                    if (i == o54Var.I1) {
                        o54Var.u1.g(new kgc(o54Var.getContext(), new j34(o54Var), o54Var.y1, o54Var.z1, o54Var.A1, null, o54Var.a2));
                        return;
                    }
                    if (a34Var != null && (b54Var = a34Var.r) != null && b54Var.getSelectedCategory() != null) {
                        a34Var.b(null, false);
                        b54Var.P1(null);
                    }
                    if (i == o54Var.G1) {
                        w24Var.H0();
                        o54Var.G(g54Var.E("recent"), 0);
                        o54Var.D(0);
                        int i9 = o54Var.G1;
                        if (i9 > 0) {
                            i6 = i9;
                        } else {
                            i6 = o54Var.F1;
                        }
                        b34Var.k(i9, i6);
                        return;
                    } else if (i == o54Var.H1) {
                        w24Var.H0();
                        o54Var.G(g54Var.E("fav"), 0);
                        o54Var.D(0);
                        int i10 = o54Var.H1;
                        if (i10 > 0) {
                            i5 = i10;
                        } else {
                            i5 = o54Var.F1;
                        }
                        b34Var.k(i10, i5);
                        return;
                    } else if (i == o54Var.J1) {
                        w24Var.H0();
                        o54Var.G(g54Var.E("premium"), 0);
                        o54Var.D(0);
                        int i11 = o54Var.J1;
                        if (i11 > 0) {
                            i4 = i11;
                        } else {
                            i4 = o54Var.F1;
                        }
                        b34Var.k(i11, i4);
                        return;
                    } else {
                        int i12 = i - o54Var.F1;
                        if (i12 < arrayList3.size()) {
                            if (i12 >= arrayList3.size()) {
                                i12 = arrayList3.size() - 1;
                            }
                            o54Var.J0 = false;
                            w24Var.H0();
                            o54Var.G(g54Var.E(arrayList3.get(i12)), 0);
                            o54Var.D(0);
                            o54Var.m(0);
                            int i13 = o54Var.H1;
                            if (i13 <= 0 && (i13 = o54Var.G1) <= 0) {
                                i13 = o54Var.F1;
                            }
                            b34Var.k(i, i13);
                            o54Var.Y1 = false;
                            o54Var.Z();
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
        o54 o54Var = this.b;
        int i7 = o54Var.D1;
        int[] iArr = o54Var.E1;
        b44 b44Var = o54Var.Q;
        c04 c04Var = o54Var.C1;
        if (view instanceof x44) {
            x44 x44Var = (x44) view;
            eh9 eh9Var = null;
            if (x44Var.c) {
                View H = b44Var.H(view);
                if (H != null) {
                    eh9Var = b44Var.V(H);
                }
                if (eh9Var != null && eh9Var.b() <= o54Var.getRecentEmoji().size()) {
                    o54Var.u1.n();
                }
                b44Var.H1(view);
                return true;
            } else if (x44Var.getSpan() == null && (str = (String) x44Var.getTag()) != null) {
                String replace = str.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                if (!x44Var.c) {
                    str2 = (String) qy3.j.get(replace);
                } else {
                    str2 = null;
                }
                if (zt2.a(replace, null, null) != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z || k04.k.contains(replace)) {
                    o54Var.S1 = x44Var;
                    o54Var.V1 = o54Var.T1;
                    o54Var.W1 = o54Var.U1;
                    if (z) {
                        replace = o54.c(replace, str2);
                    } else {
                        int indexOf = zt2.a.indexOf(str2) + 1;
                        b04 b04Var = c04Var.c;
                        int[] iArr2 = b04Var.n;
                        if (iArr2[0] != indexOf) {
                            iArr2[0] = indexOf;
                            b04Var.invalidate();
                        }
                    }
                    c04Var.getClass();
                    b04 b04Var2 = c04Var.c;
                    int i8 = c04Var.e;
                    if (zt2.a(replace, null, null) != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    c04Var.d = z2;
                    int i9 = 3;
                    Drawable[] drawableArr = b04Var2.b;
                    int[] iArr3 = b04Var2.n;
                    b04Var2.f = z2;
                    b04Var2.e = replace;
                    int i10 = 5;
                    if (z2) {
                        drawableArr[0] = zt2.a(replace, -1, -1);
                        drawableArr[1] = zt2.a(b04Var2.e, 0, -2);
                        drawableArr[2] = zt2.a(b04Var2.e, 1, -2);
                        drawableArr[3] = zt2.a(b04Var2.e, 2, -2);
                        drawableArr[4] = zt2.a(b04Var2.e, 3, -2);
                        drawableArr[5] = zt2.a(b04Var2.e, 4, -2);
                        drawableArr[6] = zt2.a(b04Var2.e, -2, 0);
                        drawableArr[7] = zt2.a(b04Var2.e, -2, 1);
                        drawableArr[8] = zt2.a(b04Var2.e, -2, 2);
                        drawableArr[9] = zt2.a(b04Var2.e, -2, 3);
                        drawableArr[10] = zt2.a(b04Var2.e, -2, 4);
                        Pair c = zt2.c(replace);
                        if (c != null) {
                            int intValue = ((Integer) c.first).intValue();
                            if (iArr3[0] != intValue) {
                                iArr3[0] = intValue;
                                b04Var2.invalidate();
                            }
                            int intValue2 = ((Integer) c.second).intValue();
                            if (iArr3[1] != intValue2) {
                                iArr3[1] = intValue2;
                                b04Var2.invalidate();
                            }
                            if (iArr3[0] == iArr3[1]) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            b04Var2.H = z3;
                        }
                        b04Var2.J = true;
                    } else {
                        for (int i11 = 0; i11 < 6; i11++) {
                            if (i11 != 0) {
                                str3 = o54.c(replace, (String) zt2.a.get(i11 - 1));
                            } else {
                                str3 = replace;
                            }
                            drawableArr[i11] = qy3.f(str3);
                        }
                    }
                    b04Var2.invalidate();
                    int i12 = i8 * 6;
                    if (c04Var.d) {
                        i2 = 3;
                    } else {
                        i2 = 0;
                    }
                    c04Var.setWidth(bm.M(i2 + 30) + i12);
                    float f3 = 15.0f;
                    if (c04Var.d) {
                        f = 11.66f;
                    } else {
                        f = 15.0f;
                    }
                    int M = bm.M(f);
                    if (c04Var.d) {
                        i3 = 2;
                    } else {
                        i3 = 1;
                    }
                    c04Var.setHeight((i3 * i8) + M);
                    int i13 = i8 * 6;
                    if (!c04Var.d) {
                        i9 = 0;
                    }
                    int M2 = bm.M(i9 + 30) + i13;
                    if (c04Var.d) {
                        f3 = 11.66f;
                    }
                    int M3 = bm.M(f3);
                    if (c04Var.d) {
                        i4 = 2;
                    } else {
                        i4 = 1;
                    }
                    int i14 = (i4 * i8) + M3;
                    x44Var.getLocationOnScreen(iArr);
                    if (!c04Var.d) {
                        int i15 = b04Var2.n[0];
                        int i16 = i15 * i7;
                        int i17 = i15 << 2;
                        if (!bm.R1()) {
                            i10 = 1;
                        }
                        i5 = bm.M(i17 - i10) + i16;
                    } else {
                        i5 = 0;
                    }
                    if (iArr[0] - i5 < bm.M(5.0f)) {
                        i5 = ds1.k(5.0f, iArr[0] - i5, i5);
                    } else {
                        int i18 = (iArr[0] - i5) + M2;
                        Point point = bm.q;
                        if (i18 > point.x - bm.M(5.0f)) {
                            i5 += ((iArr[0] - i5) + M2) - (point.x - bm.M(5.0f));
                        }
                    }
                    int i19 = -i5;
                    if (x44Var.getTop() < 0) {
                        i6 = x44Var.getTop();
                    } else {
                        i6 = 0;
                    }
                    if (bm.R1()) {
                        f2 = 30.0f;
                    } else {
                        f2 = 22.0f;
                    }
                    b04Var2.setArrowX((bm.M(f2) - i19) + ((int) bm.O(0.5f)));
                    c04Var.setFocusable(true);
                    c04Var.showAsDropDown(view, i19, (((view.getMeasuredHeight() - i7) / 2) + ((-view.getMeasuredHeight()) - i14)) - i6);
                    o54Var.h.requestDisallowInterceptTouchEvent(true);
                    b44Var.i1(true);
                    b44Var.H1(view);
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void q(int i) {
        o54 o54Var = this.b;
        st3 st3Var = o54Var.k2;
        if (Build.VERSION.SDK_INT >= 31 && st3Var != null) {
            if (j4e.a(i, 4)) {
                st3Var.h(o54Var.n2.e());
            }
            st3Var.e(o54Var.l2, o54Var.getWidth(), o54Var.getHeight());
        }
    }

    @Override
    public final void u(int i, float f, float f2, qb4 qb4Var) {
        this.b.S();
    }

    @Override
    public final void E(float f, int i) {
    }
}
