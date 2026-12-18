package defpackage;

import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;
public final class d54 implements x85, rm9, lba, df4 {
    public final byte a;
    public final i84 b;

    public d54(i84 i84Var, byte b) {
        this.a = b;
        this.b = i84Var;
    }

    @Override
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        this.b.R();
    }

    @Override
    public final void a(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        v74 v74Var;
        byte b = this.a;
        i84 i84Var = this.b;
        switch (b) {
            case 2:
                o74 o74Var = i84Var.m0;
                int i7 = i84Var.g1;
                n74 n74Var = i84Var.r0;
                q74 q74Var = i84Var.o0;
                if (i != i84Var.w0 || !n74Var.y.isEmpty()) {
                    i84Var.l0.I0();
                    i84Var.t0.k(i, 0);
                    if (i != i84Var.v0 && i != i84Var.w0) {
                        ArrayList arrayList = ep7.s1(i7).D3;
                        i84Var.n0.H((String) arrayList.get(i - i84Var.x0));
                        int i8 = i - i84Var.x0;
                        if (i8 > 0) {
                            q74Var.a((String) arrayList.get(i8 - 1), true);
                        }
                        if (i - i84Var.x0 < arrayList.size() - 1) {
                            q74Var.a((String) arrayList.get((i - i84Var.x0) + 1), true);
                        }
                    } else {
                        i84Var.s0.d.setText("");
                        if (i == i84Var.w0 && (i3 = n74Var.M) >= 1) {
                            o74Var.g1(i3, -cm.M(4.0f));
                        } else {
                            j74 j74Var = i84Var.x1;
                            if (j74Var != null && j74Var.A()) {
                                i2 = 0;
                            } else {
                                i2 = 1;
                            }
                            o74Var.g1(i2, 0);
                        }
                        if (i == i84Var.w0) {
                            ArrayList arrayList2 = ep7.s1(i7).D3;
                            if (!arrayList2.isEmpty()) {
                                q74Var.a((String) arrayList2.get(0), true);
                            }
                        }
                    }
                    i84Var.C(2);
                    return;
                }
                return;
            default:
                v54 v54Var = i84Var.K0;
                ArrayList arrayList3 = i84Var.h1;
                w54 w54Var = i84Var.F0;
                a84 a84Var = i84Var.C0;
                s54 s54Var = i84Var.H0;
                if (!i84Var.W0) {
                    if (i == i84Var.L1) {
                        i84Var.x1.g(new epc(i84Var.getContext(), new e64(i84Var), i84Var.B1, i84Var.C1, i84Var.D1, null, i84Var.d2));
                        return;
                    }
                    if (v54Var != null && (v74Var = v54Var.r) != null && v74Var.getSelectedCategory() != null) {
                        v54Var.b(null, false);
                        v74Var.P1(null);
                    }
                    if (i == i84Var.J1) {
                        s54Var.I0();
                        i84Var.E(a84Var.E("recent"), 0);
                        i84Var.C(0);
                        int i9 = i84Var.J1;
                        if (i9 > 0) {
                            i6 = i9;
                        } else {
                            i6 = i84Var.I1;
                        }
                        w54Var.k(i9, i6);
                        return;
                    } else if (i == i84Var.K1) {
                        s54Var.I0();
                        i84Var.E(a84Var.E("fav"), 0);
                        i84Var.C(0);
                        int i10 = i84Var.K1;
                        if (i10 > 0) {
                            i5 = i10;
                        } else {
                            i5 = i84Var.I1;
                        }
                        w54Var.k(i10, i5);
                        return;
                    } else if (i == i84Var.M1) {
                        s54Var.I0();
                        i84Var.E(a84Var.E("premium"), 0);
                        i84Var.C(0);
                        int i11 = i84Var.M1;
                        if (i11 > 0) {
                            i4 = i11;
                        } else {
                            i4 = i84Var.I1;
                        }
                        w54Var.k(i11, i4);
                        return;
                    } else {
                        int i12 = i - i84Var.I1;
                        if (i12 < arrayList3.size()) {
                            if (i12 >= arrayList3.size()) {
                                i12 = arrayList3.size() - 1;
                            }
                            i84Var.M0 = false;
                            s54Var.I0();
                            i84Var.E(a84Var.E(arrayList3.get(i12)), 0);
                            i84Var.C(0);
                            i84Var.m(0);
                            int i13 = i84Var.K1;
                            if (i13 <= 0 && (i13 = i84Var.J1) <= 0) {
                                i13 = i84Var.I1;
                            }
                            w54Var.k(i, i13);
                            i84Var.b2 = false;
                            i84Var.Y();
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
        i84 i84Var = this.b;
        int i7 = i84Var.G1;
        int[] iArr = i84Var.H1;
        v64 v64Var = i84Var.T;
        x24 x24Var = i84Var.F1;
        if (view instanceof r74) {
            r74 r74Var = (r74) view;
            co9 co9Var = null;
            if (r74Var.b) {
                View I = v64Var.I(view);
                if (I != null) {
                    co9Var = v64Var.W(I);
                }
                if (co9Var != null && co9Var.b() <= i84Var.getRecentEmoji().size()) {
                    i84Var.x1.n();
                }
                v64Var.H1(view);
                return true;
            } else if (r74Var.getSpan() == null && (str = (String) r74Var.getTag()) != null) {
                String replace = str.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                if (!r74Var.b) {
                    str2 = (String) m14.j.get(replace);
                } else {
                    str2 = null;
                }
                if (fv2.a(replace, null, null) != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z || f34.k.contains(replace)) {
                    i84Var.V1 = r74Var;
                    i84Var.Y1 = i84Var.W1;
                    i84Var.Z1 = i84Var.X1;
                    if (z) {
                        replace = i84.c(replace, str2);
                    } else {
                        int indexOf = fv2.a.indexOf(str2) + 1;
                        w24 w24Var = x24Var.c;
                        int[] iArr2 = w24Var.n;
                        if (iArr2[0] != indexOf) {
                            iArr2[0] = indexOf;
                            w24Var.invalidate();
                        }
                    }
                    x24Var.getClass();
                    w24 w24Var2 = x24Var.c;
                    int i8 = x24Var.e;
                    if (fv2.a(replace, null, null) != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    x24Var.d = z2;
                    int i9 = 3;
                    Drawable[] drawableArr = w24Var2.b;
                    int[] iArr3 = w24Var2.n;
                    w24Var2.f = z2;
                    w24Var2.e = replace;
                    int i10 = 5;
                    if (z2) {
                        drawableArr[0] = fv2.a(replace, -1, -1);
                        drawableArr[1] = fv2.a(w24Var2.e, 0, -2);
                        drawableArr[2] = fv2.a(w24Var2.e, 1, -2);
                        drawableArr[3] = fv2.a(w24Var2.e, 2, -2);
                        drawableArr[4] = fv2.a(w24Var2.e, 3, -2);
                        drawableArr[5] = fv2.a(w24Var2.e, 4, -2);
                        drawableArr[6] = fv2.a(w24Var2.e, -2, 0);
                        drawableArr[7] = fv2.a(w24Var2.e, -2, 1);
                        drawableArr[8] = fv2.a(w24Var2.e, -2, 2);
                        drawableArr[9] = fv2.a(w24Var2.e, -2, 3);
                        drawableArr[10] = fv2.a(w24Var2.e, -2, 4);
                        Pair c = fv2.c(replace);
                        if (c != null) {
                            int intValue = ((Integer) c.first).intValue();
                            if (iArr3[0] != intValue) {
                                iArr3[0] = intValue;
                                w24Var2.invalidate();
                            }
                            int intValue2 = ((Integer) c.second).intValue();
                            if (iArr3[1] != intValue2) {
                                iArr3[1] = intValue2;
                                w24Var2.invalidate();
                            }
                            if (iArr3[0] == iArr3[1]) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            w24Var2.K = z3;
                        }
                        w24Var2.M = true;
                    } else {
                        for (int i11 = 0; i11 < 6; i11++) {
                            if (i11 != 0) {
                                str3 = i84.c(replace, (String) fv2.a.get(i11 - 1));
                            } else {
                                str3 = replace;
                            }
                            drawableArr[i11] = m14.f(str3);
                        }
                    }
                    w24Var2.invalidate();
                    int i12 = i8 * 6;
                    if (x24Var.d) {
                        i2 = 3;
                    } else {
                        i2 = 0;
                    }
                    x24Var.setWidth(cm.M(i2 + 30) + i12);
                    float f3 = 15.0f;
                    if (x24Var.d) {
                        f = 11.66f;
                    } else {
                        f = 15.0f;
                    }
                    int M = cm.M(f);
                    if (x24Var.d) {
                        i3 = 2;
                    } else {
                        i3 = 1;
                    }
                    x24Var.setHeight((i3 * i8) + M);
                    int i13 = i8 * 6;
                    if (!x24Var.d) {
                        i9 = 0;
                    }
                    int M2 = cm.M(i9 + 30) + i13;
                    if (x24Var.d) {
                        f3 = 11.66f;
                    }
                    int M3 = cm.M(f3);
                    if (x24Var.d) {
                        i4 = 2;
                    } else {
                        i4 = 1;
                    }
                    int i14 = (i4 * i8) + M3;
                    r74Var.getLocationOnScreen(iArr);
                    if (!x24Var.d) {
                        int i15 = w24Var2.n[0];
                        int i16 = i15 * i7;
                        int i17 = i15 << 2;
                        if (!cm.R1()) {
                            i10 = 1;
                        }
                        i5 = cm.M(i17 - i10) + i16;
                    } else {
                        i5 = 0;
                    }
                    if (iArr[0] - i5 < cm.M(5.0f)) {
                        i5 = fr1.h(5.0f, iArr[0] - i5, i5);
                    } else {
                        int i18 = (iArr[0] - i5) + M2;
                        Point point = cm.q;
                        if (i18 > point.x - cm.M(5.0f)) {
                            i5 += ((iArr[0] - i5) + M2) - (point.x - cm.M(5.0f));
                        }
                    }
                    int i19 = -i5;
                    if (r74Var.getTop() < 0) {
                        i6 = r74Var.getTop();
                    } else {
                        i6 = 0;
                    }
                    if (cm.R1()) {
                        f2 = 30.0f;
                    } else {
                        f2 = 22.0f;
                    }
                    w24Var2.setArrowX((cm.M(f2) - i19) + ((int) cm.O(0.5f)));
                    x24Var.setFocusable(true);
                    x24Var.showAsDropDown(view, i19, (((view.getMeasuredHeight() - i7) / 2) + ((-view.getMeasuredHeight()) - i14)) - i6);
                    i84Var.h.requestDisallowInterceptTouchEvent(true);
                    v64Var.i1(true);
                    v64Var.H1(view);
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void r(int i) {
        i84 i84Var = this.b;
        jw3 jw3Var = i84Var.m2;
        if (Build.VERSION.SDK_INT >= 31 && jw3Var != null) {
            if (dfe.a(i, 4)) {
                jw3Var.h(i84Var.p2.e());
            }
            jw3Var.e(i84Var.n2, i84Var.getWidth(), i84Var.getHeight());
        }
    }

    @Override
    public final void z0(float f, int i) {
    }
}
