package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
public final class bz0 extends n94 {
    public final byte o = 0;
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
                lc9 lc9Var = (lc9) view;
                if (Math.abs(f - lc9Var.l0) <= pl.M(30.0f) && Math.abs(f2 - lc9Var.k0) <= pl.M(30.0f) && !lc9Var.b() && !lc9Var.v0) {
                    return 0;
                }
                if (Math.abs(f - lc9Var.m0) <= pl.M(30.0f) && Math.abs(f2 - lc9Var.k0) <= pl.M(30.0f) && !lc9Var.b() && !lc9Var.v0) {
                    return 2;
                }
                if (Math.abs(f - lc9Var.j0) <= pl.M(60.0f) && Math.abs(f2 - lc9Var.k0) <= pl.M(60.0f)) {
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
                lc9 lc9Var = (lc9) view;
                if (!lc9Var.b() && !lc9Var.v0) {
                    arrayList.add(0);
                }
                arrayList.add(1);
                if (!lc9Var.b() && !lc9Var.v0) {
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
                lc9 lc9Var = (lc9) view;
                if (lc9Var.a == null || lc9Var.v0 || i2 != 16) {
                    return false;
                }
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2 || lc9Var.b()) {
                            return false;
                        }
                        lc9Var.d(180.0f);
                        ((bib) lc9Var.a).b();
                    } else if (lc9Var.b()) {
                        ((bib) lc9Var.a).a();
                    } else if (lc9Var.s0) {
                        lc9Var.s0 = false;
                        lc9Var.A0 = false;
                        lc9Var.w0 = SystemClock.elapsedRealtime();
                        lc9Var.v0 = true;
                        ((bib) lc9Var.a).e(false);
                        lc9Var.invalidate();
                    } else {
                        boolean z2 = lc9Var.p0;
                        kc9 kc9Var = lc9Var.a;
                        if (z2) {
                            if (((bib) kc9Var).a.Z()) {
                                lc9Var.S = 0L;
                                lc9Var.R = System.currentTimeMillis();
                                lc9Var.B0 = false;
                                ((bib) lc9Var.a).f(new l79(this, (byte) 7), false);
                            }
                        } else {
                            ((bib) kc9Var).d();
                        }
                    }
                } else if (lc9Var.b()) {
                    return false;
                } else {
                    if (lc9Var.s0 && lc9Var.B0) {
                        lc9Var.A0 = false;
                        lc9Var.H0.e(true, 1.0f);
                        kk5 kk5Var = ((bib) lc9Var.a).a.U0;
                        kk5Var.a.t(ag6.M0(2131744256, null), true, true);
                        kk5Var.invalidate();
                        lc9Var.invalidate();
                    } else {
                        ((bib) lc9Var.a).c();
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
                    v4Var.j(ag6.M0(2131753084, null));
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
                            k2 = ag6.M0(2131751998, null);
                        } else {
                            k2 = a10.k(new StringBuilder(ag6.M0(2131751998, null)), ", ", str);
                        }
                        v4Var.j(k2);
                        return;
                    }
                    rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                    v4Var.h(rect);
                    if (TextUtils.isEmpty(str)) {
                        k = ag6.M0(2131747491, null);
                    } else {
                        k = a10.k(new StringBuilder(ag6.M0(2131747491, null)), ", ", str);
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
                lc9 lc9Var = (lc9) view;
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
                        float f = lc9Var.m0;
                        float f2 = M;
                        float f3 = lc9Var.k0;
                        rect.set((int) (f - f2), (int) (f3 - f2), (int) (f + f2), (int) (f3 + f2));
                        v4Var.h(rect);
                        v4Var.j(ag6.M0(2131754747, null));
                        if (lc9Var.v0 || lc9Var.b()) {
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
                    float f4 = lc9Var.j0;
                    float f5 = M2;
                    float f6 = lc9Var.k0;
                    rect.set((int) (f4 - f5), (int) (f6 - f5), (int) (f4 + f5), (int) (f6 + f5));
                    v4Var.h(rect);
                    if (lc9Var.b()) {
                        M02 = ag6.M0(2131745312, null);
                    } else if (lc9Var.s0) {
                        M02 = ag6.M0(2131754749, null);
                    } else if (lc9Var.p0) {
                        M02 = ag6.M0(2131754753, null);
                    } else {
                        M02 = ag6.M0(2131754742, null);
                    }
                    v4Var.j(M02);
                    accessibilityNodeInfo.setEnabled(!lc9Var.v0);
                    if (!lc9Var.v0) {
                        v4Var.b(s4.e);
                        return;
                    }
                    return;
                }
                int M3 = pl.M(22.0f);
                float f7 = lc9Var.l0;
                float f8 = M3;
                float f9 = lc9Var.k0;
                rect.set((int) (f7 - f8), (int) (f9 - f8), (int) (f7 + f8), (int) (f9 + f8));
                v4Var.h(rect);
                if (lc9Var.s0 && lc9Var.B0) {
                    M0 = ag6.M0(2131754841, null);
                } else {
                    M0 = ag6.M0(2131754908, null);
                }
                v4Var.j(M0);
                if (lc9Var.v0 || lc9Var.b()) {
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

    public bz0(lc9 lc9Var, lc9 lc9Var2) {
        super(lc9Var2);
        this.q = lc9Var;
        this.p = new Rect();
    }
}
