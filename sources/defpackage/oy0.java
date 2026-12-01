package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
public final class oy0 extends s84 {
    public final byte o = 1;
    public final Rect p;
    public final View q;

    public oy0(sy0 sy0Var, sy0 sy0Var2) {
        super(sy0Var2);
        this.q = sy0Var;
        this.p = new Rect();
    }

    @Override
    public final int g(float f, float f2) {
        byte b = this.o;
        View view = this.q;
        switch (b) {
            case 0:
                sy0 sy0Var = (sy0) view;
                ArrayList arrayList = sy0Var.S;
                if (sy0Var.W >= 0.5f) {
                    rf0 rf0Var = sy0Var.j0;
                    if (rf0Var != null && rf0Var.getBounds().contains((int) f, (int) f2)) {
                        return 1;
                    }
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        ry0 ry0Var = (ry0) arrayList.get(size);
                        float f3 = ry0Var.i;
                        RectF rectF = ry0Var.a;
                        if (Math.abs(f3) < 0.4f && rectF.contains(f, f2)) {
                            Rect bounds = ry0Var.d.l.getBounds();
                            if (!bounds.isEmpty() && bounds.contains((int) (f - rectF.left), (int) ((f2 - rectF.top) - gl.M(24.0f)))) {
                                return size + 2000;
                            }
                            return size + 1000;
                        }
                    }
                }
                return -1;
            default:
                ma9 ma9Var = (ma9) view;
                if (Math.abs(f - ma9Var.l0) <= gl.M(30.0f) && Math.abs(f2 - ma9Var.k0) <= gl.M(30.0f) && !ma9Var.b() && !ma9Var.v0) {
                    return 0;
                }
                if (Math.abs(f - ma9Var.m0) <= gl.M(30.0f) && Math.abs(f2 - ma9Var.k0) <= gl.M(30.0f) && !ma9Var.b() && !ma9Var.v0) {
                    return 2;
                }
                if (Math.abs(f - ma9Var.j0) <= gl.M(60.0f) && Math.abs(f2 - ma9Var.k0) <= gl.M(60.0f)) {
                    return 1;
                }
                return Integer.MIN_VALUE;
        }
    }

    @Override
    public final void h(ArrayList arrayList) {
        byte b = this.o;
        View view = this.q;
        switch (b) {
            case 0:
                sy0 sy0Var = (sy0) view;
                ArrayList arrayList2 = sy0Var.S;
                if (sy0Var.W >= 0.5f) {
                    rf0 rf0Var = sy0Var.j0;
                    if (rf0Var != null && !rf0Var.getBounds().isEmpty()) {
                        arrayList.add(1);
                    }
                    for (int i = 0; i < arrayList2.size(); i++) {
                        ry0 ry0Var = (ry0) arrayList2.get(i);
                        if (Math.abs(ry0Var.i) < 0.4f && !ry0Var.a.isEmpty()) {
                            arrayList.add(Integer.valueOf(i + 1000));
                            if (!ry0Var.d.l.getBounds().isEmpty()) {
                                arrayList.add(Integer.valueOf(i + 2000));
                            }
                        }
                    }
                    return;
                }
                return;
            default:
                ma9 ma9Var = (ma9) view;
                if (!ma9Var.b() && !ma9Var.v0) {
                    arrayList.add(0);
                }
                arrayList.add(1);
                if (!ma9Var.b() && !ma9Var.v0) {
                    arrayList.add(2);
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean k(int i, int i2) {
        int i3;
        boolean z;
        byte b = this.o;
        View view = this.q;
        switch (b) {
            case 0:
                sy0 sy0Var = (sy0) view;
                ArrayList arrayList = sy0Var.S;
                if (i2 != 16) {
                    return false;
                }
                if (i == 1) {
                    ky0 ky0Var = sy0Var.a;
                    if (ky0Var != null) {
                        ky0Var.f();
                    }
                    sy0Var.a(false);
                } else {
                    if (i >= 2000) {
                        i3 = i - 2000;
                        z = true;
                    } else if (i < 1000) {
                        return false;
                    } else {
                        i3 = i - 1000;
                        z = false;
                    }
                    if (i3 < 0 || i3 >= arrayList.size()) {
                        return false;
                    }
                    ry0 ry0Var = (ry0) arrayList.get(i3);
                    ky0 ky0Var2 = sy0Var.a;
                    if (z) {
                        if (ky0Var2 != null) {
                            ky0Var2.g(ry0Var.c, new y0(this, ry0Var, (byte) 10));
                        }
                    } else if (ky0Var2 != null) {
                        sy0Var.a(false);
                        ry0Var.getClass();
                        sy0Var.a.e(ry0Var.c);
                    }
                }
                return true;
            default:
                ma9 ma9Var = (ma9) view;
                if (ma9Var.a == null || ma9Var.v0 || i2 != 16) {
                    return false;
                }
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2 || ma9Var.b()) {
                            return false;
                        }
                        ma9Var.d(180.0f);
                        ((vfb) ma9Var.a).b();
                    } else if (ma9Var.b()) {
                        ((vfb) ma9Var.a).a();
                    } else if (ma9Var.s0) {
                        ma9Var.s0 = false;
                        ma9Var.A0 = false;
                        ma9Var.w0 = SystemClock.elapsedRealtime();
                        ma9Var.v0 = true;
                        ((vfb) ma9Var.a).e(false);
                        ma9Var.invalidate();
                    } else {
                        boolean z2 = ma9Var.p0;
                        la9 la9Var = ma9Var.a;
                        if (z2) {
                            if (((vfb) la9Var).a.Z()) {
                                ma9Var.S = 0L;
                                ma9Var.R = System.currentTimeMillis();
                                ma9Var.B0 = false;
                                ((vfb) ma9Var.a).f(new v89(this, (byte) 3), false);
                            }
                        } else {
                            ((vfb) la9Var).d();
                        }
                    }
                } else if (ma9Var.b()) {
                    return false;
                } else {
                    if (ma9Var.s0 && ma9Var.B0) {
                        ma9Var.A0 = false;
                        ma9Var.H0.e(true, 1.0f);
                        gj5 gj5Var = ((vfb) ma9Var.a).a.U0;
                        gj5Var.a.t(ue6.M0(2131744305, null), true, true);
                        gj5Var.invalidate();
                        ma9Var.invalidate();
                    } else {
                        ((vfb) ma9Var.a).c();
                    }
                }
                return true;
        }
    }

    @Override
    public final void l(int i, v4 v4Var) {
        int i2;
        boolean z;
        String k;
        String k2;
        String M0;
        String M02;
        byte b = this.o;
        String str = "";
        View view = this.q;
        Rect rect = this.p;
        boolean z2 = true;
        switch (b) {
            case 0:
                sy0 sy0Var = (sy0) view;
                ArrayList arrayList = sy0Var.S;
                v4Var.i("android.widget.Button");
                v4Var.b(s4.e);
                if (i == 1) {
                    rf0 rf0Var = sy0Var.j0;
                    if (rf0Var != null) {
                        rect.set(rf0Var.getBounds());
                    } else {
                        rect.set(0, 0, 1, 1);
                        v4Var.p(false);
                    }
                    v4Var.h(rect);
                    v4Var.j(ue6.M0(2131753084, null));
                    return;
                }
                if (i >= 2000) {
                    i2 = i - 2000;
                    z = true;
                } else if (i >= 1000) {
                    i2 = i - 1000;
                    z = false;
                } else {
                    rect.set(0, 0, 1, 1);
                    v4Var.h(rect);
                    v4Var.p(false);
                    return;
                }
                if (i2 >= 0 && i2 < arrayList.size()) {
                    ry0 ry0Var = (ry0) arrayList.get(i2);
                    jy0 jy0Var = ry0Var.c;
                    RectF rectF = ry0Var.a;
                    if (jy0Var != null && jy0Var.b() != null) {
                        str = ry0Var.c.b();
                    }
                    if (z) {
                        Rect bounds = ry0Var.d.l.getBounds();
                        rect.set((int) (rectF.left + bounds.left), (int) (rectF.top + gl.M(24.0f) + bounds.top), (int) (rectF.left + bounds.right), (int) (rectF.top + gl.M(24.0f) + bounds.bottom));
                        v4Var.h(rect);
                        if (TextUtils.isEmpty(str)) {
                            k2 = ue6.M0(2131751998, null);
                        } else {
                            k2 = m00.k(new StringBuilder(ue6.M0(2131751998, null)), ", ", str);
                        }
                        v4Var.j(k2);
                        return;
                    }
                    rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                    v4Var.h(rect);
                    if (TextUtils.isEmpty(str)) {
                        k = ue6.M0(2131747534, null);
                    } else {
                        k = m00.k(new StringBuilder(ue6.M0(2131747534, null)), ", ", str);
                    }
                    v4Var.j(k);
                    return;
                }
                rect.set(0, 0, 1, 1);
                v4Var.h(rect);
                v4Var.p(false);
                return;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                ma9 ma9Var = (ma9) view;
                v4Var.i("android.widget.Button");
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            rect.set(0, 0, 1, 1);
                            v4Var.h(rect);
                            v4Var.p(false);
                            v4Var.j("");
                            return;
                        }
                        int M = gl.M(22.0f);
                        float f = ma9Var.m0;
                        float f2 = M;
                        float f3 = ma9Var.k0;
                        rect.set((int) (f - f2), (int) (f3 - f2), (int) (f + f2), (int) (f3 + f2));
                        v4Var.h(rect);
                        v4Var.j(ue6.M0(2131754747, null));
                        if (ma9Var.v0 || ma9Var.b()) {
                            z2 = false;
                        }
                        accessibilityNodeInfo.setEnabled(z2);
                        if (z2) {
                            v4Var.b(s4.e);
                            return;
                        }
                        return;
                    }
                    int M2 = gl.M(40.0f);
                    float f4 = ma9Var.j0;
                    float f5 = M2;
                    float f6 = ma9Var.k0;
                    rect.set((int) (f4 - f5), (int) (f6 - f5), (int) (f4 + f5), (int) (f6 + f5));
                    v4Var.h(rect);
                    if (ma9Var.b()) {
                        M02 = ue6.M0(2131745358, null);
                    } else if (ma9Var.s0) {
                        M02 = ue6.M0(2131754749, null);
                    } else if (ma9Var.p0) {
                        M02 = ue6.M0(2131754753, null);
                    } else {
                        M02 = ue6.M0(2131754742, null);
                    }
                    v4Var.j(M02);
                    accessibilityNodeInfo.setEnabled(!ma9Var.v0);
                    if (!ma9Var.v0) {
                        v4Var.b(s4.e);
                        return;
                    }
                    return;
                }
                int M3 = gl.M(22.0f);
                float f7 = ma9Var.l0;
                float f8 = M3;
                float f9 = ma9Var.k0;
                rect.set((int) (f7 - f8), (int) (f9 - f8), (int) (f7 + f8), (int) (f9 + f8));
                v4Var.h(rect);
                if (ma9Var.s0 && ma9Var.B0) {
                    M0 = ue6.M0(2131754841, null);
                } else {
                    M0 = ue6.M0(2131754908, null);
                }
                v4Var.j(M0);
                if (ma9Var.v0 || ma9Var.b()) {
                    z2 = false;
                }
                accessibilityNodeInfo.setEnabled(z2);
                if (z2) {
                    v4Var.b(s4.e);
                    return;
                }
                return;
        }
    }

    public oy0(ma9 ma9Var, ma9 ma9Var2) {
        super(ma9Var2);
        this.q = ma9Var;
        this.p = new Rect();
    }
}
