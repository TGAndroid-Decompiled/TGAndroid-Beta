package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
public final class bz0 extends o94 {
    public final byte o = 1;
    public final Rect p;
    public final View q;

    public bz0(fz0 fz0Var, fz0 fz0Var2) {
        super(fz0Var2);
        this.q = fz0Var;
        this.p = new Rect();
    }

    @Override
    public final int g(float f, float f2) {
        byte b = this.o;
        View view = this.q;
        switch (b) {
            case 0:
                fz0 fz0Var = (fz0) view;
                ArrayList arrayList = fz0Var.S;
                if (fz0Var.W >= 0.5f) {
                    fg0 fg0Var = fz0Var.j0;
                    if (fg0Var != null && fg0Var.getBounds().contains((int) f, (int) f2)) {
                        return 1;
                    }
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        ez0 ez0Var = (ez0) arrayList.get(size);
                        float f3 = ez0Var.i;
                        RectF rectF = ez0Var.a;
                        if (Math.abs(f3) < 0.4f && rectF.contains(f, f2)) {
                            Rect bounds = ez0Var.d.l.getBounds();
                            if (!bounds.isEmpty() && bounds.contains((int) (f - rectF.left), (int) ((f2 - rectF.top) - pl.M(24.0f)))) {
                                return size + 2000;
                            }
                            return size + 1000;
                        }
                    }
                }
                return -1;
            default:
                eb9 eb9Var = (eb9) view;
                if (Math.abs(f - eb9Var.l0) <= pl.M(30.0f) && Math.abs(f2 - eb9Var.k0) <= pl.M(30.0f) && !eb9Var.b() && !eb9Var.v0) {
                    return 0;
                }
                if (Math.abs(f - eb9Var.m0) <= pl.M(30.0f) && Math.abs(f2 - eb9Var.k0) <= pl.M(30.0f) && !eb9Var.b() && !eb9Var.v0) {
                    return 2;
                }
                if (Math.abs(f - eb9Var.j0) <= pl.M(60.0f) && Math.abs(f2 - eb9Var.k0) <= pl.M(60.0f)) {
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
                fz0 fz0Var = (fz0) view;
                ArrayList arrayList2 = fz0Var.S;
                if (fz0Var.W >= 0.5f) {
                    fg0 fg0Var = fz0Var.j0;
                    if (fg0Var != null && !fg0Var.getBounds().isEmpty()) {
                        arrayList.add(1);
                    }
                    for (int i = 0; i < arrayList2.size(); i++) {
                        ez0 ez0Var = (ez0) arrayList2.get(i);
                        if (Math.abs(ez0Var.i) < 0.4f && !ez0Var.a.isEmpty()) {
                            arrayList.add(Integer.valueOf(i + 1000));
                            if (!ez0Var.d.l.getBounds().isEmpty()) {
                                arrayList.add(Integer.valueOf(i + 2000));
                            }
                        }
                    }
                    return;
                }
                return;
            default:
                eb9 eb9Var = (eb9) view;
                if (!eb9Var.b() && !eb9Var.v0) {
                    arrayList.add(0);
                }
                arrayList.add(1);
                if (!eb9Var.b() && !eb9Var.v0) {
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
                fz0 fz0Var = (fz0) view;
                ArrayList arrayList = fz0Var.S;
                if (i2 != 16) {
                    return false;
                }
                if (i == 1) {
                    xy0 xy0Var = fz0Var.a;
                    if (xy0Var != null) {
                        xy0Var.f();
                    }
                    fz0Var.a(false);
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
                    ez0 ez0Var = (ez0) arrayList.get(i3);
                    xy0 xy0Var2 = fz0Var.a;
                    if (z) {
                        if (xy0Var2 != null) {
                            xy0Var2.g(ez0Var.c, new y0(this, ez0Var, (byte) 10));
                        }
                    } else if (xy0Var2 != null) {
                        fz0Var.a(false);
                        ez0Var.getClass();
                        fz0Var.a.e(ez0Var.c);
                    }
                }
                return true;
            default:
                eb9 eb9Var = (eb9) view;
                if (eb9Var.a == null || eb9Var.v0 || i2 != 16) {
                    return false;
                }
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2 || eb9Var.b()) {
                            return false;
                        }
                        eb9Var.d(180.0f);
                        ((ogb) eb9Var.a).b();
                    } else if (eb9Var.b()) {
                        ((ogb) eb9Var.a).a();
                    } else if (eb9Var.s0) {
                        eb9Var.s0 = false;
                        eb9Var.A0 = false;
                        eb9Var.w0 = SystemClock.elapsedRealtime();
                        eb9Var.v0 = true;
                        ((ogb) eb9Var.a).e(false);
                        eb9Var.invalidate();
                    } else {
                        boolean z2 = eb9Var.p0;
                        db9 db9Var = eb9Var.a;
                        if (z2) {
                            if (((ogb) db9Var).a.Z()) {
                                eb9Var.S = 0L;
                                eb9Var.R = System.currentTimeMillis();
                                eb9Var.B0 = false;
                                ((ogb) eb9Var.a).f(new n99(this, (byte) 3), false);
                            }
                        } else {
                            ((ogb) db9Var).d();
                        }
                    }
                } else if (eb9Var.b()) {
                    return false;
                } else {
                    if (eb9Var.s0 && eb9Var.B0) {
                        eb9Var.A0 = false;
                        eb9Var.H0.e(true, 1.0f);
                        ck5 ck5Var = ((ogb) eb9Var.a).a.U0;
                        ck5Var.a.t(qf6.M0(2131744299, null), true, true);
                        ck5Var.invalidate();
                        eb9Var.invalidate();
                    } else {
                        ((ogb) eb9Var.a).c();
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
                fz0 fz0Var = (fz0) view;
                ArrayList arrayList = fz0Var.S;
                v4Var.i("android.widget.Button");
                v4Var.b(s4.e);
                if (i == 1) {
                    fg0 fg0Var = fz0Var.j0;
                    if (fg0Var != null) {
                        rect.set(fg0Var.getBounds());
                    } else {
                        rect.set(0, 0, 1, 1);
                        v4Var.p(false);
                    }
                    v4Var.h(rect);
                    v4Var.j(qf6.M0(2131753084, null));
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
                    ez0 ez0Var = (ez0) arrayList.get(i2);
                    wy0 wy0Var = ez0Var.c;
                    RectF rectF = ez0Var.a;
                    if (wy0Var != null && wy0Var.b() != null) {
                        str = ez0Var.c.b();
                    }
                    if (z) {
                        Rect bounds = ez0Var.d.l.getBounds();
                        rect.set((int) (rectF.left + bounds.left), (int) (rectF.top + pl.M(24.0f) + bounds.top), (int) (rectF.left + bounds.right), (int) (rectF.top + pl.M(24.0f) + bounds.bottom));
                        v4Var.h(rect);
                        if (TextUtils.isEmpty(str)) {
                            k2 = qf6.M0(2131751998, null);
                        } else {
                            k2 = a10.k(new StringBuilder(qf6.M0(2131751998, null)), ", ", str);
                        }
                        v4Var.j(k2);
                        return;
                    }
                    rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                    v4Var.h(rect);
                    if (TextUtils.isEmpty(str)) {
                        k = qf6.M0(2131747531, null);
                    } else {
                        k = a10.k(new StringBuilder(qf6.M0(2131747531, null)), ", ", str);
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
                eb9 eb9Var = (eb9) view;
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
                        int M = pl.M(22.0f);
                        float f = eb9Var.m0;
                        float f2 = M;
                        float f3 = eb9Var.k0;
                        rect.set((int) (f - f2), (int) (f3 - f2), (int) (f + f2), (int) (f3 + f2));
                        v4Var.h(rect);
                        v4Var.j(qf6.M0(2131754747, null));
                        if (eb9Var.v0 || eb9Var.b()) {
                            z2 = false;
                        }
                        accessibilityNodeInfo.setEnabled(z2);
                        if (z2) {
                            v4Var.b(s4.e);
                            return;
                        }
                        return;
                    }
                    int M2 = pl.M(40.0f);
                    float f4 = eb9Var.j0;
                    float f5 = M2;
                    float f6 = eb9Var.k0;
                    rect.set((int) (f4 - f5), (int) (f6 - f5), (int) (f4 + f5), (int) (f6 + f5));
                    v4Var.h(rect);
                    if (eb9Var.b()) {
                        M02 = qf6.M0(2131745353, null);
                    } else if (eb9Var.s0) {
                        M02 = qf6.M0(2131754749, null);
                    } else if (eb9Var.p0) {
                        M02 = qf6.M0(2131754753, null);
                    } else {
                        M02 = qf6.M0(2131754742, null);
                    }
                    v4Var.j(M02);
                    accessibilityNodeInfo.setEnabled(!eb9Var.v0);
                    if (!eb9Var.v0) {
                        v4Var.b(s4.e);
                        return;
                    }
                    return;
                }
                int M3 = pl.M(22.0f);
                float f7 = eb9Var.l0;
                float f8 = M3;
                float f9 = eb9Var.k0;
                rect.set((int) (f7 - f8), (int) (f9 - f8), (int) (f7 + f8), (int) (f9 + f8));
                v4Var.h(rect);
                if (eb9Var.s0 && eb9Var.B0) {
                    M0 = qf6.M0(2131754841, null);
                } else {
                    M0 = qf6.M0(2131754908, null);
                }
                v4Var.j(M0);
                if (eb9Var.v0 || eb9Var.b()) {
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

    public bz0(eb9 eb9Var, eb9 eb9Var2) {
        super(eb9Var2);
        this.q = eb9Var;
        this.p = new Rect();
    }
}
