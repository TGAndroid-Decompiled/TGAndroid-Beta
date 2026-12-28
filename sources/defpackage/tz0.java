package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
public final class tz0 extends za4 {
    public final byte o = 1;
    public final Rect p;
    public final View q;

    public tz0(gee geeVar, gee geeVar2) {
        super(geeVar2);
        this.q = geeVar;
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
                    wu9 wu9Var = xz0Var.m0;
                    if (wu9Var != null && wu9Var.getBounds().contains((int) f, (int) f2)) {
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
                de9 de9Var = (de9) view;
                if (Math.abs(f - de9Var.o0) <= nm.M(30.0f) && Math.abs(f2 - de9Var.n0) <= nm.M(30.0f) && !de9Var.b() && !de9Var.y0) {
                    return 0;
                }
                if (Math.abs(f - de9Var.p0) <= nm.M(30.0f) && Math.abs(f2 - de9Var.n0) <= nm.M(30.0f) && !de9Var.b() && !de9Var.y0) {
                    return 2;
                }
                if (Math.abs(f - de9Var.m0) > nm.M(60.0f) || Math.abs(f2 - de9Var.n0) > nm.M(60.0f)) {
                    return Integer.MIN_VALUE;
                }
                return 1;
            default:
                gee geeVar = (gee) view;
                int childCount = geeVar.getChildCount();
                for (int i5 = 0; i5 < childCount; i5++) {
                    aee e = geeVar.e(i5);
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
                    wu9 wu9Var = xz0Var.m0;
                    if (wu9Var != null && !wu9Var.getBounds().isEmpty()) {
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
                de9 de9Var = (de9) view;
                if (!de9Var.b() && !de9Var.y0) {
                    arrayList.add(0);
                }
                arrayList.add(1);
                if (!de9Var.b() && !de9Var.y0) {
                    arrayList.add(2);
                    return;
                }
                return;
            default:
                gee geeVar = (gee) view;
                int childCount = geeVar.getChildCount();
                while (i < childCount) {
                    aee e = geeVar.e(i);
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
                de9 de9Var = (de9) view;
                if (de9Var.a != null && !de9Var.y0 && i2 == 16) {
                    if (i != 0) {
                        if (i != 1) {
                            if (i == 2 && !de9Var.b()) {
                                de9Var.d(180.0f);
                                ((xib) de9Var.a).b();
                                return true;
                            }
                        } else if (de9Var.b()) {
                            ((xib) de9Var.a).a();
                            return true;
                        } else if (de9Var.v0) {
                            de9Var.v0 = false;
                            de9Var.D0 = false;
                            de9Var.z0 = SystemClock.elapsedRealtime();
                            de9Var.y0 = true;
                            ((xib) de9Var.a).e(false);
                            de9Var.invalidate();
                            return true;
                        } else {
                            boolean z2 = de9Var.s0;
                            ce9 ce9Var = de9Var.a;
                            if (z2) {
                                if (!((xib) ce9Var).a.Z()) {
                                    return true;
                                }
                                de9Var.V = 0L;
                                de9Var.U = System.currentTimeMillis();
                                de9Var.E0 = false;
                                ((xib) de9Var.a).f(new qy8(this, (byte) 21), false);
                                return true;
                            }
                            ((xib) ce9Var).d();
                            return true;
                        }
                    } else if (!de9Var.b()) {
                        if (de9Var.v0 && de9Var.E0) {
                            de9Var.D0 = false;
                            de9Var.K0.f(true, 1.0f);
                            um5 um5Var = ((xib) de9Var.a).a.X0;
                            um5Var.a.t(ki6.M0(2131744111, null), true, true);
                            um5Var.invalidate();
                            de9Var.invalidate();
                            return true;
                        }
                        ((xib) de9Var.a).c();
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
                    wu9 wu9Var = xz0Var.m0;
                    if (wu9Var != null) {
                        rect.set(wu9Var.getBounds());
                    } else {
                        rect.set(0, 0, 1, 1);
                        v4Var.p(false);
                    }
                    v4Var.h(rect);
                    v4Var.j(ki6.M0(2131753054, null));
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
                            k2 = ki6.M0(2131751964, null);
                        } else {
                            k2 = h50.k(new StringBuilder(ki6.M0(2131751964, null)), ", ", str);
                        }
                        v4Var.j(k2);
                        return;
                    }
                    rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                    v4Var.h(rect);
                    if (TextUtils.isEmpty(str)) {
                        k = ki6.M0(2131747382, null);
                    } else {
                        k = h50.k(new StringBuilder(ki6.M0(2131747382, null)), ", ", str);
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
                de9 de9Var = (de9) view;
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
                        float f = de9Var.p0;
                        float f2 = M;
                        float f3 = de9Var.n0;
                        rect.set((int) (f - f2), (int) (f3 - f2), (int) (f + f2), (int) (f3 + f2));
                        v4Var.h(rect);
                        v4Var.j(ki6.M0(2131754747, null));
                        if (de9Var.y0 || de9Var.b()) {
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
                    float f4 = de9Var.m0;
                    float f5 = M2;
                    float f6 = de9Var.n0;
                    rect.set((int) (f4 - f5), (int) (f6 - f5), (int) (f4 + f5), (int) (f6 + f5));
                    v4Var.h(rect);
                    if (de9Var.b()) {
                        M02 = ki6.M0(2131745196, null);
                    } else if (de9Var.v0) {
                        M02 = ki6.M0(2131754749, null);
                    } else if (de9Var.s0) {
                        M02 = ki6.M0(2131754753, null);
                    } else {
                        M02 = ki6.M0(2131754742, null);
                    }
                    v4Var.j(M02);
                    accessibilityNodeInfo.setEnabled(!de9Var.y0);
                    if (!de9Var.y0) {
                        v4Var.b(s4.e);
                        return;
                    }
                    return;
                }
                int M3 = nm.M(22.0f);
                float f7 = de9Var.o0;
                float f8 = M3;
                float f9 = de9Var.n0;
                rect.set((int) (f7 - f8), (int) (f9 - f8), (int) (f7 + f8), (int) (f9 + f8));
                v4Var.h(rect);
                if (de9Var.v0 && de9Var.E0) {
                    M0 = ki6.M0(2131754841, null);
                } else {
                    M0 = ki6.M0(2131754908, null);
                }
                v4Var.j(M0);
                if (de9Var.y0 || de9Var.b()) {
                    z2 = false;
                }
                accessibilityNodeInfo.setEnabled(z2);
                if (z2) {
                    v4Var.b(s4.e);
                    return;
                }
                return;
            default:
                gee geeVar = (gee) view;
                if (i >= 0 && i < geeVar.getChildCount()) {
                    aee e = geeVar.e(i);
                    int i3 = e.p;
                    int i4 = e.q;
                    rect.set(i3, i4, e.k + i3, e.l + i4);
                    v4Var.h(rect);
                    v4Var.i("android.widget.TextView");
                    v4Var.a.setEnabled(true);
                    zde zdeVar = e.b;
                    if (zdeVar != null) {
                        str2 = zdeVar.getText();
                    }
                    v4Var.o((str2 == null || str2.length() == 0) ? " " : " ");
                    qhc qhcVar = e.c;
                    if (qhcVar != null && qhcVar.header) {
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

    public tz0(de9 de9Var, de9 de9Var2) {
        super(de9Var2);
        this.q = de9Var;
        this.p = new Rect();
    }
}
