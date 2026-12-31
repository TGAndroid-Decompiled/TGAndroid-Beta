package defpackage;

import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;
public final class g14 implements ka4, hb9, wy9, f35 {
    public final byte a;
    public final w34 b;

    public g14(w34 w34Var, byte b) {
        this.a = b;
        this.b = w34Var;
    }

    @Override
    public final void Q(int i, float f, float f2, la4 la4Var) {
        this.b.R();
    }

    @Override
    public final void a(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        l34 l34Var;
        byte b = this.a;
        w34 w34Var = this.b;
        switch (b) {
            case 2:
                f34 f34Var = w34Var.m0;
                int i7 = w34Var.g1;
                e34 e34Var = w34Var.r0;
                oj3 oj3Var = w34Var.o0;
                if (i != w34Var.w0 || !e34Var.y.isEmpty()) {
                    w34Var.l0.I0();
                    w34Var.t0.k(i, 0);
                    if (i != w34Var.v0 && i != w34Var.w0) {
                        ArrayList arrayList = gg7.w1(i7).D3;
                        w34Var.n0.H((String) arrayList.get(i - w34Var.x0));
                        int i8 = i - w34Var.x0;
                        if (i8 > 0) {
                            oj3Var.s((String) arrayList.get(i8 - 1), true);
                        }
                        if (i - w34Var.x0 < arrayList.size() - 1) {
                            oj3Var.s((String) arrayList.get((i - w34Var.x0) + 1), true);
                        }
                    } else {
                        w34Var.s0.d.setText("");
                        if (i == w34Var.w0 && (i3 = e34Var.M) >= 1) {
                            f34Var.g1(i3, -pm.M(4.0f));
                        } else {
                            a34 a34Var = w34Var.x1;
                            if (a34Var != null && a34Var.A()) {
                                i2 = 0;
                            } else {
                                i2 = 1;
                            }
                            f34Var.g1(i2, 0);
                        }
                        if (i == w34Var.w0) {
                            ArrayList arrayList2 = gg7.w1(i7).D3;
                            if (!arrayList2.isEmpty()) {
                                oj3Var.s((String) arrayList2.get(0), true);
                            }
                        }
                    }
                    w34Var.C(2);
                    return;
                }
                return;
            default:
                o14 o14Var = w34Var.K0;
                ArrayList arrayList3 = w34Var.h1;
                v14 v14Var = w34Var.F0;
                p34 p34Var = w34Var.C0;
                q14 q14Var = w34Var.H0;
                if (!w34Var.W0) {
                    if (i == w34Var.L1) {
                        w34Var.x1.f(new edf(w34Var.getContext(), new b24(w34Var), w34Var.B1, w34Var.C1, w34Var.D1, null, w34Var.d2));
                        return;
                    }
                    if (o14Var != null && (l34Var = o14Var.r) != null && l34Var.getSelectedCategory() != null) {
                        o14Var.b(null, false);
                        l34Var.R1(null);
                    }
                    if (i == w34Var.J1) {
                        q14Var.I0();
                        w34Var.E(p34Var.E("recent"), 0);
                        w34Var.C(0);
                        int i9 = w34Var.J1;
                        if (i9 > 0) {
                            i6 = i9;
                        } else {
                            i6 = w34Var.I1;
                        }
                        v14Var.k(i9, i6);
                        return;
                    } else if (i == w34Var.K1) {
                        q14Var.I0();
                        w34Var.E(p34Var.E("fav"), 0);
                        w34Var.C(0);
                        int i10 = w34Var.K1;
                        if (i10 > 0) {
                            i5 = i10;
                        } else {
                            i5 = w34Var.I1;
                        }
                        v14Var.k(i10, i5);
                        return;
                    } else if (i == w34Var.M1) {
                        q14Var.I0();
                        w34Var.E(p34Var.E("premium"), 0);
                        w34Var.C(0);
                        int i11 = w34Var.M1;
                        if (i11 > 0) {
                            i4 = i11;
                        } else {
                            i4 = w34Var.I1;
                        }
                        v14Var.k(i11, i4);
                        return;
                    } else {
                        int i12 = i - w34Var.I1;
                        if (i12 < arrayList3.size()) {
                            if (i12 >= arrayList3.size()) {
                                i12 = arrayList3.size() - 1;
                            }
                            w34Var.M0 = false;
                            q14Var.I0();
                            w34Var.E(p34Var.E(arrayList3.get(i12)), 0);
                            w34Var.C(0);
                            w34Var.m(0);
                            int i13 = w34Var.K1;
                            if (i13 <= 0 && (i13 = w34Var.J1) <= 0) {
                                i13 = w34Var.I1;
                            }
                            v14Var.k(i, i13);
                            w34Var.b2 = false;
                            w34Var.Y();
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
        w34 w34Var = this.b;
        int i7 = w34Var.G1;
        int[] iArr = w34Var.H1;
        n24 n24Var = w34Var.T;
        hz3 hz3Var = w34Var.F1;
        if (view instanceof h34) {
            h34 h34Var = (h34) view;
            rc9 rc9Var = null;
            if (h34Var.b) {
                View I = n24Var.I(view);
                if (I != null) {
                    rc9Var = n24Var.W(I);
                }
                if (rc9Var != null && rc9Var.b() <= w34Var.getRecentEmoji().size()) {
                    w34Var.x1.m();
                }
                n24Var.J1(view);
                return true;
            } else if (h34Var.getSpan() == null && (str = (String) h34Var.getTag()) != null) {
                String replace = str.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                if (!h34Var.b) {
                    str2 = (String) wx3.j.get(replace);
                } else {
                    str2 = null;
                }
                if (wr2.a(replace, null, null) != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z || pz3.k.contains(replace)) {
                    w34Var.V1 = h34Var;
                    w34Var.Y1 = w34Var.W1;
                    w34Var.Z1 = w34Var.X1;
                    if (z) {
                        replace = w34.a(replace, str2);
                    } else {
                        int indexOf = wr2.a.indexOf(str2) + 1;
                        gz3 gz3Var = hz3Var.c;
                        int[] iArr2 = gz3Var.n;
                        if (iArr2[0] != indexOf) {
                            iArr2[0] = indexOf;
                            gz3Var.invalidate();
                        }
                    }
                    hz3Var.getClass();
                    gz3 gz3Var2 = hz3Var.c;
                    int i8 = hz3Var.e;
                    if (wr2.a(replace, null, null) != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    hz3Var.d = z2;
                    int i9 = 3;
                    Drawable[] drawableArr = gz3Var2.b;
                    int[] iArr3 = gz3Var2.n;
                    gz3Var2.f = z2;
                    gz3Var2.e = replace;
                    int i10 = 5;
                    if (z2) {
                        drawableArr[0] = wr2.a(replace, -1, -1);
                        drawableArr[1] = wr2.a(gz3Var2.e, 0, -2);
                        drawableArr[2] = wr2.a(gz3Var2.e, 1, -2);
                        drawableArr[3] = wr2.a(gz3Var2.e, 2, -2);
                        drawableArr[4] = wr2.a(gz3Var2.e, 3, -2);
                        drawableArr[5] = wr2.a(gz3Var2.e, 4, -2);
                        drawableArr[6] = wr2.a(gz3Var2.e, -2, 0);
                        drawableArr[7] = wr2.a(gz3Var2.e, -2, 1);
                        drawableArr[8] = wr2.a(gz3Var2.e, -2, 2);
                        drawableArr[9] = wr2.a(gz3Var2.e, -2, 3);
                        drawableArr[10] = wr2.a(gz3Var2.e, -2, 4);
                        Pair c = wr2.c(replace);
                        if (c != null) {
                            int intValue = ((Integer) c.first).intValue();
                            if (iArr3[0] != intValue) {
                                iArr3[0] = intValue;
                                gz3Var2.invalidate();
                            }
                            int intValue2 = ((Integer) c.second).intValue();
                            if (iArr3[1] != intValue2) {
                                iArr3[1] = intValue2;
                                gz3Var2.invalidate();
                            }
                            if (iArr3[0] == iArr3[1]) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            gz3Var2.K = z3;
                        }
                        gz3Var2.M = true;
                    } else {
                        for (int i11 = 0; i11 < 6; i11++) {
                            if (i11 != 0) {
                                str3 = w34.a(replace, (String) wr2.a.get(i11 - 1));
                            } else {
                                str3 = replace;
                            }
                            drawableArr[i11] = wx3.f(str3);
                        }
                    }
                    gz3Var2.invalidate();
                    int i12 = i8 * 6;
                    if (hz3Var.d) {
                        i2 = 3;
                    } else {
                        i2 = 0;
                    }
                    hz3Var.setWidth(pm.M(i2 + 30) + i12);
                    float f3 = 15.0f;
                    if (hz3Var.d) {
                        f = 11.66f;
                    } else {
                        f = 15.0f;
                    }
                    int M = pm.M(f);
                    if (hz3Var.d) {
                        i3 = 2;
                    } else {
                        i3 = 1;
                    }
                    hz3Var.setHeight((i3 * i8) + M);
                    int i13 = i8 * 6;
                    if (!hz3Var.d) {
                        i9 = 0;
                    }
                    int M2 = pm.M(i9 + 30) + i13;
                    if (hz3Var.d) {
                        f3 = 11.66f;
                    }
                    int M3 = pm.M(f3);
                    if (hz3Var.d) {
                        i4 = 2;
                    } else {
                        i4 = 1;
                    }
                    int i14 = (i4 * i8) + M3;
                    h34Var.getLocationOnScreen(iArr);
                    if (!hz3Var.d) {
                        int i15 = gz3Var2.n[0];
                        int i16 = i15 * i7;
                        int i17 = i15 << 2;
                        if (!pm.S1()) {
                            i10 = 1;
                        }
                        i5 = pm.M(i17 - i10) + i16;
                    } else {
                        i5 = 0;
                    }
                    if (iArr[0] - i5 < pm.M(5.0f)) {
                        i5 = vp1.h(5.0f, iArr[0] - i5, i5);
                    } else {
                        int i18 = (iArr[0] - i5) + M2;
                        Point point = pm.q;
                        if (i18 > point.x - pm.M(5.0f)) {
                            i5 += ((iArr[0] - i5) + M2) - (point.x - pm.M(5.0f));
                        }
                    }
                    int i19 = -i5;
                    if (h34Var.getTop() < 0) {
                        i6 = h34Var.getTop();
                    } else {
                        i6 = 0;
                    }
                    if (pm.S1()) {
                        f2 = 30.0f;
                    } else {
                        f2 = 22.0f;
                    }
                    gz3Var2.setArrowX((pm.M(f2) - i19) + ((int) pm.O(0.5f)));
                    hz3Var.setFocusable(true);
                    hz3Var.showAsDropDown(view, i19, (((view.getMeasuredHeight() - i7) / 2) + ((-view.getMeasuredHeight()) - i14)) - i6);
                    w34Var.h.requestDisallowInterceptTouchEvent(true);
                    n24Var.j1(true);
                    n24Var.J1(view);
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void r(int i) {
        w34 w34Var = this.b;
        ts3 ts3Var = w34Var.m2;
        if (Build.VERSION.SDK_INT >= 31 && ts3Var != null) {
            if (o3h.a(i, 4)) {
                ts3Var.h(w34Var.p2.e());
            }
            ts3Var.e(w34Var.n2, w34Var.getWidth(), w34Var.getHeight());
        }
    }

    @Override
    public final void G0(float f, int i) {
    }
}
