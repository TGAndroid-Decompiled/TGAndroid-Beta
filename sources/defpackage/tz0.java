package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
public final class tz0 extends ab4 {
    public final byte o = 2;
    public final Rect p;
    public final View q;

    public tz0(che cheVar, che cheVar2) {
        super(cheVar2);
        this.q = cheVar;
        this.p = new Rect();
    }

    @Override
    public final int g(float f, float f2) {
        int i;
        int i2;
        int i3;
        int i4;
        byte b = this.o;
        View view = this.q;
        switch (b) {
            case 0:
                xz0 xz0Var = (xz0) view;
                ArrayList arrayList = xz0Var.V;
                if (xz0Var.c0 >= 0.5f) {
                    qw9 qw9Var = xz0Var.m0;
                    if (qw9Var != null && qw9Var.getBounds().contains((int) f, (int) f2)) {
                        return 1;
                    }
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        wz0 wz0Var = (wz0) arrayList.get(size);
                        float f3 = wz0Var.i;
                        RectF rectF = wz0Var.a;
                        if (Math.abs(f3) < 0.4f && rectF.contains(f, f2)) {
                            Rect bounds = wz0Var.d.l.getBounds();
                            if (!bounds.isEmpty() && bounds.contains((int) (f - rectF.left), (int) ((f2 - rectF.top) - nm.M(24.0f)))) {
                                return size + 2000;
                            }
                            return size + 1000;
                        }
                    }
                }
                return -1;
            case 1:
                vf9 vf9Var = (vf9) view;
                if (Math.abs(f - vf9Var.o0) <= nm.M(30.0f) && Math.abs(f2 - vf9Var.n0) <= nm.M(30.0f) && !vf9Var.b() && !vf9Var.y0) {
                    return 0;
                }
                if (Math.abs(f - vf9Var.p0) <= nm.M(30.0f) && Math.abs(f2 - vf9Var.n0) <= nm.M(30.0f) && !vf9Var.b() && !vf9Var.y0) {
                    return 2;
                }
                if (Math.abs(f - vf9Var.m0) > nm.M(60.0f) || Math.abs(f2 - vf9Var.n0) > nm.M(60.0f)) {
                    return Integer.MIN_VALUE;
                }
                return 1;
            default:
                che cheVar = (che) view;
                int childCount = cheVar.getChildCount();
                for (int i5 = 0; i5 < childCount; i5++) {
                    wge e = cheVar.e(i5);
                    if (e.k > 0 && (i2 = e.l) > 0) {
                        if (f >= e.p && f < i3 + i) {
                            if (f2 >= e.q && f2 < i4 + i2) {
                                return i5;
                            }
                        }
                    }
                }
                return Integer.MIN_VALUE;
        }
    }

    @Override
    public final void h(ArrayList arrayList) {
        byte b = this.o;
        View view = this.q;
        int i = 0;
        switch (b) {
            case 0:
                xz0 xz0Var = (xz0) view;
                ArrayList arrayList2 = xz0Var.V;
                if (xz0Var.c0 >= 0.5f) {
                    qw9 qw9Var = xz0Var.m0;
                    if (qw9Var != null && !qw9Var.getBounds().isEmpty()) {
                        arrayList.add(1);
                    }
                    while (i < arrayList2.size()) {
                        wz0 wz0Var = (wz0) arrayList2.get(i);
                        if (Math.abs(wz0Var.i) < 0.4f && !wz0Var.a.isEmpty()) {
                            arrayList.add(Integer.valueOf(i + 1000));
                            if (!wz0Var.d.l.getBounds().isEmpty()) {
                                arrayList.add(Integer.valueOf(i + 2000));
                            }
                        }
                        i++;
                    }
                    return;
                }
                return;
            case 1:
                vf9 vf9Var = (vf9) view;
                if (!vf9Var.b() && !vf9Var.y0) {
                    arrayList.add(0);
                }
                arrayList.add(1);
                if (!vf9Var.b() && !vf9Var.y0) {
                    arrayList.add(2);
                    return;
                }
                return;
            default:
                che cheVar = (che) view;
                int childCount = cheVar.getChildCount();
                while (i < childCount) {
                    wge e = cheVar.e(i);
                    if (e.k > 0 && e.l > 0) {
                        arrayList.add(Integer.valueOf(i));
                    }
                    i++;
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
                xz0 xz0Var = (xz0) view;
                ArrayList arrayList = xz0Var.V;
                if (i2 == 16) {
                    if (i == 1) {
                        oz0 oz0Var = xz0Var.a;
                        if (oz0Var != null) {
                            oz0Var.f();
                        }
                        xz0Var.a(false);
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
                        wz0 wz0Var = (wz0) arrayList.get(i3);
                        oz0 oz0Var2 = xz0Var.a;
                        if (z) {
                            if (oz0Var2 == null) {
                                return true;
                            }
                            oz0Var2.g(wz0Var.c, new x0(this, wz0Var, (byte) 12));
                            return true;
                        } else if (oz0Var2 == null) {
                            return true;
                        } else {
                            xz0Var.a(false);
                            wz0Var.getClass();
                            xz0Var.a.e(wz0Var.c);
                            return true;
                        }
                    }
                }
                return false;
            case 1:
                vf9 vf9Var = (vf9) view;
                if (vf9Var.a != null && !vf9Var.y0 && i2 == 16) {
                    if (i != 0) {
                        if (i != 1) {
                            if (i == 2 && !vf9Var.b()) {
                                vf9Var.d(180.0f);
                                ((skb) vf9Var.a).b();
                                return true;
                            }
                        } else if (vf9Var.b()) {
                            ((skb) vf9Var.a).a();
                            return true;
                        } else if (vf9Var.v0) {
                            vf9Var.v0 = false;
                            vf9Var.D0 = false;
                            vf9Var.z0 = SystemClock.elapsedRealtime();
                            vf9Var.y0 = true;
                            ((skb) vf9Var.a).e(false);
                            vf9Var.invalidate();
                            return true;
                        } else {
                            boolean z2 = vf9Var.s0;
                            uf9 uf9Var = vf9Var.a;
                            if (z2) {
                                if (!((skb) uf9Var).a.Z()) {
                                    return true;
                                }
                                vf9Var.V = 0L;
                                vf9Var.U = System.currentTimeMillis();
                                vf9Var.E0 = false;
                                ((skb) vf9Var.a).f(new gz8(this, (byte) 23), false);
                                return true;
                            }
                            ((skb) uf9Var).d();
                            return true;
                        }
                    } else if (!vf9Var.b()) {
                        if (vf9Var.v0 && vf9Var.E0) {
                            vf9Var.D0 = false;
                            vf9Var.K0.f(true, 1.0f);
                            wm5 wm5Var = ((skb) vf9Var.a).a.X0;
                            wm5Var.a.t(fj6.M0(2131744077, null), true, true);
                            wm5Var.invalidate();
                            vf9Var.invalidate();
                            return true;
                        }
                        ((skb) vf9Var.a).c();
                        return true;
                    }
                }
                return false;
            default:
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
        String str2 = null;
        Rect rect = this.p;
        boolean z2 = true;
        View view = this.q;
        switch (b) {
            case 0:
                xz0 xz0Var = (xz0) view;
                ArrayList arrayList = xz0Var.V;
                v4Var.i("android.widget.Button");
                v4Var.b(s4.e);
                if (i == 1) {
                    qw9 qw9Var = xz0Var.m0;
                    if (qw9Var != null) {
                        rect.set(qw9Var.getBounds());
                    } else {
                        rect.set(0, 0, 1, 1);
                        v4Var.p(false);
                    }
                    v4Var.h(rect);
                    v4Var.j(fj6.M0(2131753054, null));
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
                    wz0 wz0Var = (wz0) arrayList.get(i2);
                    nz0 nz0Var = wz0Var.c;
                    RectF rectF = wz0Var.a;
                    if (nz0Var != null && nz0Var.b() != null) {
                        str = wz0Var.c.b();
                    }
                    if (z) {
                        Rect bounds = wz0Var.d.l.getBounds();
                        rect.set((int) (rectF.left + bounds.left), (int) (rectF.top + nm.M(24.0f) + bounds.top), (int) (rectF.left + bounds.right), (int) (rectF.top + nm.M(24.0f) + bounds.bottom));
                        v4Var.h(rect);
                        if (TextUtils.isEmpty(str)) {
                            k2 = fj6.M0(2131751964, null);
                        } else {
                            k2 = h50.k(new StringBuilder(fj6.M0(2131751964, null)), ", ", str);
                        }
                        v4Var.j(k2);
                        return;
                    }
                    rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                    v4Var.h(rect);
                    if (TextUtils.isEmpty(str)) {
                        k = fj6.M0(2131747349, null);
                    } else {
                        k = h50.k(new StringBuilder(fj6.M0(2131747349, null)), ", ", str);
                    }
                    v4Var.j(k);
                    return;
                }
                rect.set(0, 0, 1, 1);
                v4Var.h(rect);
                v4Var.p(false);
                return;
            case 1:
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                vf9 vf9Var = (vf9) view;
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
                        int M = nm.M(22.0f);
                        float f = vf9Var.p0;
                        float f2 = M;
                        float f3 = vf9Var.n0;
                        rect.set((int) (f - f2), (int) (f3 - f2), (int) (f + f2), (int) (f3 + f2));
                        v4Var.h(rect);
                        v4Var.j(fj6.M0(2131754747, null));
                        if (vf9Var.y0 || vf9Var.b()) {
                            z2 = false;
                        }
                        accessibilityNodeInfo.setEnabled(z2);
                        if (z2) {
                            v4Var.b(s4.e);
                            return;
                        }
                        return;
                    }
                    int M2 = nm.M(40.0f);
                    float f4 = vf9Var.m0;
                    float f5 = M2;
                    float f6 = vf9Var.n0;
                    rect.set((int) (f4 - f5), (int) (f6 - f5), (int) (f4 + f5), (int) (f6 + f5));
                    v4Var.h(rect);
                    if (vf9Var.b()) {
                        M02 = fj6.M0(2131745163, null);
                    } else if (vf9Var.v0) {
                        M02 = fj6.M0(2131754749, null);
                    } else if (vf9Var.s0) {
                        M02 = fj6.M0(2131754753, null);
                    } else {
                        M02 = fj6.M0(2131754742, null);
                    }
                    v4Var.j(M02);
                    accessibilityNodeInfo.setEnabled(!vf9Var.y0);
                    if (!vf9Var.y0) {
                        v4Var.b(s4.e);
                        return;
                    }
                    return;
                }
                int M3 = nm.M(22.0f);
                float f7 = vf9Var.o0;
                float f8 = M3;
                float f9 = vf9Var.n0;
                rect.set((int) (f7 - f8), (int) (f9 - f8), (int) (f7 + f8), (int) (f9 + f8));
                v4Var.h(rect);
                if (vf9Var.v0 && vf9Var.E0) {
                    M0 = fj6.M0(2131754841, null);
                } else {
                    M0 = fj6.M0(2131754908, null);
                }
                v4Var.j(M0);
                if (vf9Var.y0 || vf9Var.b()) {
                    z2 = false;
                }
                accessibilityNodeInfo.setEnabled(z2);
                if (z2) {
                    v4Var.b(s4.e);
                    return;
                }
                return;
            default:
                che cheVar = (che) view;
                if (i >= 0 && i < cheVar.getChildCount()) {
                    wge e = cheVar.e(i);
                    int i3 = e.p;
                    int i4 = e.q;
                    rect.set(i3, i4, e.k + i3, e.l + i4);
                    v4Var.h(rect);
                    v4Var.i("android.widget.TextView");
                    v4Var.a.setEnabled(true);
                    vge vgeVar = e.b;
                    if (vgeVar != null) {
                        str2 = vgeVar.getText();
                    }
                    v4Var.o((str2 == null || str2.length() == 0) ? " " : " ");
                    ikc ikcVar = e.c;
                    if (ikcVar != null && ikcVar.header) {
                        v4Var.k(true);
                        return;
                    }
                    return;
                }
                rect.set(0, 0, 1, 1);
                v4Var.h(rect);
                v4Var.p(false);
                v4Var.j("");
                return;
        }
    }

    public tz0(xz0 xz0Var, xz0 xz0Var2) {
        super(xz0Var2);
        this.q = xz0Var;
        this.p = new Rect();
    }

    public tz0(vf9 vf9Var, vf9 vf9Var2) {
        super(vf9Var2);
        this.q = vf9Var;
        this.p = new Rect();
    }
}
