package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
public final class gz0 extends r94 {
    public final byte o = 0;
    public final Rect p;
    public final View q;

    public gz0(kz0 kz0Var, kz0 kz0Var2) {
        super(kz0Var2);
        this.q = kz0Var;
        this.p = new Rect();
    }

    @Override
    public final int g(float f, float f2) {
        byte b = this.o;
        View view = this.q;
        switch (b) {
            case 0:
                kz0 kz0Var = (kz0) view;
                ArrayList arrayList = kz0Var.S;
                if (kz0Var.W >= 0.5f) {
                    kg0 kg0Var = kz0Var.j0;
                    if (kg0Var != null && kg0Var.getBounds().contains((int) f, (int) f2)) {
                        return 1;
                    }
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        jz0 jz0Var = (jz0) arrayList.get(size);
                        float f3 = jz0Var.i;
                        RectF rectF = jz0Var.a;
                        if (Math.abs(f3) < 0.4f && rectF.contains(f, f2)) {
                            Rect bounds = jz0Var.d.l.getBounds();
                            if (!bounds.isEmpty() && bounds.contains((int) (f - rectF.left), (int) ((f2 - rectF.top) - ul.M(24.0f)))) {
                                return size + 2000;
                            }
                            return size + 1000;
                        }
                    }
                }
                return -1;
            default:
                uc9 uc9Var = (uc9) view;
                if (Math.abs(f - uc9Var.l0) <= ul.M(30.0f) && Math.abs(f2 - uc9Var.k0) <= ul.M(30.0f) && !uc9Var.b() && !uc9Var.v0) {
                    return 0;
                }
                if (Math.abs(f - uc9Var.m0) <= ul.M(30.0f) && Math.abs(f2 - uc9Var.k0) <= ul.M(30.0f) && !uc9Var.b() && !uc9Var.v0) {
                    return 2;
                }
                if (Math.abs(f - uc9Var.j0) <= ul.M(60.0f) && Math.abs(f2 - uc9Var.k0) <= ul.M(60.0f)) {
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
                kz0 kz0Var = (kz0) view;
                ArrayList arrayList2 = kz0Var.S;
                if (kz0Var.W >= 0.5f) {
                    kg0 kg0Var = kz0Var.j0;
                    if (kg0Var != null && !kg0Var.getBounds().isEmpty()) {
                        arrayList.add(1);
                    }
                    for (int i = 0; i < arrayList2.size(); i++) {
                        jz0 jz0Var = (jz0) arrayList2.get(i);
                        if (Math.abs(jz0Var.i) < 0.4f && !jz0Var.a.isEmpty()) {
                            arrayList.add(Integer.valueOf(i + 1000));
                            if (!jz0Var.d.l.getBounds().isEmpty()) {
                                arrayList.add(Integer.valueOf(i + 2000));
                            }
                        }
                    }
                    return;
                }
                return;
            default:
                uc9 uc9Var = (uc9) view;
                if (!uc9Var.b() && !uc9Var.v0) {
                    arrayList.add(0);
                }
                arrayList.add(1);
                if (!uc9Var.b() && !uc9Var.v0) {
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
                kz0 kz0Var = (kz0) view;
                ArrayList arrayList = kz0Var.S;
                if (i2 != 16) {
                    return false;
                }
                if (i == 1) {
                    cz0 cz0Var = kz0Var.a;
                    if (cz0Var != null) {
                        cz0Var.f();
                    }
                    kz0Var.a(false);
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
                    jz0 jz0Var = (jz0) arrayList.get(i3);
                    cz0 cz0Var2 = kz0Var.a;
                    if (z) {
                        if (cz0Var2 != null) {
                            cz0Var2.g(jz0Var.c, new y0(this, jz0Var, (byte) 10));
                        }
                    } else if (cz0Var2 != null) {
                        kz0Var.a(false);
                        jz0Var.getClass();
                        kz0Var.a.e(jz0Var.c);
                    }
                }
                return true;
            default:
                uc9 uc9Var = (uc9) view;
                if (uc9Var.a == null || uc9Var.v0 || i2 != 16) {
                    return false;
                }
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2 || uc9Var.b()) {
                            return false;
                        }
                        uc9Var.d(180.0f);
                        ((kib) uc9Var.a).b();
                    } else if (uc9Var.b()) {
                        ((kib) uc9Var.a).a();
                    } else if (uc9Var.s0) {
                        uc9Var.s0 = false;
                        uc9Var.A0 = false;
                        uc9Var.w0 = SystemClock.elapsedRealtime();
                        uc9Var.v0 = true;
                        ((kib) uc9Var.a).e(false);
                        uc9Var.invalidate();
                    } else {
                        boolean z2 = uc9Var.p0;
                        tc9 tc9Var = uc9Var.a;
                        if (z2) {
                            if (((kib) tc9Var).a.Z()) {
                                uc9Var.S = 0L;
                                uc9Var.R = System.currentTimeMillis();
                                uc9Var.B0 = false;
                                ((kib) uc9Var.a).f(new u79(this, (byte) 7), false);
                            }
                        } else {
                            ((kib) tc9Var).d();
                        }
                    }
                } else if (uc9Var.b()) {
                    return false;
                } else {
                    if (uc9Var.s0 && uc9Var.B0) {
                        uc9Var.A0 = false;
                        uc9Var.H0.e(true, 1.0f);
                        qk5 qk5Var = ((kib) uc9Var.a).a.U0;
                        qk5Var.a.t(fg6.M0(2131744257, null), true, true);
                        qk5Var.invalidate();
                        uc9Var.invalidate();
                    } else {
                        ((kib) uc9Var.a).c();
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
                kz0 kz0Var = (kz0) view;
                ArrayList arrayList = kz0Var.S;
                v4Var.i("android.widget.Button");
                v4Var.b(s4.e);
                if (i == 1) {
                    kg0 kg0Var = kz0Var.j0;
                    if (kg0Var != null) {
                        rect.set(kg0Var.getBounds());
                    } else {
                        rect.set(0, 0, 1, 1);
                        v4Var.p(false);
                    }
                    v4Var.h(rect);
                    v4Var.j(fg6.M0(2131753085, null));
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
                    jz0 jz0Var = (jz0) arrayList.get(i2);
                    bz0 bz0Var = jz0Var.c;
                    RectF rectF = jz0Var.a;
                    if (bz0Var != null && bz0Var.b() != null) {
                        str = jz0Var.c.b();
                    }
                    if (z) {
                        Rect bounds = jz0Var.d.l.getBounds();
                        rect.set((int) (rectF.left + bounds.left), (int) (rectF.top + ul.M(24.0f) + bounds.top), (int) (rectF.left + bounds.right), (int) (rectF.top + ul.M(24.0f) + bounds.bottom));
                        v4Var.h(rect);
                        if (TextUtils.isEmpty(str)) {
                            k2 = fg6.M0(2131751999, null);
                        } else {
                            k2 = f10.k(new StringBuilder(fg6.M0(2131751999, null)), ", ", str);
                        }
                        v4Var.j(k2);
                        return;
                    }
                    rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                    v4Var.h(rect);
                    if (TextUtils.isEmpty(str)) {
                        k = fg6.M0(2131747492, null);
                    } else {
                        k = f10.k(new StringBuilder(fg6.M0(2131747492, null)), ", ", str);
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
                uc9 uc9Var = (uc9) view;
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
                        int M = ul.M(22.0f);
                        float f = uc9Var.m0;
                        float f2 = M;
                        float f3 = uc9Var.k0;
                        rect.set((int) (f - f2), (int) (f3 - f2), (int) (f + f2), (int) (f3 + f2));
                        v4Var.h(rect);
                        v4Var.j(fg6.M0(2131754747, null));
                        if (uc9Var.v0 || uc9Var.b()) {
                            z2 = false;
                        }
                        accessibilityNodeInfo.setEnabled(z2);
                        if (z2) {
                            v4Var.b(s4.e);
                            return;
                        }
                        return;
                    }
                    int M2 = ul.M(40.0f);
                    float f4 = uc9Var.j0;
                    float f5 = M2;
                    float f6 = uc9Var.k0;
                    rect.set((int) (f4 - f5), (int) (f6 - f5), (int) (f4 + f5), (int) (f6 + f5));
                    v4Var.h(rect);
                    if (uc9Var.b()) {
                        M02 = fg6.M0(2131745313, null);
                    } else if (uc9Var.s0) {
                        M02 = fg6.M0(2131754749, null);
                    } else if (uc9Var.p0) {
                        M02 = fg6.M0(2131754753, null);
                    } else {
                        M02 = fg6.M0(2131754742, null);
                    }
                    v4Var.j(M02);
                    accessibilityNodeInfo.setEnabled(!uc9Var.v0);
                    if (!uc9Var.v0) {
                        v4Var.b(s4.e);
                        return;
                    }
                    return;
                }
                int M3 = ul.M(22.0f);
                float f7 = uc9Var.l0;
                float f8 = M3;
                float f9 = uc9Var.k0;
                rect.set((int) (f7 - f8), (int) (f9 - f8), (int) (f7 + f8), (int) (f9 + f8));
                v4Var.h(rect);
                if (uc9Var.s0 && uc9Var.B0) {
                    M0 = fg6.M0(2131754841, null);
                } else {
                    M0 = fg6.M0(2131754908, null);
                }
                v4Var.j(M0);
                if (uc9Var.v0 || uc9Var.b()) {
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

    public gz0(uc9 uc9Var, uc9 uc9Var2) {
        super(uc9Var2);
        this.q = uc9Var;
        this.p = new Rect();
    }
}
