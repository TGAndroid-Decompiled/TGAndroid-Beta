package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
public final class lz0 extends la4 {
    public final byte o = 0;
    public final Rect p;
    public final View q;

    public lz0(pz0 pz0Var, pz0 pz0Var2) {
        super(pz0Var2);
        this.q = pz0Var;
        this.p = new Rect();
    }

    @Override
    public final int g(float f, float f2) {
        byte b = this.o;
        View view = this.q;
        switch (b) {
            case 0:
                pz0 pz0Var = (pz0) view;
                ArrayList arrayList = pz0Var.S;
                if (pz0Var.W >= 0.5f) {
                    xv9 xv9Var = pz0Var.j0;
                    if (xv9Var != null && xv9Var.getBounds().contains((int) f, (int) f2)) {
                        return 1;
                    }
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        oz0 oz0Var = (oz0) arrayList.get(size);
                        float f3 = oz0Var.i;
                        RectF rectF = oz0Var.a;
                        if (Math.abs(f3) < 0.4f && rectF.contains(f, f2)) {
                            Rect bounds = oz0Var.d.l.getBounds();
                            if (!bounds.isEmpty() && bounds.contains((int) (f - rectF.left), (int) ((f2 - rectF.top) - bm.M(24.0f)))) {
                                return size + 2000;
                            }
                            return size + 1000;
                        }
                    }
                }
                return -1;
            default:
                we9 we9Var = (we9) view;
                if (Math.abs(f - we9Var.l0) <= bm.M(30.0f) && Math.abs(f2 - we9Var.k0) <= bm.M(30.0f) && !we9Var.b() && !we9Var.v0) {
                    return 0;
                }
                if (Math.abs(f - we9Var.m0) <= bm.M(30.0f) && Math.abs(f2 - we9Var.k0) <= bm.M(30.0f) && !we9Var.b() && !we9Var.v0) {
                    return 2;
                }
                if (Math.abs(f - we9Var.j0) <= bm.M(60.0f) && Math.abs(f2 - we9Var.k0) <= bm.M(60.0f)) {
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
                pz0 pz0Var = (pz0) view;
                ArrayList arrayList2 = pz0Var.S;
                if (pz0Var.W >= 0.5f) {
                    xv9 xv9Var = pz0Var.j0;
                    if (xv9Var != null && !xv9Var.getBounds().isEmpty()) {
                        arrayList.add(1);
                    }
                    for (int i = 0; i < arrayList2.size(); i++) {
                        oz0 oz0Var = (oz0) arrayList2.get(i);
                        if (Math.abs(oz0Var.i) < 0.4f && !oz0Var.a.isEmpty()) {
                            arrayList.add(Integer.valueOf(i + 1000));
                            if (!oz0Var.d.l.getBounds().isEmpty()) {
                                arrayList.add(Integer.valueOf(i + 2000));
                            }
                        }
                    }
                    return;
                }
                return;
            default:
                we9 we9Var = (we9) view;
                if (!we9Var.b() && !we9Var.v0) {
                    arrayList.add(0);
                }
                arrayList.add(1);
                if (!we9Var.b() && !we9Var.v0) {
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
                pz0 pz0Var = (pz0) view;
                ArrayList arrayList = pz0Var.S;
                if (i2 != 16) {
                    return false;
                }
                if (i == 1) {
                    hz0 hz0Var = pz0Var.a;
                    if (hz0Var != null) {
                        hz0Var.f();
                    }
                    pz0Var.a(false);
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
                    oz0 oz0Var = (oz0) arrayList.get(i3);
                    hz0 hz0Var2 = pz0Var.a;
                    if (z) {
                        if (hz0Var2 != null) {
                            hz0Var2.g(oz0Var.c, new y0(this, oz0Var, (byte) 11));
                        }
                    } else if (hz0Var2 != null) {
                        pz0Var.a(false);
                        oz0Var.getClass();
                        pz0Var.a.e(oz0Var.c);
                    }
                }
                return true;
            default:
                we9 we9Var = (we9) view;
                if (we9Var.a == null || we9Var.v0 || i2 != 16) {
                    return false;
                }
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2 || we9Var.b()) {
                            return false;
                        }
                        we9Var.d(180.0f);
                        ((xkb) we9Var.a).b();
                    } else if (we9Var.b()) {
                        ((xkb) we9Var.a).a();
                    } else if (we9Var.s0) {
                        we9Var.s0 = false;
                        we9Var.A0 = false;
                        we9Var.w0 = SystemClock.elapsedRealtime();
                        we9Var.v0 = true;
                        ((xkb) we9Var.a).e(false);
                        we9Var.invalidate();
                    } else {
                        boolean z2 = we9Var.p0;
                        ve9 ve9Var = we9Var.a;
                        if (z2) {
                            if (((xkb) ve9Var).a.Z()) {
                                we9Var.S = 0L;
                                we9Var.R = System.currentTimeMillis();
                                we9Var.B0 = false;
                                ((xkb) we9Var.a).f(new j49(this, (byte) 12), false);
                            }
                        } else {
                            ((xkb) ve9Var).d();
                        }
                    }
                } else if (we9Var.b()) {
                    return false;
                } else {
                    if (we9Var.s0 && we9Var.B0) {
                        we9Var.A0 = false;
                        we9Var.H0.e(true, 1.0f);
                        rm5 rm5Var = ((xkb) we9Var.a).a.U0;
                        rm5Var.a.t(ii6.M0(2131744218, null), true, true);
                        rm5Var.invalidate();
                        we9Var.invalidate();
                    } else {
                        ((xkb) we9Var.a).c();
                    }
                }
                return true;
        }
    }

    @Override
    public final void l(int i, v4 v4Var) {
        int i2;
        boolean z;
        String l;
        String l2;
        String M0;
        String M02;
        byte b = this.o;
        String str = "";
        View view = this.q;
        Rect rect = this.p;
        boolean z2 = true;
        switch (b) {
            case 0:
                pz0 pz0Var = (pz0) view;
                ArrayList arrayList = pz0Var.S;
                v4Var.i("android.widget.Button");
                v4Var.b(s4.e);
                if (i == 1) {
                    xv9 xv9Var = pz0Var.j0;
                    if (xv9Var != null) {
                        rect.set(xv9Var.getBounds());
                    } else {
                        rect.set(0, 0, 1, 1);
                        v4Var.p(false);
                    }
                    v4Var.h(rect);
                    v4Var.j(ii6.M0(2131753086, null));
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
                    oz0 oz0Var = (oz0) arrayList.get(i2);
                    gz0 gz0Var = oz0Var.c;
                    RectF rectF = oz0Var.a;
                    if (gz0Var != null && gz0Var.b() != null) {
                        str = oz0Var.c.b();
                    }
                    if (z) {
                        Rect bounds = oz0Var.d.l.getBounds();
                        rect.set((int) (rectF.left + bounds.left), (int) (rectF.top + bm.M(24.0f) + bounds.top), (int) (rectF.left + bounds.right), (int) (rectF.top + bm.M(24.0f) + bounds.bottom));
                        v4Var.h(rect);
                        if (TextUtils.isEmpty(str)) {
                            l2 = ii6.M0(2131752000, null);
                        } else {
                            l2 = o40.l(new StringBuilder(ii6.M0(2131752000, null)), ", ", str);
                        }
                        v4Var.j(l2);
                        return;
                    }
                    rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                    v4Var.h(rect);
                    if (TextUtils.isEmpty(str)) {
                        l = ii6.M0(2131747459, null);
                    } else {
                        l = o40.l(new StringBuilder(ii6.M0(2131747459, null)), ", ", str);
                    }
                    v4Var.j(l);
                    return;
                }
                rect.set(0, 0, 1, 1);
                v4Var.h(rect);
                v4Var.p(false);
                return;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                we9 we9Var = (we9) view;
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
                        int M = bm.M(22.0f);
                        float f = we9Var.m0;
                        float f2 = M;
                        float f3 = we9Var.k0;
                        rect.set((int) (f - f2), (int) (f3 - f2), (int) (f + f2), (int) (f3 + f2));
                        v4Var.h(rect);
                        v4Var.j(ii6.M0(2131754747, null));
                        if (we9Var.v0 || we9Var.b()) {
                            z2 = false;
                        }
                        accessibilityNodeInfo.setEnabled(z2);
                        if (z2) {
                            v4Var.b(s4.e);
                            return;
                        }
                        return;
                    }
                    int M2 = bm.M(40.0f);
                    float f4 = we9Var.j0;
                    float f5 = M2;
                    float f6 = we9Var.k0;
                    rect.set((int) (f4 - f5), (int) (f6 - f5), (int) (f4 + f5), (int) (f6 + f5));
                    v4Var.h(rect);
                    if (we9Var.b()) {
                        M02 = ii6.M0(2131745274, null);
                    } else if (we9Var.s0) {
                        M02 = ii6.M0(2131754749, null);
                    } else if (we9Var.p0) {
                        M02 = ii6.M0(2131754753, null);
                    } else {
                        M02 = ii6.M0(2131754742, null);
                    }
                    v4Var.j(M02);
                    accessibilityNodeInfo.setEnabled(!we9Var.v0);
                    if (!we9Var.v0) {
                        v4Var.b(s4.e);
                        return;
                    }
                    return;
                }
                int M3 = bm.M(22.0f);
                float f7 = we9Var.l0;
                float f8 = M3;
                float f9 = we9Var.k0;
                rect.set((int) (f7 - f8), (int) (f9 - f8), (int) (f7 + f8), (int) (f9 + f8));
                v4Var.h(rect);
                if (we9Var.s0 && we9Var.B0) {
                    M0 = ii6.M0(2131754841, null);
                } else {
                    M0 = ii6.M0(2131754908, null);
                }
                v4Var.j(M0);
                if (we9Var.v0 || we9Var.b()) {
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

    public lz0(we9 we9Var, we9 we9Var2) {
        super(we9Var2);
        this.q = we9Var;
        this.p = new Rect();
    }
}
