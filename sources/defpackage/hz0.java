package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
public final class hz0 extends ia4 {
    public final byte o = 0;
    public final Rect p;
    public final View q;

    public hz0(lz0 lz0Var, lz0 lz0Var2) {
        super(lz0Var2);
        this.q = lz0Var;
        this.p = new Rect();
    }

    @Override
    public final int g(float f, float f2) {
        byte b = this.o;
        View view = this.q;
        switch (b) {
            case 0:
                lz0 lz0Var = (lz0) view;
                ArrayList arrayList = lz0Var.S;
                if (lz0Var.W >= 0.5f) {
                    tx9 tx9Var = lz0Var.j0;
                    if (tx9Var != null && tx9Var.getBounds().contains((int) f, (int) f2)) {
                        return 1;
                    }
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        kz0 kz0Var = (kz0) arrayList.get(size);
                        float f3 = kz0Var.i;
                        RectF rectF = kz0Var.a;
                        if (Math.abs(f3) < 0.4f && rectF.contains(f, f2)) {
                            Rect bounds = kz0Var.d.l.getBounds();
                            if (!bounds.isEmpty() && bounds.contains((int) (f - rectF.left), (int) ((f2 - rectF.top) - bm.M(24.0f)))) {
                                return size + 2000;
                            }
                            return size + 1000;
                        }
                    }
                }
                return -1;
            default:
                tg9 tg9Var = (tg9) view;
                if (Math.abs(f - tg9Var.l0) <= bm.M(30.0f) && Math.abs(f2 - tg9Var.k0) <= bm.M(30.0f) && !tg9Var.b() && !tg9Var.v0) {
                    return 0;
                }
                if (Math.abs(f - tg9Var.m0) <= bm.M(30.0f) && Math.abs(f2 - tg9Var.k0) <= bm.M(30.0f) && !tg9Var.b() && !tg9Var.v0) {
                    return 2;
                }
                if (Math.abs(f - tg9Var.j0) <= bm.M(60.0f) && Math.abs(f2 - tg9Var.k0) <= bm.M(60.0f)) {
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
                lz0 lz0Var = (lz0) view;
                ArrayList arrayList2 = lz0Var.S;
                if (lz0Var.W >= 0.5f) {
                    tx9 tx9Var = lz0Var.j0;
                    if (tx9Var != null && !tx9Var.getBounds().isEmpty()) {
                        arrayList.add(1);
                    }
                    for (int i = 0; i < arrayList2.size(); i++) {
                        kz0 kz0Var = (kz0) arrayList2.get(i);
                        if (Math.abs(kz0Var.i) < 0.4f && !kz0Var.a.isEmpty()) {
                            arrayList.add(Integer.valueOf(i + 1000));
                            if (!kz0Var.d.l.getBounds().isEmpty()) {
                                arrayList.add(Integer.valueOf(i + 2000));
                            }
                        }
                    }
                    return;
                }
                return;
            default:
                tg9 tg9Var = (tg9) view;
                if (!tg9Var.b() && !tg9Var.v0) {
                    arrayList.add(0);
                }
                arrayList.add(1);
                if (!tg9Var.b() && !tg9Var.v0) {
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
                lz0 lz0Var = (lz0) view;
                ArrayList arrayList = lz0Var.S;
                if (i2 != 16) {
                    return false;
                }
                if (i == 1) {
                    dz0 dz0Var = lz0Var.a;
                    if (dz0Var != null) {
                        dz0Var.f();
                    }
                    lz0Var.a(false);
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
                    kz0 kz0Var = (kz0) arrayList.get(i3);
                    dz0 dz0Var2 = lz0Var.a;
                    if (z) {
                        if (dz0Var2 != null) {
                            dz0Var2.g(kz0Var.c, new y0(this, kz0Var, (byte) 11));
                        }
                    } else if (dz0Var2 != null) {
                        lz0Var.a(false);
                        kz0Var.getClass();
                        lz0Var.a.e(kz0Var.c);
                    }
                }
                return true;
            default:
                tg9 tg9Var = (tg9) view;
                if (tg9Var.a == null || tg9Var.v0 || i2 != 16) {
                    return false;
                }
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2 || tg9Var.b()) {
                            return false;
                        }
                        tg9Var.d(180.0f);
                        ((xmb) tg9Var.a).b();
                    } else if (tg9Var.b()) {
                        ((xmb) tg9Var.a).a();
                    } else if (tg9Var.s0) {
                        tg9Var.s0 = false;
                        tg9Var.A0 = false;
                        tg9Var.w0 = SystemClock.elapsedRealtime();
                        tg9Var.v0 = true;
                        ((xmb) tg9Var.a).e(false);
                        tg9Var.invalidate();
                    } else {
                        boolean z2 = tg9Var.p0;
                        sg9 sg9Var = tg9Var.a;
                        if (z2) {
                            if (((xmb) sg9Var).a.Z()) {
                                tg9Var.S = 0L;
                                tg9Var.R = System.currentTimeMillis();
                                tg9Var.B0 = false;
                                ((xmb) tg9Var.a).f(new j69(this, (byte) 11), false);
                            }
                        } else {
                            ((xmb) sg9Var).d();
                        }
                    }
                } else if (tg9Var.b()) {
                    return false;
                } else {
                    if (tg9Var.s0 && tg9Var.B0) {
                        tg9Var.A0 = false;
                        tg9Var.H0.f(true, 1.0f);
                        en5 en5Var = ((xmb) tg9Var.a).a.U0;
                        en5Var.a.t(wi6.M0(2131744139, null), true, true);
                        en5Var.invalidate();
                        tg9Var.invalidate();
                    } else {
                        ((xmb) tg9Var.a).c();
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
                lz0 lz0Var = (lz0) view;
                ArrayList arrayList = lz0Var.S;
                v4Var.i("android.widget.Button");
                v4Var.b(s4.e);
                if (i == 1) {
                    tx9 tx9Var = lz0Var.j0;
                    if (tx9Var != null) {
                        rect.set(tx9Var.getBounds());
                    } else {
                        rect.set(0, 0, 1, 1);
                        v4Var.p(false);
                    }
                    v4Var.h(rect);
                    v4Var.j(wi6.M0(2131753086, null));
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
                    kz0 kz0Var = (kz0) arrayList.get(i2);
                    cz0 cz0Var = kz0Var.c;
                    RectF rectF = kz0Var.a;
                    if (cz0Var != null && cz0Var.b() != null) {
                        str = kz0Var.c.b();
                    }
                    if (z) {
                        Rect bounds = kz0Var.d.l.getBounds();
                        rect.set((int) (rectF.left + bounds.left), (int) (rectF.top + bm.M(24.0f) + bounds.top), (int) (rectF.left + bounds.right), (int) (rectF.top + bm.M(24.0f) + bounds.bottom));
                        v4Var.h(rect);
                        if (TextUtils.isEmpty(str)) {
                            l2 = wi6.M0(2131751997, null);
                        } else {
                            l2 = o40.l(new StringBuilder(wi6.M0(2131751997, null)), ", ", str);
                        }
                        v4Var.j(l2);
                        return;
                    }
                    rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                    v4Var.h(rect);
                    if (TextUtils.isEmpty(str)) {
                        l = wi6.M0(2131747410, null);
                    } else {
                        l = o40.l(new StringBuilder(wi6.M0(2131747410, null)), ", ", str);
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
                tg9 tg9Var = (tg9) view;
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
                        float f = tg9Var.m0;
                        float f2 = M;
                        float f3 = tg9Var.k0;
                        rect.set((int) (f - f2), (int) (f3 - f2), (int) (f + f2), (int) (f3 + f2));
                        v4Var.h(rect);
                        v4Var.j(wi6.M0(2131754747, null));
                        if (tg9Var.v0 || tg9Var.b()) {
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
                    float f4 = tg9Var.j0;
                    float f5 = M2;
                    float f6 = tg9Var.k0;
                    rect.set((int) (f4 - f5), (int) (f6 - f5), (int) (f4 + f5), (int) (f6 + f5));
                    v4Var.h(rect);
                    if (tg9Var.b()) {
                        M02 = wi6.M0(2131745224, null);
                    } else if (tg9Var.s0) {
                        M02 = wi6.M0(2131754749, null);
                    } else if (tg9Var.p0) {
                        M02 = wi6.M0(2131754753, null);
                    } else {
                        M02 = wi6.M0(2131754742, null);
                    }
                    v4Var.j(M02);
                    accessibilityNodeInfo.setEnabled(!tg9Var.v0);
                    if (!tg9Var.v0) {
                        v4Var.b(s4.e);
                        return;
                    }
                    return;
                }
                int M3 = bm.M(22.0f);
                float f7 = tg9Var.l0;
                float f8 = M3;
                float f9 = tg9Var.k0;
                rect.set((int) (f7 - f8), (int) (f9 - f8), (int) (f7 + f8), (int) (f9 + f8));
                v4Var.h(rect);
                if (tg9Var.s0 && tg9Var.B0) {
                    M0 = wi6.M0(2131754841, null);
                } else {
                    M0 = wi6.M0(2131754908, null);
                }
                v4Var.j(M0);
                if (tg9Var.v0 || tg9Var.b()) {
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

    public hz0(tg9 tg9Var, tg9 tg9Var2) {
        super(tg9Var2);
        this.q = tg9Var;
        this.p = new Rect();
    }
}
