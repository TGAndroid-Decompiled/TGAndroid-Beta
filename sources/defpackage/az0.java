package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
public final class az0 extends n94 {
    public final byte o = 1;
    public final Rect p;
    public final View q;

    public az0(ez0 ez0Var, ez0 ez0Var2) {
        super(ez0Var2);
        this.q = ez0Var;
        this.p = new Rect();
    }

    @Override
    public final int g(float f, float f2) {
        byte b = this.o;
        View view = this.q;
        switch (b) {
            case 0:
                ez0 ez0Var = (ez0) view;
                ArrayList arrayList = ez0Var.S;
                if (ez0Var.W >= 0.5f) {
                    eg0 eg0Var = ez0Var.j0;
                    if (eg0Var != null && eg0Var.getBounds().contains((int) f, (int) f2)) {
                        return 1;
                    }
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        dz0 dz0Var = (dz0) arrayList.get(size);
                        float f3 = dz0Var.i;
                        RectF rectF = dz0Var.a;
                        if (Math.abs(f3) < 0.4f && rectF.contains(f, f2)) {
                            Rect bounds = dz0Var.d.l.getBounds();
                            if (!bounds.isEmpty() && bounds.contains((int) (f - rectF.left), (int) ((f2 - rectF.top) - ol.M(24.0f)))) {
                                return size + 2000;
                            }
                            return size + 1000;
                        }
                    }
                }
                return -1;
            default:
                db9 db9Var = (db9) view;
                if (Math.abs(f - db9Var.l0) <= ol.M(30.0f) && Math.abs(f2 - db9Var.k0) <= ol.M(30.0f) && !db9Var.b() && !db9Var.v0) {
                    return 0;
                }
                if (Math.abs(f - db9Var.m0) <= ol.M(30.0f) && Math.abs(f2 - db9Var.k0) <= ol.M(30.0f) && !db9Var.b() && !db9Var.v0) {
                    return 2;
                }
                if (Math.abs(f - db9Var.j0) <= ol.M(60.0f) && Math.abs(f2 - db9Var.k0) <= ol.M(60.0f)) {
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
                ez0 ez0Var = (ez0) view;
                ArrayList arrayList2 = ez0Var.S;
                if (ez0Var.W >= 0.5f) {
                    eg0 eg0Var = ez0Var.j0;
                    if (eg0Var != null && !eg0Var.getBounds().isEmpty()) {
                        arrayList.add(1);
                    }
                    for (int i = 0; i < arrayList2.size(); i++) {
                        dz0 dz0Var = (dz0) arrayList2.get(i);
                        if (Math.abs(dz0Var.i) < 0.4f && !dz0Var.a.isEmpty()) {
                            arrayList.add(Integer.valueOf(i + 1000));
                            if (!dz0Var.d.l.getBounds().isEmpty()) {
                                arrayList.add(Integer.valueOf(i + 2000));
                            }
                        }
                    }
                    return;
                }
                return;
            default:
                db9 db9Var = (db9) view;
                if (!db9Var.b() && !db9Var.v0) {
                    arrayList.add(0);
                }
                arrayList.add(1);
                if (!db9Var.b() && !db9Var.v0) {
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
                ez0 ez0Var = (ez0) view;
                ArrayList arrayList = ez0Var.S;
                if (i2 != 16) {
                    return false;
                }
                if (i == 1) {
                    wy0 wy0Var = ez0Var.a;
                    if (wy0Var != null) {
                        wy0Var.f();
                    }
                    ez0Var.a(false);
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
                    dz0 dz0Var = (dz0) arrayList.get(i3);
                    wy0 wy0Var2 = ez0Var.a;
                    if (z) {
                        if (wy0Var2 != null) {
                            wy0Var2.g(dz0Var.c, new y0(this, dz0Var, (byte) 10));
                        }
                    } else if (wy0Var2 != null) {
                        ez0Var.a(false);
                        dz0Var.getClass();
                        ez0Var.a.e(dz0Var.c);
                    }
                }
                return true;
            default:
                db9 db9Var = (db9) view;
                if (db9Var.a == null || db9Var.v0 || i2 != 16) {
                    return false;
                }
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2 || db9Var.b()) {
                            return false;
                        }
                        db9Var.d(180.0f);
                        ((ngb) db9Var.a).b();
                    } else if (db9Var.b()) {
                        ((ngb) db9Var.a).a();
                    } else if (db9Var.s0) {
                        db9Var.s0 = false;
                        db9Var.A0 = false;
                        db9Var.w0 = SystemClock.elapsedRealtime();
                        db9Var.v0 = true;
                        ((ngb) db9Var.a).e(false);
                        db9Var.invalidate();
                    } else {
                        boolean z2 = db9Var.p0;
                        cb9 cb9Var = db9Var.a;
                        if (z2) {
                            if (((ngb) cb9Var).a.Z()) {
                                db9Var.S = 0L;
                                db9Var.R = System.currentTimeMillis();
                                db9Var.B0 = false;
                                ((ngb) db9Var.a).f(new ta9(this, (byte) 2), false);
                            }
                        } else {
                            ((ngb) cb9Var).d();
                        }
                    }
                } else if (db9Var.b()) {
                    return false;
                } else {
                    if (db9Var.s0 && db9Var.B0) {
                        db9Var.A0 = false;
                        db9Var.H0.e(true, 1.0f);
                        ak5 ak5Var = ((ngb) db9Var.a).a.U0;
                        ak5Var.a.t(of6.M0(2131744301, null), true, true);
                        ak5Var.invalidate();
                        db9Var.invalidate();
                    } else {
                        ((ngb) db9Var.a).c();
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
                ez0 ez0Var = (ez0) view;
                ArrayList arrayList = ez0Var.S;
                v4Var.i("android.widget.Button");
                v4Var.b(s4.e);
                if (i == 1) {
                    eg0 eg0Var = ez0Var.j0;
                    if (eg0Var != null) {
                        rect.set(eg0Var.getBounds());
                    } else {
                        rect.set(0, 0, 1, 1);
                        v4Var.p(false);
                    }
                    v4Var.h(rect);
                    v4Var.j(of6.M0(2131753084, null));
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
                    dz0 dz0Var = (dz0) arrayList.get(i2);
                    vy0 vy0Var = dz0Var.c;
                    RectF rectF = dz0Var.a;
                    if (vy0Var != null && vy0Var.b() != null) {
                        str = dz0Var.c.b();
                    }
                    if (z) {
                        Rect bounds = dz0Var.d.l.getBounds();
                        rect.set((int) (rectF.left + bounds.left), (int) (rectF.top + ol.M(24.0f) + bounds.top), (int) (rectF.left + bounds.right), (int) (rectF.top + ol.M(24.0f) + bounds.bottom));
                        v4Var.h(rect);
                        if (TextUtils.isEmpty(str)) {
                            k2 = of6.M0(2131751998, null);
                        } else {
                            k2 = z00.k(new StringBuilder(of6.M0(2131751998, null)), ", ", str);
                        }
                        v4Var.j(k2);
                        return;
                    }
                    rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                    v4Var.h(rect);
                    if (TextUtils.isEmpty(str)) {
                        k = of6.M0(2131747531, null);
                    } else {
                        k = z00.k(new StringBuilder(of6.M0(2131747531, null)), ", ", str);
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
                db9 db9Var = (db9) view;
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
                        int M = ol.M(22.0f);
                        float f = db9Var.m0;
                        float f2 = M;
                        float f3 = db9Var.k0;
                        rect.set((int) (f - f2), (int) (f3 - f2), (int) (f + f2), (int) (f3 + f2));
                        v4Var.h(rect);
                        v4Var.j(of6.M0(2131754747, null));
                        if (db9Var.v0 || db9Var.b()) {
                            z2 = false;
                        }
                        accessibilityNodeInfo.setEnabled(z2);
                        if (z2) {
                            v4Var.b(s4.e);
                            return;
                        }
                        return;
                    }
                    int M2 = ol.M(40.0f);
                    float f4 = db9Var.j0;
                    float f5 = M2;
                    float f6 = db9Var.k0;
                    rect.set((int) (f4 - f5), (int) (f6 - f5), (int) (f4 + f5), (int) (f6 + f5));
                    v4Var.h(rect);
                    if (db9Var.b()) {
                        M02 = of6.M0(2131745355, null);
                    } else if (db9Var.s0) {
                        M02 = of6.M0(2131754749, null);
                    } else if (db9Var.p0) {
                        M02 = of6.M0(2131754753, null);
                    } else {
                        M02 = of6.M0(2131754742, null);
                    }
                    v4Var.j(M02);
                    accessibilityNodeInfo.setEnabled(!db9Var.v0);
                    if (!db9Var.v0) {
                        v4Var.b(s4.e);
                        return;
                    }
                    return;
                }
                int M3 = ol.M(22.0f);
                float f7 = db9Var.l0;
                float f8 = M3;
                float f9 = db9Var.k0;
                rect.set((int) (f7 - f8), (int) (f9 - f8), (int) (f7 + f8), (int) (f9 + f8));
                v4Var.h(rect);
                if (db9Var.s0 && db9Var.B0) {
                    M0 = of6.M0(2131754841, null);
                } else {
                    M0 = of6.M0(2131754908, null);
                }
                v4Var.j(M0);
                if (db9Var.v0 || db9Var.b()) {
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

    public az0(db9 db9Var, db9 db9Var2) {
        super(db9Var2);
        this.q = db9Var;
        this.p = new Rect();
    }
}
