package defpackage;

import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;
public final class a34 implements lc4, sg9, u4a, z55 {
    public final byte a;
    public final u54 b;

    public a34(u54 u54Var, byte b) {
        this.a = b;
        this.b = u54Var;
    }

    @Override
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        this.b.R();
    }

    @Override
    public final void a(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        i54 i54Var;
        byte b = this.a;
        u54 u54Var = this.b;
        switch (b) {
            case 2:
                b54 b54Var = u54Var.m0;
                int i7 = u54Var.g1;
                a54 a54Var = u54Var.r0;
                d54 d54Var = u54Var.o0;
                if (i != u54Var.w0 || !a54Var.y.isEmpty()) {
                    u54Var.l0.I0();
                    u54Var.t0.k(i, 0);
                    if (i != u54Var.v0 && i != u54Var.w0) {
                        ArrayList arrayList = mk7.w1(i7).D3;
                        u54Var.n0.H((String) arrayList.get(i - u54Var.x0));
                        int i8 = i - u54Var.x0;
                        if (i8 > 0) {
                            d54Var.a((String) arrayList.get(i8 - 1), true);
                        }
                        if (i - u54Var.x0 < arrayList.size() - 1) {
                            d54Var.a((String) arrayList.get((i - u54Var.x0) + 1), true);
                        }
                    } else {
                        u54Var.s0.d.setText("");
                        if (i == u54Var.w0 && (i3 = a54Var.M) >= 1) {
                            b54Var.g1(i3, -nm.M(4.0f));
                        } else {
                            w44 w44Var = u54Var.x1;
                            if (w44Var != null && w44Var.A()) {
                                i2 = 0;
                            } else {
                                i2 = 1;
                            }
                            b54Var.g1(i2, 0);
                        }
                        if (i == u54Var.w0) {
                            ArrayList arrayList2 = mk7.w1(i7).D3;
                            if (!arrayList2.isEmpty()) {
                                d54Var.a((String) arrayList2.get(0), true);
                            }
                        }
                    }
                    u54Var.C(2);
                    return;
                }
                return;
            default:
                i34 i34Var = u54Var.K0;
                ArrayList arrayList3 = u54Var.h1;
                p34 p34Var = u54Var.F0;
                m54 m54Var = u54Var.C0;
                k34 k34Var = u54Var.H0;
                if (!u54Var.W0) {
                    if (i == u54Var.L1) {
                        u54Var.x1.f(new y4f(u54Var.getContext(), new v34(u54Var), u54Var.B1, u54Var.C1, u54Var.D1, null, u54Var.d2));
                        return;
                    }
                    if (i34Var != null && (i54Var = i34Var.r) != null && i54Var.getSelectedCategory() != null) {
                        i34Var.b(null, false);
                        i54Var.R1(null);
                    }
                    if (i == u54Var.J1) {
                        k34Var.I0();
                        u54Var.E(m54Var.E("recent"), 0);
                        u54Var.C(0);
                        int i9 = u54Var.J1;
                        if (i9 > 0) {
                            i6 = i9;
                        } else {
                            i6 = u54Var.I1;
                        }
                        p34Var.k(i9, i6);
                        return;
                    } else if (i == u54Var.K1) {
                        k34Var.I0();
                        u54Var.E(m54Var.E("fav"), 0);
                        u54Var.C(0);
                        int i10 = u54Var.K1;
                        if (i10 > 0) {
                            i5 = i10;
                        } else {
                            i5 = u54Var.I1;
                        }
                        p34Var.k(i10, i5);
                        return;
                    } else if (i == u54Var.M1) {
                        k34Var.I0();
                        u54Var.E(m54Var.E("premium"), 0);
                        u54Var.C(0);
                        int i11 = u54Var.M1;
                        if (i11 > 0) {
                            i4 = i11;
                        } else {
                            i4 = u54Var.I1;
                        }
                        p34Var.k(i11, i4);
                        return;
                    } else {
                        int i12 = i - u54Var.I1;
                        if (i12 < arrayList3.size()) {
                            if (i12 >= arrayList3.size()) {
                                i12 = arrayList3.size() - 1;
                            }
                            u54Var.M0 = false;
                            k34Var.I0();
                            u54Var.E(m54Var.E(arrayList3.get(i12)), 0);
                            u54Var.C(0);
                            u54Var.m(0);
                            int i13 = u54Var.K1;
                            if (i13 <= 0 && (i13 = u54Var.J1) <= 0) {
                                i13 = u54Var.I1;
                            }
                            p34Var.k(i, i13);
                            u54Var.b2 = false;
                            u54Var.Z();
                            return;
                        }
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final boolean f(int i, View view) {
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
        u54 u54Var = this.b;
        int i7 = u54Var.G1;
        int[] iArr = u54Var.H1;
        i44 i44Var = u54Var.T;
        y04 y04Var = u54Var.F1;
        if (view instanceof e54) {
            e54 e54Var = (e54) view;
            ci9 ci9Var = null;
            if (e54Var.b) {
                View I = i44Var.I(view);
                if (I != null) {
                    ci9Var = i44Var.W(I);
                }
                if (ci9Var != null && ci9Var.b() <= u54Var.getRecentEmoji().size()) {
                    u54Var.x1.n();
                }
                i44Var.J1(view);
                return true;
            } else if (e54Var.getSpan() == null && (str = (String) e54Var.getTag()) != null) {
                String replace = str.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                if (!e54Var.b) {
                    str2 = (String) oz3.j.get(replace);
                } else {
                    str2 = null;
                }
                if (mt2.a(replace, null, null) != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z || g14.k.contains(replace)) {
                    u54Var.V1 = e54Var;
                    u54Var.Y1 = u54Var.W1;
                    u54Var.Z1 = u54Var.X1;
                    if (z) {
                        replace = u54.b(replace, str2);
                    } else {
                        int indexOf = mt2.a.indexOf(str2) + 1;
                        x04 x04Var = y04Var.c;
                        int[] iArr2 = x04Var.n;
                        if (iArr2[0] != indexOf) {
                            iArr2[0] = indexOf;
                            x04Var.invalidate();
                        }
                    }
                    y04Var.getClass();
                    x04 x04Var2 = y04Var.c;
                    int i8 = y04Var.e;
                    if (mt2.a(replace, null, null) != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    y04Var.d = z2;
                    int i9 = 3;
                    Drawable[] drawableArr = x04Var2.b;
                    int[] iArr3 = x04Var2.n;
                    x04Var2.f = z2;
                    x04Var2.e = replace;
                    int i10 = 5;
                    if (z2) {
                        drawableArr[0] = mt2.a(replace, -1, -1);
                        drawableArr[1] = mt2.a(x04Var2.e, 0, -2);
                        drawableArr[2] = mt2.a(x04Var2.e, 1, -2);
                        drawableArr[3] = mt2.a(x04Var2.e, 2, -2);
                        drawableArr[4] = mt2.a(x04Var2.e, 3, -2);
                        drawableArr[5] = mt2.a(x04Var2.e, 4, -2);
                        drawableArr[6] = mt2.a(x04Var2.e, -2, 0);
                        drawableArr[7] = mt2.a(x04Var2.e, -2, 1);
                        drawableArr[8] = mt2.a(x04Var2.e, -2, 2);
                        drawableArr[9] = mt2.a(x04Var2.e, -2, 3);
                        drawableArr[10] = mt2.a(x04Var2.e, -2, 4);
                        Pair c = mt2.c(replace);
                        if (c != null) {
                            int intValue = ((Integer) c.first).intValue();
                            if (iArr3[0] != intValue) {
                                iArr3[0] = intValue;
                                x04Var2.invalidate();
                            }
                            int intValue2 = ((Integer) c.second).intValue();
                            if (iArr3[1] != intValue2) {
                                iArr3[1] = intValue2;
                                x04Var2.invalidate();
                            }
                            if (iArr3[0] == iArr3[1]) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            x04Var2.K = z3;
                        }
                        x04Var2.M = true;
                    } else {
                        for (int i11 = 0; i11 < 6; i11++) {
                            if (i11 != 0) {
                                str3 = u54.b(replace, (String) mt2.a.get(i11 - 1));
                            } else {
                                str3 = replace;
                            }
                            drawableArr[i11] = oz3.f(str3);
                        }
                    }
                    x04Var2.invalidate();
                    int i12 = i8 * 6;
                    if (y04Var.d) {
                        i2 = 3;
                    } else {
                        i2 = 0;
                    }
                    y04Var.setWidth(nm.M(i2 + 30) + i12);
                    float f3 = 15.0f;
                    if (y04Var.d) {
                        f = 11.66f;
                    } else {
                        f = 15.0f;
                    }
                    int M = nm.M(f);
                    if (y04Var.d) {
                        i3 = 2;
                    } else {
                        i3 = 1;
                    }
                    y04Var.setHeight((i3 * i8) + M);
                    int i13 = i8 * 6;
                    if (!y04Var.d) {
                        i9 = 0;
                    }
                    int M2 = nm.M(i9 + 30) + i13;
                    if (y04Var.d) {
                        f3 = 11.66f;
                    }
                    int M3 = nm.M(f3);
                    if (y04Var.d) {
                        i4 = 2;
                    } else {
                        i4 = 1;
                    }
                    int i14 = (i4 * i8) + M3;
                    e54Var.getLocationOnScreen(iArr);
                    if (!y04Var.d) {
                        int i15 = x04Var2.n[0];
                        int i16 = i15 * i7;
                        int i17 = i15 << 2;
                        if (!nm.S1()) {
                            i10 = 1;
                        }
                        i5 = nm.M(i17 - i10) + i16;
                    } else {
                        i5 = 0;
                    }
                    if (iArr[0] - i5 < nm.M(5.0f)) {
                        i5 = oq1.h(5.0f, iArr[0] - i5, i5);
                    } else {
                        int i18 = (iArr[0] - i5) + M2;
                        Point point = nm.q;
                        if (i18 > point.x - nm.M(5.0f)) {
                            i5 += ((iArr[0] - i5) + M2) - (point.x - nm.M(5.0f));
                        }
                    }
                    int i19 = -i5;
                    if (e54Var.getTop() < 0) {
                        i6 = e54Var.getTop();
                    } else {
                        i6 = 0;
                    }
                    if (nm.S1()) {
                        f2 = 30.0f;
                    } else {
                        f2 = 22.0f;
                    }
                    x04Var2.setArrowX((nm.M(f2) - i19) + ((int) nm.O(0.5f)));
                    y04Var.setFocusable(true);
                    y04Var.showAsDropDown(view, i19, (((view.getMeasuredHeight() - i7) / 2) + ((-view.getMeasuredHeight()) - i14)) - i6);
                    u54Var.h.requestDisallowInterceptTouchEvent(true);
                    i44Var.j1(true);
                    i44Var.J1(view);
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void l(int i) {
        u54 u54Var = this.b;
        ju3 ju3Var = u54Var.m2;
        if (Build.VERSION.SDK_INT >= 31 && ju3Var != null) {
            if (uvg.a(i, 4)) {
                ju3Var.h(u54Var.p2.e());
            }
            ju3Var.e(u54Var.n2, u54Var.getWidth(), u54Var.getHeight());
        }
    }

    @Override
    public final void V(float f, int i) {
    }
}
