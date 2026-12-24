package defpackage;

import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;
public final class k64 implements ga5, ko9, zca, hg4 {
    public final byte a;
    public final p94 b;

    public k64(p94 p94Var, byte b) {
        this.a = b;
        this.b = p94Var;
    }

    @Override
    public final void a(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        c94 c94Var;
        byte b = this.a;
        p94 p94Var = this.b;
        switch (b) {
            case 2:
                v84 v84Var = p94Var.m0;
                int i7 = p94Var.g1;
                u84 u84Var = p94Var.r0;
                x84 x84Var = p94Var.o0;
                if (i != p94Var.w0 || !u84Var.y.isEmpty()) {
                    p94Var.l0.I0();
                    p94Var.t0.k(i, 0);
                    if (i != p94Var.v0 && i != p94Var.w0) {
                        ArrayList arrayList = pq7.v1(i7).D3;
                        p94Var.n0.H((String) arrayList.get(i - p94Var.x0));
                        int i8 = i - p94Var.x0;
                        if (i8 > 0) {
                            x84Var.a((String) arrayList.get(i8 - 1), true);
                        }
                        if (i - p94Var.x0 < arrayList.size() - 1) {
                            x84Var.a((String) arrayList.get((i - p94Var.x0) + 1), true);
                        }
                    } else {
                        p94Var.s0.d.setText("");
                        if (i == p94Var.w0 && (i3 = u84Var.M) >= 1) {
                            v84Var.g1(i3, -cn.M(4.0f));
                        } else {
                            q84 q84Var = p94Var.x1;
                            if (q84Var != null && q84Var.A()) {
                                i2 = 0;
                            } else {
                                i2 = 1;
                            }
                            v84Var.g1(i2, 0);
                        }
                        if (i == p94Var.w0) {
                            ArrayList arrayList2 = pq7.v1(i7).D3;
                            if (!arrayList2.isEmpty()) {
                                x84Var.a((String) arrayList2.get(0), true);
                            }
                        }
                    }
                    p94Var.D(2);
                    return;
                }
                return;
            default:
                c74 c74Var = p94Var.K0;
                ArrayList arrayList3 = p94Var.h1;
                d74 d74Var = p94Var.F0;
                h94 h94Var = p94Var.C0;
                z64 z64Var = p94Var.H0;
                if (!p94Var.W0) {
                    if (i == p94Var.L1) {
                        p94Var.x1.g(new jrc(p94Var.getContext(), new l74(p94Var), p94Var.B1, p94Var.C1, p94Var.D1, null, p94Var.d2));
                        return;
                    }
                    if (c74Var != null && (c94Var = c74Var.r) != null && c94Var.getSelectedCategory() != null) {
                        c74Var.b(null, false);
                        c94Var.Q1(null);
                    }
                    if (i == p94Var.J1) {
                        z64Var.I0();
                        p94Var.F(h94Var.E("recent"), 0);
                        p94Var.D(0);
                        int i9 = p94Var.J1;
                        if (i9 > 0) {
                            i6 = i9;
                        } else {
                            i6 = p94Var.I1;
                        }
                        d74Var.k(i9, i6);
                        return;
                    } else if (i == p94Var.K1) {
                        z64Var.I0();
                        p94Var.F(h94Var.E("fav"), 0);
                        p94Var.D(0);
                        int i10 = p94Var.K1;
                        if (i10 > 0) {
                            i5 = i10;
                        } else {
                            i5 = p94Var.I1;
                        }
                        d74Var.k(i10, i5);
                        return;
                    } else if (i == p94Var.M1) {
                        z64Var.I0();
                        p94Var.F(h94Var.E("premium"), 0);
                        p94Var.D(0);
                        int i11 = p94Var.M1;
                        if (i11 > 0) {
                            i4 = i11;
                        } else {
                            i4 = p94Var.I1;
                        }
                        d74Var.k(i11, i4);
                        return;
                    } else {
                        int i12 = i - p94Var.I1;
                        if (i12 < arrayList3.size()) {
                            if (i12 >= arrayList3.size()) {
                                i12 = arrayList3.size() - 1;
                            }
                            p94Var.M0 = false;
                            z64Var.I0();
                            p94Var.F(h94Var.E(arrayList3.get(i12)), 0);
                            p94Var.D(0);
                            p94Var.m(0);
                            int i13 = p94Var.K1;
                            if (i13 <= 0 && (i13 = p94Var.J1) <= 0) {
                                i13 = p94Var.I1;
                            }
                            d74Var.k(i, i13);
                            p94Var.b2 = false;
                            p94Var.Y();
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
        p94 p94Var = this.b;
        int i7 = p94Var.G1;
        int[] iArr = p94Var.H1;
        c84 c84Var = p94Var.T;
        f44 f44Var = p94Var.F1;
        if (view instanceof y84) {
            y84 y84Var = (y84) view;
            vp9 vp9Var = null;
            if (y84Var.b) {
                View I = c84Var.I(view);
                if (I != null) {
                    vp9Var = c84Var.W(I);
                }
                if (vp9Var != null && vp9Var.b() <= p94Var.getRecentEmoji().size()) {
                    p94Var.x1.n();
                }
                c84Var.I1(view);
                return true;
            } else if (y84Var.getSpan() == null && (str = (String) y84Var.getTag()) != null) {
                String replace = str.replace("🏻", "").replace("🏼", "").replace("🏽", "").replace("🏾", "").replace("🏿", "");
                if (!y84Var.b) {
                    str2 = (String) u24.j.get(replace);
                } else {
                    str2 = null;
                }
                if (iw2.a(replace, null, null) != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z || n44.k.contains(replace)) {
                    p94Var.V1 = y84Var;
                    p94Var.Y1 = p94Var.W1;
                    p94Var.Z1 = p94Var.X1;
                    if (z) {
                        replace = p94.c(replace, str2);
                    } else {
                        int indexOf = iw2.a.indexOf(str2) + 1;
                        e44 e44Var = f44Var.c;
                        int[] iArr2 = e44Var.n;
                        if (iArr2[0] != indexOf) {
                            iArr2[0] = indexOf;
                            e44Var.invalidate();
                        }
                    }
                    f44Var.getClass();
                    e44 e44Var2 = f44Var.c;
                    int i8 = f44Var.e;
                    if (iw2.a(replace, null, null) != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    f44Var.d = z2;
                    int i9 = 3;
                    Drawable[] drawableArr = e44Var2.b;
                    int[] iArr3 = e44Var2.n;
                    e44Var2.f = z2;
                    e44Var2.e = replace;
                    int i10 = 5;
                    if (z2) {
                        drawableArr[0] = iw2.a(replace, -1, -1);
                        drawableArr[1] = iw2.a(e44Var2.e, 0, -2);
                        drawableArr[2] = iw2.a(e44Var2.e, 1, -2);
                        drawableArr[3] = iw2.a(e44Var2.e, 2, -2);
                        drawableArr[4] = iw2.a(e44Var2.e, 3, -2);
                        drawableArr[5] = iw2.a(e44Var2.e, 4, -2);
                        drawableArr[6] = iw2.a(e44Var2.e, -2, 0);
                        drawableArr[7] = iw2.a(e44Var2.e, -2, 1);
                        drawableArr[8] = iw2.a(e44Var2.e, -2, 2);
                        drawableArr[9] = iw2.a(e44Var2.e, -2, 3);
                        drawableArr[10] = iw2.a(e44Var2.e, -2, 4);
                        Pair c = iw2.c(replace);
                        if (c != null) {
                            int intValue = ((Integer) c.first).intValue();
                            if (iArr3[0] != intValue) {
                                iArr3[0] = intValue;
                                e44Var2.invalidate();
                            }
                            int intValue2 = ((Integer) c.second).intValue();
                            if (iArr3[1] != intValue2) {
                                iArr3[1] = intValue2;
                                e44Var2.invalidate();
                            }
                            if (iArr3[0] == iArr3[1]) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            e44Var2.K = z3;
                        }
                        e44Var2.M = true;
                    } else {
                        for (int i11 = 0; i11 < 6; i11++) {
                            if (i11 != 0) {
                                str3 = p94.c(replace, (String) iw2.a.get(i11 - 1));
                            } else {
                                str3 = replace;
                            }
                            drawableArr[i11] = u24.f(str3);
                        }
                    }
                    e44Var2.invalidate();
                    int i12 = i8 * 6;
                    if (f44Var.d) {
                        i2 = 3;
                    } else {
                        i2 = 0;
                    }
                    f44Var.setWidth(cn.M(i2 + 30) + i12);
                    float f3 = 15.0f;
                    if (f44Var.d) {
                        f = 11.66f;
                    } else {
                        f = 15.0f;
                    }
                    int M = cn.M(f);
                    if (f44Var.d) {
                        i3 = 2;
                    } else {
                        i3 = 1;
                    }
                    f44Var.setHeight((i3 * i8) + M);
                    int i13 = i8 * 6;
                    if (!f44Var.d) {
                        i9 = 0;
                    }
                    int M2 = cn.M(i9 + 30) + i13;
                    if (f44Var.d) {
                        f3 = 11.66f;
                    }
                    int M3 = cn.M(f3);
                    if (f44Var.d) {
                        i4 = 2;
                    } else {
                        i4 = 1;
                    }
                    int i14 = (i4 * i8) + M3;
                    y84Var.getLocationOnScreen(iArr);
                    if (!f44Var.d) {
                        int i15 = e44Var2.n[0];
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
                        i5 = ds1.h(5.0f, iArr[0] - i5, i5);
                    } else {
                        int i18 = (iArr[0] - i5) + M2;
                        Point point = cn.q;
                        if (i18 > point.x - cn.M(5.0f)) {
                            i5 += ((iArr[0] - i5) + M2) - (point.x - cn.M(5.0f));
                        }
                    }
                    int i19 = -i5;
                    if (y84Var.getTop() < 0) {
                        i6 = y84Var.getTop();
                    } else {
                        i6 = 0;
                    }
                    if (cn.S1()) {
                        f2 = 30.0f;
                    } else {
                        f2 = 22.0f;
                    }
                    e44Var2.setArrowX((cn.M(f2) - i19) + ((int) cn.O(0.5f)));
                    f44Var.setFocusable(true);
                    f44Var.showAsDropDown(view, i19, (((view.getMeasuredHeight() - i7) / 2) + ((-view.getMeasuredHeight()) - i14)) - i6);
                    p94Var.h.requestDisallowInterceptTouchEvent(true);
                    c84Var.j1(true);
                    c84Var.I1(view);
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void l(int i) {
        p94 p94Var = this.b;
        qx3 qx3Var = p94Var.m2;
        if (Build.VERSION.SDK_INT >= 31 && qx3Var != null) {
            if (the.a(i, 4)) {
                qx3Var.h(p94Var.p2.e());
            }
            qx3Var.e(p94Var.n2, p94Var.getWidth(), p94Var.getHeight());
        }
    }

    @Override
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        this.b.R();
    }

    @Override
    public final void v0(float f, int i) {
    }
}
