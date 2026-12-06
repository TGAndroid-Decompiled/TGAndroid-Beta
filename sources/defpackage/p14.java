package defpackage;

import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;
public final class p14 implements p25, sd9, x1a, wa4 {
    public final byte a;
    public final w44 b;

    public p14(w44 w44Var, byte b) {
        this.a = b;
        this.b = w44Var;
    }

    @Override
    public final void a(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        j44 j44Var;
        byte b = this.a;
        w44 w44Var = this.b;
        switch (b) {
            case 2:
                c44 c44Var = w44Var.j0;
                int i7 = w44Var.d1;
                b44 b44Var = w44Var.o0;
                e44 e44Var = w44Var.l0;
                if (i != w44Var.t0 || !b44Var.y.isEmpty()) {
                    w44Var.i0.G0();
                    w44Var.q0.k(i, 0);
                    if (i != w44Var.s0 && i != w44Var.t0) {
                        ArrayList arrayList = qh7.s1(i7).A3;
                        w44Var.k0.H((String) arrayList.get(i - w44Var.u0));
                        int i8 = i - w44Var.u0;
                        if (i8 > 0) {
                            e44Var.a((String) arrayList.get(i8 - 1), true);
                        }
                        if (i - w44Var.u0 < arrayList.size() - 1) {
                            e44Var.a((String) arrayList.get((i - w44Var.u0) + 1), true);
                        }
                    } else {
                        w44Var.p0.d.setText("");
                        if (i == w44Var.t0 && (i3 = b44Var.J) >= 1) {
                            c44Var.g1(i3, -ul.M(4.0f));
                        } else {
                            x34 x34Var = w44Var.u1;
                            if (x34Var != null && x34Var.A()) {
                                i2 = 0;
                            } else {
                                i2 = 1;
                            }
                            c44Var.g1(i2, 0);
                        }
                        if (i == w44Var.t0) {
                            ArrayList arrayList2 = qh7.s1(i7).A3;
                            if (!arrayList2.isEmpty()) {
                                e44Var.a((String) arrayList2.get(0), true);
                            }
                        }
                    }
                    w44Var.D(2);
                    return;
                }
                return;
            default:
                i24 i24Var = w44Var.H0;
                ArrayList arrayList3 = w44Var.e1;
                j24 j24Var = w44Var.C0;
                o44 o44Var = w44Var.z0;
                e24 e24Var = w44Var.E0;
                if (!w44Var.T0) {
                    if (i == w44Var.I1) {
                        w44Var.u1.g(new vdc(w44Var.getContext(), new r24(w44Var), w44Var.y1, w44Var.z1, w44Var.A1, null, w44Var.a2));
                        return;
                    }
                    if (i24Var != null && (j44Var = i24Var.r) != null && j44Var.getSelectedCategory() != null) {
                        i24Var.b(null, false);
                        j44Var.P1(null);
                    }
                    if (i == w44Var.G1) {
                        e24Var.G0();
                        w44Var.F(o44Var.E("recent"), 0);
                        w44Var.D(0);
                        int i9 = w44Var.G1;
                        if (i9 > 0) {
                            i6 = i9;
                        } else {
                            i6 = w44Var.F1;
                        }
                        j24Var.k(i9, i6);
                        return;
                    } else if (i == w44Var.H1) {
                        e24Var.G0();
                        w44Var.F(o44Var.E("fav"), 0);
                        w44Var.D(0);
                        int i10 = w44Var.H1;
                        if (i10 > 0) {
                            i5 = i10;
                        } else {
                            i5 = w44Var.F1;
                        }
                        j24Var.k(i10, i5);
                        return;
                    } else if (i == w44Var.J1) {
                        e24Var.G0();
                        w44Var.F(o44Var.E("premium"), 0);
                        w44Var.D(0);
                        int i11 = w44Var.J1;
                        if (i11 > 0) {
                            i4 = i11;
                        } else {
                            i4 = w44Var.F1;
                        }
                        j24Var.k(i11, i4);
                        return;
                    } else {
                        int i12 = i - w44Var.F1;
                        if (i12 < arrayList3.size()) {
                            if (i12 >= arrayList3.size()) {
                                i12 = arrayList3.size() - 1;
                            }
                            w44Var.J0 = false;
                            e24Var.G0();
                            w44Var.F(o44Var.E(arrayList3.get(i12)), 0);
                            w44Var.D(0);
                            w44Var.m(0);
                            int i13 = w44Var.H1;
                            if (i13 <= 0 && (i13 = w44Var.G1) <= 0) {
                                i13 = w44Var.F1;
                            }
                            j24Var.k(i, i13);
                            w44Var.Y1 = false;
                            w44Var.Z();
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
        w44 w44Var = this.b;
        int i7 = w44Var.D1;
        int[] iArr = w44Var.E1;
        j34 j34Var = w44Var.Q;
        kz3 kz3Var = w44Var.C1;
        if (view instanceof f44) {
            f44 f44Var = (f44) view;
            ef9 ef9Var = null;
            if (f44Var.c) {
                View G = j34Var.G(view);
                if (G != null) {
                    ef9Var = j34Var.U(G);
                }
                if (ef9Var != null && ef9Var.b() <= w44Var.getRecentEmoji().size()) {
                    w44Var.u1.n();
                }
                j34Var.H1(view);
                return true;
            } else if (f44Var.getSpan() == null && (str = (String) f44Var.getTag()) != null) {
                String replace = str.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                if (!f44Var.c) {
                    str2 = (String) yx3.j.get(replace);
                } else {
                    str2 = null;
                }
                if (jt2.a(replace, null, null) != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z || sz3.l.contains(replace)) {
                    w44Var.S1 = f44Var;
                    w44Var.V1 = w44Var.T1;
                    w44Var.W1 = w44Var.U1;
                    if (z) {
                        replace = w44.a(replace, str2);
                    } else {
                        int indexOf = jt2.a.indexOf(str2) + 1;
                        jz3 jz3Var = kz3Var.c;
                        int[] iArr2 = jz3Var.n;
                        if (iArr2[0] != indexOf) {
                            iArr2[0] = indexOf;
                            jz3Var.invalidate();
                        }
                    }
                    kz3Var.getClass();
                    jz3 jz3Var2 = kz3Var.c;
                    int i8 = kz3Var.e;
                    if (jt2.a(replace, null, null) != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    kz3Var.d = z2;
                    int i9 = 3;
                    Drawable[] drawableArr = jz3Var2.b;
                    int[] iArr3 = jz3Var2.n;
                    jz3Var2.f = z2;
                    jz3Var2.e = replace;
                    int i10 = 5;
                    if (z2) {
                        drawableArr[0] = jt2.a(replace, -1, -1);
                        drawableArr[1] = jt2.a(jz3Var2.e, 0, -2);
                        drawableArr[2] = jt2.a(jz3Var2.e, 1, -2);
                        drawableArr[3] = jt2.a(jz3Var2.e, 2, -2);
                        drawableArr[4] = jt2.a(jz3Var2.e, 3, -2);
                        drawableArr[5] = jt2.a(jz3Var2.e, 4, -2);
                        drawableArr[6] = jt2.a(jz3Var2.e, -2, 0);
                        drawableArr[7] = jt2.a(jz3Var2.e, -2, 1);
                        drawableArr[8] = jt2.a(jz3Var2.e, -2, 2);
                        drawableArr[9] = jt2.a(jz3Var2.e, -2, 3);
                        drawableArr[10] = jt2.a(jz3Var2.e, -2, 4);
                        Pair c = jt2.c(replace);
                        if (c != null) {
                            int intValue = ((Integer) c.first).intValue();
                            if (iArr3[0] != intValue) {
                                iArr3[0] = intValue;
                                jz3Var2.invalidate();
                            }
                            int intValue2 = ((Integer) c.second).intValue();
                            if (iArr3[1] != intValue2) {
                                iArr3[1] = intValue2;
                                jz3Var2.invalidate();
                            }
                            if (iArr3[0] == iArr3[1]) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            jz3Var2.H = z3;
                        }
                        jz3Var2.J = true;
                    } else {
                        for (int i11 = 0; i11 < 6; i11++) {
                            if (i11 != 0) {
                                str3 = w44.a(replace, (String) jt2.a.get(i11 - 1));
                            } else {
                                str3 = replace;
                            }
                            drawableArr[i11] = yx3.f(str3);
                        }
                    }
                    jz3Var2.invalidate();
                    int i12 = i8 * 6;
                    if (kz3Var.d) {
                        i2 = 3;
                    } else {
                        i2 = 0;
                    }
                    kz3Var.setWidth(ul.M(i2 + 30) + i12);
                    float f3 = 15.0f;
                    if (kz3Var.d) {
                        f = 11.66f;
                    } else {
                        f = 15.0f;
                    }
                    int M = ul.M(f);
                    if (kz3Var.d) {
                        i3 = 2;
                    } else {
                        i3 = 1;
                    }
                    kz3Var.setHeight((i3 * i8) + M);
                    int i13 = i8 * 6;
                    if (!kz3Var.d) {
                        i9 = 0;
                    }
                    int M2 = ul.M(i9 + 30) + i13;
                    if (kz3Var.d) {
                        f3 = 11.66f;
                    }
                    int M3 = ul.M(f3);
                    if (kz3Var.d) {
                        i4 = 2;
                    } else {
                        i4 = 1;
                    }
                    int i14 = (i4 * i8) + M3;
                    f44Var.getLocationOnScreen(iArr);
                    if (!kz3Var.d) {
                        int i15 = jz3Var2.n[0];
                        int i16 = i15 * i7;
                        int i17 = i15 << 2;
                        if (!ul.Q1()) {
                            i10 = 1;
                        }
                        i5 = ul.M(i17 - i10) + i16;
                    } else {
                        i5 = 0;
                    }
                    if (iArr[0] - i5 < ul.M(5.0f)) {
                        i5 = f10.A(5.0f, iArr[0] - i5, i5);
                    } else {
                        int i18 = (iArr[0] - i5) + M2;
                        Point point = ul.q;
                        if (i18 > point.x - ul.M(5.0f)) {
                            i5 += ((iArr[0] - i5) + M2) - (point.x - ul.M(5.0f));
                        }
                    }
                    int i19 = -i5;
                    if (f44Var.getTop() < 0) {
                        i6 = f44Var.getTop();
                    } else {
                        i6 = 0;
                    }
                    if (ul.Q1()) {
                        f2 = 30.0f;
                    } else {
                        f2 = 22.0f;
                    }
                    jz3Var2.setArrowX((ul.M(f2) - i19) + ((int) ul.O(0.5f)));
                    kz3Var.setFocusable(true);
                    kz3Var.showAsDropDown(view, i19, (((view.getMeasuredHeight() - i7) / 2) + ((-view.getMeasuredHeight()) - i14)) - i6);
                    w44Var.h.requestDisallowInterceptTouchEvent(true);
                    j34Var.i1(true);
                    j34Var.H1(view);
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void j(int i) {
        w44 w44Var = this.b;
        at3 at3Var = w44Var.k2;
        if (Build.VERSION.SDK_INT >= 31 && at3Var != null) {
            if (v1e.a(i, 4)) {
                at3Var.h(w44Var.n2.e());
            }
            at3Var.e(w44Var.l2, w44Var.getWidth(), w44Var.getHeight());
        }
    }

    @Override
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        this.b.S();
    }

    @Override
    public final void J(float f, int i) {
    }
}
