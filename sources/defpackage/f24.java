package defpackage;

import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;
public final class f24 implements f45, qf9, p3a, nb4 {
    public final byte a;
    public final m54 b;

    public f24(m54 m54Var, byte b) {
        this.a = b;
        this.b = m54Var;
    }

    @Override
    public final void a(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        z44 z44Var;
        byte b = this.a;
        m54 m54Var = this.b;
        switch (b) {
            case 2:
                s44 s44Var = m54Var.j0;
                int i7 = m54Var.d1;
                r44 r44Var = m54Var.o0;
                u44 u44Var = m54Var.l0;
                if (i != m54Var.t0 || !r44Var.y.isEmpty()) {
                    m54Var.i0.H0();
                    m54Var.q0.k(i, 0);
                    if (i != m54Var.s0 && i != m54Var.t0) {
                        ArrayList arrayList = ij7.s1(i7).A3;
                        m54Var.k0.H((String) arrayList.get(i - m54Var.u0));
                        int i8 = i - m54Var.u0;
                        if (i8 > 0) {
                            u44Var.a((String) arrayList.get(i8 - 1), true);
                        }
                        if (i - m54Var.u0 < arrayList.size() - 1) {
                            u44Var.a((String) arrayList.get((i - m54Var.u0) + 1), true);
                        }
                    } else {
                        m54Var.p0.d.setText("");
                        if (i == m54Var.t0 && (i3 = r44Var.J) >= 1) {
                            s44Var.g1(i3, -bm.M(4.0f));
                        } else {
                            n44 n44Var = m54Var.u1;
                            if (n44Var != null && n44Var.A()) {
                                i2 = 0;
                            } else {
                                i2 = 1;
                            }
                            s44Var.g1(i2, 0);
                        }
                        if (i == m54Var.t0) {
                            ArrayList arrayList2 = ij7.s1(i7).A3;
                            if (!arrayList2.isEmpty()) {
                                u44Var.a((String) arrayList2.get(0), true);
                            }
                        }
                    }
                    m54Var.D(2);
                    return;
                }
                return;
            default:
                y24 y24Var = m54Var.H0;
                ArrayList arrayList3 = m54Var.e1;
                z24 z24Var = m54Var.C0;
                e54 e54Var = m54Var.z0;
                u24 u24Var = m54Var.E0;
                if (!m54Var.T0) {
                    if (i == m54Var.I1) {
                        m54Var.u1.g(new dgc(m54Var.getContext(), new h34(m54Var), m54Var.y1, m54Var.z1, m54Var.A1, null, m54Var.a2));
                        return;
                    }
                    if (y24Var != null && (z44Var = y24Var.r) != null && z44Var.getSelectedCategory() != null) {
                        y24Var.b(null, false);
                        z44Var.P1(null);
                    }
                    if (i == m54Var.G1) {
                        u24Var.H0();
                        m54Var.G(e54Var.E("recent"), 0);
                        m54Var.D(0);
                        int i9 = m54Var.G1;
                        if (i9 > 0) {
                            i6 = i9;
                        } else {
                            i6 = m54Var.F1;
                        }
                        z24Var.k(i9, i6);
                        return;
                    } else if (i == m54Var.H1) {
                        u24Var.H0();
                        m54Var.G(e54Var.E("fav"), 0);
                        m54Var.D(0);
                        int i10 = m54Var.H1;
                        if (i10 > 0) {
                            i5 = i10;
                        } else {
                            i5 = m54Var.F1;
                        }
                        z24Var.k(i10, i5);
                        return;
                    } else if (i == m54Var.J1) {
                        u24Var.H0();
                        m54Var.G(e54Var.E("premium"), 0);
                        m54Var.D(0);
                        int i11 = m54Var.J1;
                        if (i11 > 0) {
                            i4 = i11;
                        } else {
                            i4 = m54Var.F1;
                        }
                        z24Var.k(i11, i4);
                        return;
                    } else {
                        int i12 = i - m54Var.F1;
                        if (i12 < arrayList3.size()) {
                            if (i12 >= arrayList3.size()) {
                                i12 = arrayList3.size() - 1;
                            }
                            m54Var.J0 = false;
                            u24Var.H0();
                            m54Var.G(e54Var.E(arrayList3.get(i12)), 0);
                            m54Var.D(0);
                            m54Var.m(0);
                            int i13 = m54Var.H1;
                            if (i13 <= 0 && (i13 = m54Var.G1) <= 0) {
                                i13 = m54Var.F1;
                            }
                            z24Var.k(i, i13);
                            m54Var.Y1 = false;
                            m54Var.Z();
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
        m54 m54Var = this.b;
        int i7 = m54Var.D1;
        int[] iArr = m54Var.E1;
        z34 z34Var = m54Var.Q;
        a04 a04Var = m54Var.C1;
        if (view instanceof v44) {
            v44 v44Var = (v44) view;
            bh9 bh9Var = null;
            if (v44Var.c) {
                View H = z34Var.H(view);
                if (H != null) {
                    bh9Var = z34Var.V(H);
                }
                if (bh9Var != null && bh9Var.b() <= m54Var.getRecentEmoji().size()) {
                    m54Var.u1.n();
                }
                z34Var.H1(view);
                return true;
            } else if (v44Var.getSpan() == null && (str = (String) v44Var.getTag()) != null) {
                String replace = str.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                if (!v44Var.c) {
                    str2 = (String) oy3.j.get(replace);
                } else {
                    str2 = null;
                }
                if (zt2.a(replace, null, null) != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z || i04.k.contains(replace)) {
                    m54Var.S1 = v44Var;
                    m54Var.V1 = m54Var.T1;
                    m54Var.W1 = m54Var.U1;
                    if (z) {
                        replace = m54.c(replace, str2);
                    } else {
                        int indexOf = zt2.a.indexOf(str2) + 1;
                        zz3 zz3Var = a04Var.c;
                        int[] iArr2 = zz3Var.n;
                        if (iArr2[0] != indexOf) {
                            iArr2[0] = indexOf;
                            zz3Var.invalidate();
                        }
                    }
                    a04Var.getClass();
                    zz3 zz3Var2 = a04Var.c;
                    int i8 = a04Var.e;
                    if (zt2.a(replace, null, null) != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    a04Var.d = z2;
                    int i9 = 3;
                    Drawable[] drawableArr = zz3Var2.b;
                    int[] iArr3 = zz3Var2.n;
                    zz3Var2.f = z2;
                    zz3Var2.e = replace;
                    int i10 = 5;
                    if (z2) {
                        drawableArr[0] = zt2.a(replace, -1, -1);
                        drawableArr[1] = zt2.a(zz3Var2.e, 0, -2);
                        drawableArr[2] = zt2.a(zz3Var2.e, 1, -2);
                        drawableArr[3] = zt2.a(zz3Var2.e, 2, -2);
                        drawableArr[4] = zt2.a(zz3Var2.e, 3, -2);
                        drawableArr[5] = zt2.a(zz3Var2.e, 4, -2);
                        drawableArr[6] = zt2.a(zz3Var2.e, -2, 0);
                        drawableArr[7] = zt2.a(zz3Var2.e, -2, 1);
                        drawableArr[8] = zt2.a(zz3Var2.e, -2, 2);
                        drawableArr[9] = zt2.a(zz3Var2.e, -2, 3);
                        drawableArr[10] = zt2.a(zz3Var2.e, -2, 4);
                        Pair c = zt2.c(replace);
                        if (c != null) {
                            int intValue = ((Integer) c.first).intValue();
                            if (iArr3[0] != intValue) {
                                iArr3[0] = intValue;
                                zz3Var2.invalidate();
                            }
                            int intValue2 = ((Integer) c.second).intValue();
                            if (iArr3[1] != intValue2) {
                                iArr3[1] = intValue2;
                                zz3Var2.invalidate();
                            }
                            if (iArr3[0] == iArr3[1]) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            zz3Var2.H = z3;
                        }
                        zz3Var2.J = true;
                    } else {
                        for (int i11 = 0; i11 < 6; i11++) {
                            if (i11 != 0) {
                                str3 = m54.c(replace, (String) zt2.a.get(i11 - 1));
                            } else {
                                str3 = replace;
                            }
                            drawableArr[i11] = oy3.f(str3);
                        }
                    }
                    zz3Var2.invalidate();
                    int i12 = i8 * 6;
                    if (a04Var.d) {
                        i2 = 3;
                    } else {
                        i2 = 0;
                    }
                    a04Var.setWidth(bm.M(i2 + 30) + i12);
                    float f3 = 15.0f;
                    if (a04Var.d) {
                        f = 11.66f;
                    } else {
                        f = 15.0f;
                    }
                    int M = bm.M(f);
                    if (a04Var.d) {
                        i3 = 2;
                    } else {
                        i3 = 1;
                    }
                    a04Var.setHeight((i3 * i8) + M);
                    int i13 = i8 * 6;
                    if (!a04Var.d) {
                        i9 = 0;
                    }
                    int M2 = bm.M(i9 + 30) + i13;
                    if (a04Var.d) {
                        f3 = 11.66f;
                    }
                    int M3 = bm.M(f3);
                    if (a04Var.d) {
                        i4 = 2;
                    } else {
                        i4 = 1;
                    }
                    int i14 = (i4 * i8) + M3;
                    v44Var.getLocationOnScreen(iArr);
                    if (!a04Var.d) {
                        int i15 = zz3Var2.n[0];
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
                    if (v44Var.getTop() < 0) {
                        i6 = v44Var.getTop();
                    } else {
                        i6 = 0;
                    }
                    if (bm.R1()) {
                        f2 = 30.0f;
                    } else {
                        f2 = 22.0f;
                    }
                    zz3Var2.setArrowX((bm.M(f2) - i19) + ((int) bm.O(0.5f)));
                    a04Var.setFocusable(true);
                    a04Var.showAsDropDown(view, i19, (((view.getMeasuredHeight() - i7) / 2) + ((-view.getMeasuredHeight()) - i14)) - i6);
                    m54Var.h.requestDisallowInterceptTouchEvent(true);
                    z34Var.i1(true);
                    z34Var.H1(view);
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void q(int i) {
        m54 m54Var = this.b;
        qt3 qt3Var = m54Var.k2;
        if (Build.VERSION.SDK_INT >= 31 && qt3Var != null) {
            if (z3e.a(i, 4)) {
                qt3Var.h(m54Var.n2.e());
            }
            qt3Var.e(m54Var.l2, m54Var.getWidth(), m54Var.getHeight());
        }
    }

    @Override
    public final void w(int i, float f, float f2, ob4 ob4Var) {
        this.b.S();
    }

    @Override
    public final void F(float f, int i) {
    }
}
