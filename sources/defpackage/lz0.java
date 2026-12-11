package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
public final class lz0 extends u94 {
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
                    pg0 pg0Var = pz0Var.j0;
                    if (pg0Var != null && pg0Var.getBounds().contains((int) f, (int) f2)) {
                        return 1;
                    }
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        oz0 oz0Var = (oz0) arrayList.get(size);
                        float f3 = oz0Var.i;
                        RectF rectF = oz0Var.a;
                        if (Math.abs(f3) < 0.4f && rectF.contains(f, f2)) {
                            Rect bounds = oz0Var.d.l.getBounds();
                            if (!bounds.isEmpty() && bounds.contains((int) (f - rectF.left), (int) ((f2 - rectF.top) - am.M(24.0f)))) {
                                return size + 2000;
                            }
                            return size + 1000;
                        }
                    }
                }
                return -1;
            default:
                qd9 qd9Var = (qd9) view;
                if (Math.abs(f - qd9Var.l0) <= am.M(30.0f) && Math.abs(f2 - qd9Var.k0) <= am.M(30.0f) && !qd9Var.b() && !qd9Var.v0) {
                    return 0;
                }
                if (Math.abs(f - qd9Var.m0) <= am.M(30.0f) && Math.abs(f2 - qd9Var.k0) <= am.M(30.0f) && !qd9Var.b() && !qd9Var.v0) {
                    return 2;
                }
                if (Math.abs(f - qd9Var.j0) <= am.M(60.0f) && Math.abs(f2 - qd9Var.k0) <= am.M(60.0f)) {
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
                    pg0 pg0Var = pz0Var.j0;
                    if (pg0Var != null && !pg0Var.getBounds().isEmpty()) {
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
                qd9 qd9Var = (qd9) view;
                if (!qd9Var.b() && !qd9Var.v0) {
                    arrayList.add(0);
                }
                arrayList.add(1);
                if (!qd9Var.b() && !qd9Var.v0) {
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
                qd9 qd9Var = (qd9) view;
                if (qd9Var.a == null || qd9Var.v0 || i2 != 16) {
                    return false;
                }
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2 || qd9Var.b()) {
                            return false;
                        }
                        qd9Var.d(180.0f);
                        ((bjb) qd9Var.a).b();
                    } else if (qd9Var.b()) {
                        ((bjb) qd9Var.a).a();
                    } else if (qd9Var.s0) {
                        qd9Var.s0 = false;
                        qd9Var.A0 = false;
                        qd9Var.w0 = SystemClock.elapsedRealtime();
                        qd9Var.v0 = true;
                        ((bjb) qd9Var.a).e(false);
                        qd9Var.invalidate();
                    } else {
                        boolean z2 = qd9Var.p0;
                        pd9 pd9Var = qd9Var.a;
                        if (z2) {
                            if (((bjb) pd9Var).a.Z()) {
                                qd9Var.S = 0L;
                                qd9Var.R = System.currentTimeMillis();
                                qd9Var.B0 = false;
                                ((bjb) qd9Var.a).f(new b59(this, (byte) 10), false);
                            }
                        } else {
                            ((bjb) pd9Var).d();
                        }
                    }
                } else if (qd9Var.b()) {
                    return false;
                } else {
                    if (qd9Var.s0 && qd9Var.B0) {
                        qd9Var.A0 = false;
                        qd9Var.H0.e(true, 1.0f);
                        tl5 tl5Var = ((bjb) qd9Var.a).a.U0;
                        tl5Var.a.t(jh6.M0(2131744234, null), true, true);
                        tl5Var.invalidate();
                        qd9Var.invalidate();
                    } else {
                        ((bjb) qd9Var.a).c();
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
                pz0 pz0Var = (pz0) view;
                ArrayList arrayList = pz0Var.S;
                v4Var.i("android.widget.Button");
                v4Var.b(s4.e);
                if (i == 1) {
                    pg0 pg0Var = pz0Var.j0;
                    if (pg0Var != null) {
                        rect.set(pg0Var.getBounds());
                    } else {
                        rect.set(0, 0, 1, 1);
                        v4Var.p(false);
                    }
                    v4Var.h(rect);
                    v4Var.j(jh6.M0(2131753086, null));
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
                        rect.set((int) (rectF.left + bounds.left), (int) (rectF.top + am.M(24.0f) + bounds.top), (int) (rectF.left + bounds.right), (int) (rectF.top + am.M(24.0f) + bounds.bottom));
                        v4Var.h(rect);
                        if (TextUtils.isEmpty(str)) {
                            k2 = jh6.M0(2131752000, null);
                        } else {
                            k2 = j10.k(new StringBuilder(jh6.M0(2131752000, null)), ", ", str);
                        }
                        v4Var.j(k2);
                        return;
                    }
                    rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                    v4Var.h(rect);
                    if (TextUtils.isEmpty(str)) {
                        k = jh6.M0(2131747475, null);
                    } else {
                        k = j10.k(new StringBuilder(jh6.M0(2131747475, null)), ", ", str);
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
                qd9 qd9Var = (qd9) view;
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
                        int M = am.M(22.0f);
                        float f = qd9Var.m0;
                        float f2 = M;
                        float f3 = qd9Var.k0;
                        rect.set((int) (f - f2), (int) (f3 - f2), (int) (f + f2), (int) (f3 + f2));
                        v4Var.h(rect);
                        v4Var.j(jh6.M0(2131754747, null));
                        if (qd9Var.v0 || qd9Var.b()) {
                            z2 = false;
                        }
                        accessibilityNodeInfo.setEnabled(z2);
                        if (z2) {
                            v4Var.b(s4.e);
                            return;
                        }
                        return;
                    }
                    int M2 = am.M(40.0f);
                    float f4 = qd9Var.j0;
                    float f5 = M2;
                    float f6 = qd9Var.k0;
                    rect.set((int) (f4 - f5), (int) (f6 - f5), (int) (f4 + f5), (int) (f6 + f5));
                    v4Var.h(rect);
                    if (qd9Var.b()) {
                        M02 = jh6.M0(2131745290, null);
                    } else if (qd9Var.s0) {
                        M02 = jh6.M0(2131754749, null);
                    } else if (qd9Var.p0) {
                        M02 = jh6.M0(2131754753, null);
                    } else {
                        M02 = jh6.M0(2131754742, null);
                    }
                    v4Var.j(M02);
                    accessibilityNodeInfo.setEnabled(!qd9Var.v0);
                    if (!qd9Var.v0) {
                        v4Var.b(s4.e);
                        return;
                    }
                    return;
                }
                int M3 = am.M(22.0f);
                float f7 = qd9Var.l0;
                float f8 = M3;
                float f9 = qd9Var.k0;
                rect.set((int) (f7 - f8), (int) (f9 - f8), (int) (f7 + f8), (int) (f9 + f8));
                v4Var.h(rect);
                if (qd9Var.s0 && qd9Var.B0) {
                    M0 = jh6.M0(2131754841, null);
                } else {
                    M0 = jh6.M0(2131754908, null);
                }
                v4Var.j(M0);
                if (qd9Var.v0 || qd9Var.b()) {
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

    public lz0(qd9 qd9Var, qd9 qd9Var2) {
        super(qd9Var2);
        this.q = qd9Var;
        this.p = new Rect();
    }
}
