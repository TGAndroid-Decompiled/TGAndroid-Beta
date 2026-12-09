package defpackage;

import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;
public final class u14 implements u35, xe9, s2a, ab4 {
    public final byte a;
    public final a54 b;

    public u14(a54 a54Var, byte b) {
        this.a = b;
        this.b = a54Var;
    }

    @Override
    public final void a(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        n44 n44Var;
        byte b = this.a;
        a54 a54Var = this.b;
        switch (b) {
            case 2:
                g44 g44Var = a54Var.j0;
                int i7 = a54Var.d1;
                f44 f44Var = a54Var.o0;
                i44 i44Var = a54Var.l0;
                if (i != a54Var.t0 || !f44Var.y.isEmpty()) {
                    a54Var.i0.G0();
                    a54Var.q0.k(i, 0);
                    if (i != a54Var.s0 && i != a54Var.t0) {
                        ArrayList arrayList = xi7.s1(i7).A3;
                        a54Var.k0.H((String) arrayList.get(i - a54Var.u0));
                        int i8 = i - a54Var.u0;
                        if (i8 > 0) {
                            i44Var.a((String) arrayList.get(i8 - 1), true);
                        }
                        if (i - a54Var.u0 < arrayList.size() - 1) {
                            i44Var.a((String) arrayList.get((i - a54Var.u0) + 1), true);
                        }
                    } else {
                        a54Var.p0.d.setText("");
                        if (i == a54Var.t0 && (i3 = f44Var.J) >= 1) {
                            g44Var.g1(i3, -bm.M(4.0f));
                        } else {
                            b44 b44Var = a54Var.u1;
                            if (b44Var != null && b44Var.A()) {
                                i2 = 0;
                            } else {
                                i2 = 1;
                            }
                            g44Var.g1(i2, 0);
                        }
                        if (i == a54Var.t0) {
                            ArrayList arrayList2 = xi7.s1(i7).A3;
                            if (!arrayList2.isEmpty()) {
                                i44Var.a((String) arrayList2.get(0), true);
                            }
                        }
                    }
                    a54Var.E(2);
                    return;
                }
                return;
            default:
                m24 m24Var = a54Var.H0;
                ArrayList arrayList3 = a54Var.e1;
                n24 n24Var = a54Var.C0;
                s44 s44Var = a54Var.z0;
                j24 j24Var = a54Var.E0;
                if (!a54Var.T0) {
                    if (i == a54Var.I1) {
                        a54Var.u1.g(new pec(a54Var.getContext(), new v24(a54Var), a54Var.y1, a54Var.z1, a54Var.A1, null, a54Var.a2));
                        return;
                    }
                    if (m24Var != null && (n44Var = m24Var.r) != null && n44Var.getSelectedCategory() != null) {
                        m24Var.b(null, false);
                        n44Var.P1(null);
                    }
                    if (i == a54Var.G1) {
                        j24Var.G0();
                        a54Var.G(s44Var.E("recent"), 0);
                        a54Var.E(0);
                        int i9 = a54Var.G1;
                        if (i9 > 0) {
                            i6 = i9;
                        } else {
                            i6 = a54Var.F1;
                        }
                        n24Var.k(i9, i6);
                        return;
                    } else if (i == a54Var.H1) {
                        j24Var.G0();
                        a54Var.G(s44Var.E("fav"), 0);
                        a54Var.E(0);
                        int i10 = a54Var.H1;
                        if (i10 > 0) {
                            i5 = i10;
                        } else {
                            i5 = a54Var.F1;
                        }
                        n24Var.k(i10, i5);
                        return;
                    } else if (i == a54Var.J1) {
                        j24Var.G0();
                        a54Var.G(s44Var.E("premium"), 0);
                        a54Var.E(0);
                        int i11 = a54Var.J1;
                        if (i11 > 0) {
                            i4 = i11;
                        } else {
                            i4 = a54Var.F1;
                        }
                        n24Var.k(i11, i4);
                        return;
                    } else {
                        int i12 = i - a54Var.F1;
                        if (i12 < arrayList3.size()) {
                            if (i12 >= arrayList3.size()) {
                                i12 = arrayList3.size() - 1;
                            }
                            a54Var.J0 = false;
                            j24Var.G0();
                            a54Var.G(s44Var.E(arrayList3.get(i12)), 0);
                            a54Var.E(0);
                            a54Var.m(0);
                            int i13 = a54Var.H1;
                            if (i13 <= 0 && (i13 = a54Var.G1) <= 0) {
                                i13 = a54Var.F1;
                            }
                            n24Var.k(i, i13);
                            a54Var.Y1 = false;
                            a54Var.Z();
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
        a54 a54Var = this.b;
        int i7 = a54Var.D1;
        int[] iArr = a54Var.E1;
        n34 n34Var = a54Var.Q;
        oz3 oz3Var = a54Var.C1;
        if (view instanceof j44) {
            j44 j44Var = (j44) view;
            ig9 ig9Var = null;
            if (j44Var.c) {
                View G = n34Var.G(view);
                if (G != null) {
                    ig9Var = n34Var.U(G);
                }
                if (ig9Var != null && ig9Var.b() <= a54Var.getRecentEmoji().size()) {
                    a54Var.u1.n();
                }
                n34Var.H1(view);
                return true;
            } else if (j44Var.getSpan() == null && (str = (String) j44Var.getTag()) != null) {
                String replace = str.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                if (!j44Var.c) {
                    str2 = (String) dy3.j.get(replace);
                } else {
                    str2 = null;
                }
                if (ot2.a(replace, null, null) != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z || wz3.l.contains(replace)) {
                    a54Var.S1 = j44Var;
                    a54Var.V1 = a54Var.T1;
                    a54Var.W1 = a54Var.U1;
                    if (z) {
                        replace = a54.a(replace, str2);
                    } else {
                        int indexOf = ot2.a.indexOf(str2) + 1;
                        nz3 nz3Var = oz3Var.c;
                        int[] iArr2 = nz3Var.n;
                        if (iArr2[0] != indexOf) {
                            iArr2[0] = indexOf;
                            nz3Var.invalidate();
                        }
                    }
                    oz3Var.getClass();
                    nz3 nz3Var2 = oz3Var.c;
                    int i8 = oz3Var.e;
                    if (ot2.a(replace, null, null) != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    oz3Var.d = z2;
                    int i9 = 3;
                    Drawable[] drawableArr = nz3Var2.b;
                    int[] iArr3 = nz3Var2.n;
                    nz3Var2.f = z2;
                    nz3Var2.e = replace;
                    int i10 = 5;
                    if (z2) {
                        drawableArr[0] = ot2.a(replace, -1, -1);
                        drawableArr[1] = ot2.a(nz3Var2.e, 0, -2);
                        drawableArr[2] = ot2.a(nz3Var2.e, 1, -2);
                        drawableArr[3] = ot2.a(nz3Var2.e, 2, -2);
                        drawableArr[4] = ot2.a(nz3Var2.e, 3, -2);
                        drawableArr[5] = ot2.a(nz3Var2.e, 4, -2);
                        drawableArr[6] = ot2.a(nz3Var2.e, -2, 0);
                        drawableArr[7] = ot2.a(nz3Var2.e, -2, 1);
                        drawableArr[8] = ot2.a(nz3Var2.e, -2, 2);
                        drawableArr[9] = ot2.a(nz3Var2.e, -2, 3);
                        drawableArr[10] = ot2.a(nz3Var2.e, -2, 4);
                        Pair c = ot2.c(replace);
                        if (c != null) {
                            int intValue = ((Integer) c.first).intValue();
                            if (iArr3[0] != intValue) {
                                iArr3[0] = intValue;
                                nz3Var2.invalidate();
                            }
                            int intValue2 = ((Integer) c.second).intValue();
                            if (iArr3[1] != intValue2) {
                                iArr3[1] = intValue2;
                                nz3Var2.invalidate();
                            }
                            if (iArr3[0] == iArr3[1]) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            nz3Var2.H = z3;
                        }
                        nz3Var2.J = true;
                    } else {
                        for (int i11 = 0; i11 < 6; i11++) {
                            if (i11 != 0) {
                                str3 = a54.a(replace, (String) ot2.a.get(i11 - 1));
                            } else {
                                str3 = replace;
                            }
                            drawableArr[i11] = dy3.f(str3);
                        }
                    }
                    nz3Var2.invalidate();
                    int i12 = i8 * 6;
                    if (oz3Var.d) {
                        i2 = 3;
                    } else {
                        i2 = 0;
                    }
                    oz3Var.setWidth(bm.M(i2 + 30) + i12);
                    float f3 = 15.0f;
                    if (oz3Var.d) {
                        f = 11.66f;
                    } else {
                        f = 15.0f;
                    }
                    int M = bm.M(f);
                    if (oz3Var.d) {
                        i3 = 2;
                    } else {
                        i3 = 1;
                    }
                    oz3Var.setHeight((i3 * i8) + M);
                    int i13 = i8 * 6;
                    if (!oz3Var.d) {
                        i9 = 0;
                    }
                    int M2 = bm.M(i9 + 30) + i13;
                    if (oz3Var.d) {
                        f3 = 11.66f;
                    }
                    int M3 = bm.M(f3);
                    if (oz3Var.d) {
                        i4 = 2;
                    } else {
                        i4 = 1;
                    }
                    int i14 = (i4 * i8) + M3;
                    j44Var.getLocationOnScreen(iArr);
                    if (!oz3Var.d) {
                        int i15 = nz3Var2.n[0];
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
                        i5 = k10.A(5.0f, iArr[0] - i5, i5);
                    } else {
                        int i18 = (iArr[0] - i5) + M2;
                        Point point = bm.q;
                        if (i18 > point.x - bm.M(5.0f)) {
                            i5 += ((iArr[0] - i5) + M2) - (point.x - bm.M(5.0f));
                        }
                    }
                    int i19 = -i5;
                    if (j44Var.getTop() < 0) {
                        i6 = j44Var.getTop();
                    } else {
                        i6 = 0;
                    }
                    if (bm.R1()) {
                        f2 = 30.0f;
                    } else {
                        f2 = 22.0f;
                    }
                    nz3Var2.setArrowX((bm.M(f2) - i19) + ((int) bm.O(0.5f)));
                    oz3Var.setFocusable(true);
                    oz3Var.showAsDropDown(view, i19, (((view.getMeasuredHeight() - i7) / 2) + ((-view.getMeasuredHeight()) - i14)) - i6);
                    a54Var.h.requestDisallowInterceptTouchEvent(true);
                    n34Var.i1(true);
                    n34Var.H1(view);
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void p(int i) {
        a54 a54Var = this.b;
        et3 et3Var = a54Var.k2;
        if (Build.VERSION.SDK_INT >= 31 && et3Var != null) {
            if (o2e.a(i, 4)) {
                et3Var.h(a54Var.n2.e());
            }
            et3Var.e(a54Var.l2, a54Var.getWidth(), a54Var.getHeight());
        }
    }

    @Override
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        this.b.S();
    }

    @Override
    public final void D(float f, int i) {
    }
}
