package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
public final class cz0 extends p84 {
    public final byte o = 0;
    public final Rect p;
    public final View q;

    public cz0(gz0 gz0Var, gz0 gz0Var2) {
        super(gz0Var2);
        this.q = gz0Var;
        this.p = new Rect();
    }

    @Override
    public final int g(float f, float f2) {
        byte b = this.o;
        View view = this.q;
        switch (b) {
            case 0:
                gz0 gz0Var = (gz0) view;
                ArrayList arrayList = gz0Var.S;
                if (gz0Var.W >= 0.5f) {
                    hg0 hg0Var = gz0Var.j0;
                    if (hg0Var != null && hg0Var.getBounds().contains((int) f, (int) f2)) {
                        return 1;
                    }
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        fz0 fz0Var = (fz0) arrayList.get(size);
                        float f3 = fz0Var.i;
                        RectF rectF = fz0Var.a;
                        if (Math.abs(f3) < 0.4f && rectF.contains(f, f2)) {
                            Rect bounds = fz0Var.d.l.getBounds();
                            if (!bounds.isEmpty() && bounds.contains((int) (f - rectF.left), (int) ((f2 - rectF.top) - hm.L(24.0f)))) {
                                return size + 2000;
                            }
                            return size + 1000;
                        }
                    }
                }
                return -1;
            default:
                k89 k89Var = (k89) view;
                if (Math.abs(f - k89Var.l0) <= hm.L(30.0f) && Math.abs(f2 - k89Var.k0) <= hm.L(30.0f) && !k89Var.b() && !k89Var.v0) {
                    return 0;
                }
                if (Math.abs(f - k89Var.m0) <= hm.L(30.0f) && Math.abs(f2 - k89Var.k0) <= hm.L(30.0f) && !k89Var.b() && !k89Var.v0) {
                    return 2;
                }
                if (Math.abs(f - k89Var.j0) <= hm.L(60.0f) && Math.abs(f2 - k89Var.k0) <= hm.L(60.0f)) {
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
                gz0 gz0Var = (gz0) view;
                ArrayList arrayList2 = gz0Var.S;
                if (gz0Var.W >= 0.5f) {
                    hg0 hg0Var = gz0Var.j0;
                    if (hg0Var != null && !hg0Var.getBounds().isEmpty()) {
                        arrayList.add(1);
                    }
                    for (int i = 0; i < arrayList2.size(); i++) {
                        fz0 fz0Var = (fz0) arrayList2.get(i);
                        if (Math.abs(fz0Var.i) < 0.4f && !fz0Var.a.isEmpty()) {
                            arrayList.add(Integer.valueOf(i + 1000));
                            if (!fz0Var.d.l.getBounds().isEmpty()) {
                                arrayList.add(Integer.valueOf(i + 2000));
                            }
                        }
                    }
                    return;
                }
                return;
            default:
                k89 k89Var = (k89) view;
                if (!k89Var.b() && !k89Var.v0) {
                    arrayList.add(0);
                }
                arrayList.add(1);
                if (!k89Var.b() && !k89Var.v0) {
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
                gz0 gz0Var = (gz0) view;
                ArrayList arrayList = gz0Var.S;
                if (i2 == 16) {
                    if (i == 1) {
                        yy0 yy0Var = gz0Var.a;
                        if (yy0Var != null) {
                            yy0Var.f();
                        }
                        gz0Var.a(false);
                        return true;
                    }
                    if (i >= 2000) {
                        i3 = i - 2000;
                        z = true;
                    } else if (i >= 1000) {
                        i3 = i - 1000;
                        z = false;
                    }
                    if (i3 >= 0 && i3 < arrayList.size()) {
                        fz0 fz0Var = (fz0) arrayList.get(i3);
                        yy0 yy0Var2 = gz0Var.a;
                        if (z) {
                            if (yy0Var2 == null) {
                                return true;
                            }
                            yy0Var2.g(fz0Var.c, new y0(this, fz0Var, (byte) 11));
                            return true;
                        } else if (yy0Var2 == null) {
                            return true;
                        } else {
                            gz0Var.a(false);
                            fz0Var.getClass();
                            gz0Var.a.e(fz0Var.c);
                            return true;
                        }
                    }
                }
                return false;
            default:
                k89 k89Var = (k89) view;
                if (k89Var.a != null && !k89Var.v0 && i2 == 16) {
                    if (i != 0) {
                        if (i != 1) {
                            if (i == 2 && !k89Var.b()) {
                                k89Var.d(180.0f);
                                ((sdb) k89Var.a).b();
                                return true;
                            }
                        } else if (k89Var.b()) {
                            ((sdb) k89Var.a).a();
                            return true;
                        } else if (k89Var.s0) {
                            k89Var.s0 = false;
                            k89Var.A0 = false;
                            k89Var.w0 = SystemClock.elapsedRealtime();
                            k89Var.v0 = true;
                            ((sdb) k89Var.a).e(false);
                            k89Var.invalidate();
                            return true;
                        } else {
                            boolean z2 = k89Var.p0;
                            i89 i89Var = k89Var.a;
                            if (z2) {
                                if (!((sdb) i89Var).a.Z()) {
                                    return true;
                                }
                                k89Var.S = 0L;
                                k89Var.R = System.currentTimeMillis();
                                k89Var.B0 = false;
                                ((sdb) k89Var.a).f(new j89(this, (byte) 0), false);
                                return true;
                            }
                            ((sdb) i89Var).d();
                            return true;
                        }
                    } else if (!k89Var.b()) {
                        if (k89Var.s0 && k89Var.B0) {
                            k89Var.A0 = false;
                            k89Var.H0.e(true, 1.0f);
                            ai5 ai5Var = ((sdb) k89Var.a).a.U0;
                            ai5Var.a.t(nd6.M0(2131744283, null), true, true);
                            ai5Var.invalidate();
                            k89Var.invalidate();
                            return true;
                        }
                        ((sdb) k89Var.a).c();
                        return true;
                    }
                }
                return false;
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
                gz0 gz0Var = (gz0) view;
                ArrayList arrayList = gz0Var.S;
                v4Var.i("android.widget.Button");
                v4Var.b(s4.e);
                if (i == 1) {
                    hg0 hg0Var = gz0Var.j0;
                    if (hg0Var != null) {
                        rect.set(hg0Var.getBounds());
                    } else {
                        rect.set(0, 0, 1, 1);
                        v4Var.p(false);
                    }
                    v4Var.h(rect);
                    v4Var.j(nd6.M0(2131753060, null));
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
                    fz0 fz0Var = (fz0) arrayList.get(i2);
                    xy0 xy0Var = fz0Var.c;
                    RectF rectF = fz0Var.a;
                    if (xy0Var != null && xy0Var.b() != null) {
                        str = fz0Var.c.b();
                    }
                    if (z) {
                        Rect bounds = fz0Var.d.l.getBounds();
                        rect.set((int) (rectF.left + bounds.left), (int) (rectF.top + hm.L(24.0f) + bounds.top), (int) (rectF.left + bounds.right), (int) (rectF.top + hm.L(24.0f) + bounds.bottom));
                        v4Var.h(rect);
                        if (TextUtils.isEmpty(str)) {
                            k2 = nd6.M0(2131751974, null);
                        } else {
                            k2 = b10.k(new StringBuilder(nd6.M0(2131751974, null)), ", ", str);
                        }
                        v4Var.j(k2);
                        return;
                    }
                    rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                    v4Var.h(rect);
                    if (TextUtils.isEmpty(str)) {
                        k = nd6.M0(2131747512, null);
                    } else {
                        k = b10.k(new StringBuilder(nd6.M0(2131747512, null)), ", ", str);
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
                k89 k89Var = (k89) view;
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
                        int L = hm.L(22.0f);
                        float f = k89Var.m0;
                        float f2 = L;
                        float f3 = k89Var.k0;
                        rect.set((int) (f - f2), (int) (f3 - f2), (int) (f + f2), (int) (f3 + f2));
                        v4Var.h(rect);
                        v4Var.j(nd6.M0(2131754747, null));
                        if (k89Var.v0 || k89Var.b()) {
                            z2 = false;
                        }
                        accessibilityNodeInfo.setEnabled(z2);
                        if (z2) {
                            v4Var.b(s4.e);
                            return;
                        }
                        return;
                    }
                    int L2 = hm.L(40.0f);
                    float f4 = k89Var.j0;
                    float f5 = L2;
                    float f6 = k89Var.k0;
                    rect.set((int) (f4 - f5), (int) (f6 - f5), (int) (f4 + f5), (int) (f6 + f5));
                    v4Var.h(rect);
                    if (k89Var.b()) {
                        M02 = nd6.M0(2131745336, null);
                    } else if (k89Var.s0) {
                        M02 = nd6.M0(2131754749, null);
                    } else if (k89Var.p0) {
                        M02 = nd6.M0(2131754753, null);
                    } else {
                        M02 = nd6.M0(2131754742, null);
                    }
                    v4Var.j(M02);
                    accessibilityNodeInfo.setEnabled(!k89Var.v0);
                    if (!k89Var.v0) {
                        v4Var.b(s4.e);
                        return;
                    }
                    return;
                }
                int L3 = hm.L(22.0f);
                float f7 = k89Var.l0;
                float f8 = L3;
                float f9 = k89Var.k0;
                rect.set((int) (f7 - f8), (int) (f9 - f8), (int) (f7 + f8), (int) (f9 + f8));
                v4Var.h(rect);
                if (k89Var.s0 && k89Var.B0) {
                    M0 = nd6.M0(2131754841, null);
                } else {
                    M0 = nd6.M0(2131754908, null);
                }
                v4Var.j(M0);
                if (k89Var.v0 || k89Var.b()) {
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

    public cz0(k89 k89Var, k89 k89Var2) {
        super(k89Var2);
        this.q = k89Var;
        this.p = new Rect();
    }
}
