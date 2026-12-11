package defpackage;

import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;
public final class s14 implements u35, oe9, j2a, za4 {
    public final byte a;
    public final y44 b;

    public s14(y44 y44Var, byte b) {
        this.a = b;
        this.b = y44Var;
    }

    @Override
    public final void a(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        l44 l44Var;
        byte b = this.a;
        y44 y44Var = this.b;
        switch (b) {
            case 2:
                e44 e44Var = y44Var.j0;
                int i7 = y44Var.d1;
                d44 d44Var = y44Var.o0;
                g44 g44Var = y44Var.l0;
                if (i != y44Var.t0 || !d44Var.y.isEmpty()) {
                    y44Var.i0.G0();
                    y44Var.q0.k(i, 0);
                    if (i != y44Var.s0 && i != y44Var.t0) {
                        ArrayList arrayList = li7.s1(i7).A3;
                        y44Var.k0.H((String) arrayList.get(i - y44Var.u0));
                        int i8 = i - y44Var.u0;
                        if (i8 > 0) {
                            g44Var.a((String) arrayList.get(i8 - 1), true);
                        }
                        if (i - y44Var.u0 < arrayList.size() - 1) {
                            g44Var.a((String) arrayList.get((i - y44Var.u0) + 1), true);
                        }
                    } else {
                        y44Var.p0.d.setText("");
                        if (i == y44Var.t0 && (i3 = d44Var.J) >= 1) {
                            e44Var.g1(i3, -am.M(4.0f));
                        } else {
                            z34 z34Var = y44Var.u1;
                            if (z34Var != null && z34Var.A()) {
                                i2 = 0;
                            } else {
                                i2 = 1;
                            }
                            e44Var.g1(i2, 0);
                        }
                        if (i == y44Var.t0) {
                            ArrayList arrayList2 = li7.s1(i7).A3;
                            if (!arrayList2.isEmpty()) {
                                g44Var.a((String) arrayList2.get(0), true);
                            }
                        }
                    }
                    y44Var.D(2);
                    return;
                }
                return;
            default:
                k24 k24Var = y44Var.H0;
                ArrayList arrayList3 = y44Var.e1;
                l24 l24Var = y44Var.C0;
                q44 q44Var = y44Var.z0;
                h24 h24Var = y44Var.E0;
                if (!y44Var.T0) {
                    if (i == y44Var.I1) {
                        y44Var.u1.g(new kec(y44Var.getContext(), new t24(y44Var), y44Var.y1, y44Var.z1, y44Var.A1, null, y44Var.a2));
                        return;
                    }
                    if (k24Var != null && (l44Var = k24Var.r) != null && l44Var.getSelectedCategory() != null) {
                        k24Var.b(null, false);
                        l44Var.P1(null);
                    }
                    if (i == y44Var.G1) {
                        h24Var.G0();
                        y44Var.F(q44Var.E("recent"), 0);
                        y44Var.D(0);
                        int i9 = y44Var.G1;
                        if (i9 > 0) {
                            i6 = i9;
                        } else {
                            i6 = y44Var.F1;
                        }
                        l24Var.k(i9, i6);
                        return;
                    } else if (i == y44Var.H1) {
                        h24Var.G0();
                        y44Var.F(q44Var.E("fav"), 0);
                        y44Var.D(0);
                        int i10 = y44Var.H1;
                        if (i10 > 0) {
                            i5 = i10;
                        } else {
                            i5 = y44Var.F1;
                        }
                        l24Var.k(i10, i5);
                        return;
                    } else if (i == y44Var.J1) {
                        h24Var.G0();
                        y44Var.F(q44Var.E("premium"), 0);
                        y44Var.D(0);
                        int i11 = y44Var.J1;
                        if (i11 > 0) {
                            i4 = i11;
                        } else {
                            i4 = y44Var.F1;
                        }
                        l24Var.k(i11, i4);
                        return;
                    } else {
                        int i12 = i - y44Var.F1;
                        if (i12 < arrayList3.size()) {
                            if (i12 >= arrayList3.size()) {
                                i12 = arrayList3.size() - 1;
                            }
                            y44Var.J0 = false;
                            h24Var.G0();
                            y44Var.F(q44Var.E(arrayList3.get(i12)), 0);
                            y44Var.D(0);
                            y44Var.m(0);
                            int i13 = y44Var.H1;
                            if (i13 <= 0 && (i13 = y44Var.G1) <= 0) {
                                i13 = y44Var.F1;
                            }
                            l24Var.k(i, i13);
                            y44Var.Y1 = false;
                            y44Var.Z();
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
        y44 y44Var = this.b;
        int i7 = y44Var.D1;
        int[] iArr = y44Var.E1;
        l34 l34Var = y44Var.Q;
        mz3 mz3Var = y44Var.C1;
        if (view instanceof h44) {
            h44 h44Var = (h44) view;
            zf9 zf9Var = null;
            if (h44Var.c) {
                View G = l34Var.G(view);
                if (G != null) {
                    zf9Var = l34Var.U(G);
                }
                if (zf9Var != null && zf9Var.b() <= y44Var.getRecentEmoji().size()) {
                    y44Var.u1.n();
                }
                l34Var.H1(view);
                return true;
            } else if (h44Var.getSpan() == null && (str = (String) h44Var.getTag()) != null) {
                String replace = str.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                if (!h44Var.c) {
                    str2 = (String) ay3.j.get(replace);
                } else {
                    str2 = null;
                }
                if (nt2.a(replace, null, null) != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z || uz3.k.contains(replace)) {
                    y44Var.S1 = h44Var;
                    y44Var.V1 = y44Var.T1;
                    y44Var.W1 = y44Var.U1;
                    if (z) {
                        replace = y44.a(replace, str2);
                    } else {
                        int indexOf = nt2.a.indexOf(str2) + 1;
                        lz3 lz3Var = mz3Var.c;
                        int[] iArr2 = lz3Var.n;
                        if (iArr2[0] != indexOf) {
                            iArr2[0] = indexOf;
                            lz3Var.invalidate();
                        }
                    }
                    mz3Var.getClass();
                    lz3 lz3Var2 = mz3Var.c;
                    int i8 = mz3Var.e;
                    if (nt2.a(replace, null, null) != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    mz3Var.d = z2;
                    int i9 = 3;
                    Drawable[] drawableArr = lz3Var2.b;
                    int[] iArr3 = lz3Var2.n;
                    lz3Var2.f = z2;
                    lz3Var2.e = replace;
                    int i10 = 5;
                    if (z2) {
                        drawableArr[0] = nt2.a(replace, -1, -1);
                        drawableArr[1] = nt2.a(lz3Var2.e, 0, -2);
                        drawableArr[2] = nt2.a(lz3Var2.e, 1, -2);
                        drawableArr[3] = nt2.a(lz3Var2.e, 2, -2);
                        drawableArr[4] = nt2.a(lz3Var2.e, 3, -2);
                        drawableArr[5] = nt2.a(lz3Var2.e, 4, -2);
                        drawableArr[6] = nt2.a(lz3Var2.e, -2, 0);
                        drawableArr[7] = nt2.a(lz3Var2.e, -2, 1);
                        drawableArr[8] = nt2.a(lz3Var2.e, -2, 2);
                        drawableArr[9] = nt2.a(lz3Var2.e, -2, 3);
                        drawableArr[10] = nt2.a(lz3Var2.e, -2, 4);
                        Pair c = nt2.c(replace);
                        if (c != null) {
                            int intValue = ((Integer) c.first).intValue();
                            if (iArr3[0] != intValue) {
                                iArr3[0] = intValue;
                                lz3Var2.invalidate();
                            }
                            int intValue2 = ((Integer) c.second).intValue();
                            if (iArr3[1] != intValue2) {
                                iArr3[1] = intValue2;
                                lz3Var2.invalidate();
                            }
                            if (iArr3[0] == iArr3[1]) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            lz3Var2.H = z3;
                        }
                        lz3Var2.J = true;
                    } else {
                        for (int i11 = 0; i11 < 6; i11++) {
                            if (i11 != 0) {
                                str3 = y44.a(replace, (String) nt2.a.get(i11 - 1));
                            } else {
                                str3 = replace;
                            }
                            drawableArr[i11] = ay3.f(str3);
                        }
                    }
                    lz3Var2.invalidate();
                    int i12 = i8 * 6;
                    if (mz3Var.d) {
                        i2 = 3;
                    } else {
                        i2 = 0;
                    }
                    mz3Var.setWidth(am.M(i2 + 30) + i12);
                    float f3 = 15.0f;
                    if (mz3Var.d) {
                        f = 11.66f;
                    } else {
                        f = 15.0f;
                    }
                    int M = am.M(f);
                    if (mz3Var.d) {
                        i3 = 2;
                    } else {
                        i3 = 1;
                    }
                    mz3Var.setHeight((i3 * i8) + M);
                    int i13 = i8 * 6;
                    if (!mz3Var.d) {
                        i9 = 0;
                    }
                    int M2 = am.M(i9 + 30) + i13;
                    if (mz3Var.d) {
                        f3 = 11.66f;
                    }
                    int M3 = am.M(f3);
                    if (mz3Var.d) {
                        i4 = 2;
                    } else {
                        i4 = 1;
                    }
                    int i14 = (i4 * i8) + M3;
                    h44Var.getLocationOnScreen(iArr);
                    if (!mz3Var.d) {
                        int i15 = lz3Var2.n[0];
                        int i16 = i15 * i7;
                        int i17 = i15 << 2;
                        if (!am.R1()) {
                            i10 = 1;
                        }
                        i5 = am.M(i17 - i10) + i16;
                    } else {
                        i5 = 0;
                    }
                    if (iArr[0] - i5 < am.M(5.0f)) {
                        i5 = j10.A(5.0f, iArr[0] - i5, i5);
                    } else {
                        int i18 = (iArr[0] - i5) + M2;
                        Point point = am.q;
                        if (i18 > point.x - am.M(5.0f)) {
                            i5 += ((iArr[0] - i5) + M2) - (point.x - am.M(5.0f));
                        }
                    }
                    int i19 = -i5;
                    if (h44Var.getTop() < 0) {
                        i6 = h44Var.getTop();
                    } else {
                        i6 = 0;
                    }
                    if (am.R1()) {
                        f2 = 30.0f;
                    } else {
                        f2 = 22.0f;
                    }
                    lz3Var2.setArrowX((am.M(f2) - i19) + ((int) am.O(0.5f)));
                    mz3Var.setFocusable(true);
                    mz3Var.showAsDropDown(view, i19, (((view.getMeasuredHeight() - i7) / 2) + ((-view.getMeasuredHeight()) - i14)) - i6);
                    y44Var.h.requestDisallowInterceptTouchEvent(true);
                    l34Var.i1(true);
                    l34Var.H1(view);
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void o(int i) {
        y44 y44Var = this.b;
        ct3 ct3Var = y44Var.k2;
        if (Build.VERSION.SDK_INT >= 31 && ct3Var != null) {
            if (h2e.a(i, 4)) {
                ct3Var.h(y44Var.n2.e());
            }
            ct3Var.e(y44Var.l2, y44Var.getWidth(), y44Var.getHeight());
        }
    }

    @Override
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        this.b.S();
    }

    @Override
    public final void I(float f, int i) {
    }
}
