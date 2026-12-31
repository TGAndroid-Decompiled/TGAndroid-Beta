package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
public final class iz0 extends z84 {
    public final byte o = 2;
    public final Rect p;
    public final View q;

    public iz0(fqe fqeVar, fqe fqeVar2) {
        super(fqeVar2);
        this.q = fqeVar;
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
                mz0 mz0Var = (mz0) view;
                ArrayList arrayList = mz0Var.V;
                if (mz0Var.c0 >= 0.5f) {
                    rq9 rq9Var = mz0Var.m0;
                    if (rq9Var != null && rq9Var.getBounds().contains((int) f, (int) f2)) {
                        return 1;
                    }
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        lz0 lz0Var = (lz0) arrayList.get(size);
                        float f3 = lz0Var.i;
                        RectF rectF = lz0Var.a;
                        if (Math.abs(f3) < 0.4f && rectF.contains(f, f2)) {
                            Rect bounds = lz0Var.d.l.getBounds();
                            if (!bounds.isEmpty() && bounds.contains((int) (f - rectF.left), (int) ((f2 - rectF.top) - pm.M(24.0f)))) {
                                return size + 2000;
                            }
                            return size + 1000;
                        }
                    }
                }
                return -1;
            case 1:
                ka9 ka9Var = (ka9) view;
                if (Math.abs(f - ka9Var.o0) <= pm.M(30.0f) && Math.abs(f2 - ka9Var.n0) <= pm.M(30.0f) && !ka9Var.b() && !ka9Var.y0) {
                    return 0;
                }
                if (Math.abs(f - ka9Var.p0) <= pm.M(30.0f) && Math.abs(f2 - ka9Var.n0) <= pm.M(30.0f) && !ka9Var.b() && !ka9Var.y0) {
                    return 2;
                }
                if (Math.abs(f - ka9Var.m0) > pm.M(60.0f) || Math.abs(f2 - ka9Var.n0) > pm.M(60.0f)) {
                    return Integer.MIN_VALUE;
                }
                return 1;
            default:
                fqe fqeVar = (fqe) view;
                int childCount = fqeVar.getChildCount();
                for (int i5 = 0; i5 < childCount; i5++) {
                    zpe e = fqeVar.e(i5);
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
                mz0 mz0Var = (mz0) view;
                ArrayList arrayList2 = mz0Var.V;
                if (mz0Var.c0 >= 0.5f) {
                    rq9 rq9Var = mz0Var.m0;
                    if (rq9Var != null && !rq9Var.getBounds().isEmpty()) {
                        arrayList.add(1);
                    }
                    while (i < arrayList2.size()) {
                        lz0 lz0Var = (lz0) arrayList2.get(i);
                        if (Math.abs(lz0Var.i) < 0.4f && !lz0Var.a.isEmpty()) {
                            arrayList.add(Integer.valueOf(i + 1000));
                            if (!lz0Var.d.l.getBounds().isEmpty()) {
                                arrayList.add(Integer.valueOf(i + 2000));
                            }
                        }
                        i++;
                    }
                    return;
                }
                return;
            case 1:
                ka9 ka9Var = (ka9) view;
                if (!ka9Var.b() && !ka9Var.y0) {
                    arrayList.add(0);
                }
                arrayList.add(1);
                if (!ka9Var.b() && !ka9Var.y0) {
                    arrayList.add(2);
                    return;
                }
                return;
            default:
                fqe fqeVar = (fqe) view;
                int childCount = fqeVar.getChildCount();
                while (i < childCount) {
                    zpe e = fqeVar.e(i);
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
                mz0 mz0Var = (mz0) view;
                ArrayList arrayList = mz0Var.V;
                if (i2 == 16) {
                    if (i == 1) {
                        dz0 dz0Var = mz0Var.a;
                        if (dz0Var != null) {
                            dz0Var.f();
                        }
                        mz0Var.a(false);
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
                        lz0 lz0Var = (lz0) arrayList.get(i3);
                        dz0 dz0Var2 = mz0Var.a;
                        if (z) {
                            if (dz0Var2 == null) {
                                return true;
                            }
                            dz0Var2.g(lz0Var.c, new x0(this, lz0Var, (byte) 12));
                            return true;
                        } else if (dz0Var2 == null) {
                            return true;
                        } else {
                            mz0Var.a(false);
                            lz0Var.getClass();
                            mz0Var.a.e(lz0Var.c);
                            return true;
                        }
                    }
                }
                return false;
            case 1:
                ka9 ka9Var = (ka9) view;
                if (ka9Var.a != null && !ka9Var.y0 && i2 == 16) {
                    if (i != 0) {
                        if (i != 1) {
                            if (i == 2 && !ka9Var.b()) {
                                ka9Var.d(180.0f);
                                ((odb) ka9Var.a).b();
                                return true;
                            }
                        } else if (ka9Var.b()) {
                            ((odb) ka9Var.a).a();
                            return true;
                        } else if (ka9Var.v0) {
                            ka9Var.v0 = false;
                            ka9Var.D0 = false;
                            ka9Var.z0 = SystemClock.elapsedRealtime();
                            ka9Var.y0 = true;
                            ((odb) ka9Var.a).e(false);
                            ka9Var.invalidate();
                            return true;
                        } else {
                            boolean z2 = ka9Var.s0;
                            ja9 ja9Var = ka9Var.a;
                            if (z2) {
                                if (!((odb) ja9Var).a.Z()) {
                                    return true;
                                }
                                ka9Var.V = 0L;
                                ka9Var.U = System.currentTimeMillis();
                                ka9Var.E0 = false;
                                ((odb) ka9Var.a).f(new nv8(this, (byte) 20), false);
                                return true;
                            }
                            ((odb) ja9Var).d();
                            return true;
                        }
                    } else if (!ka9Var.b()) {
                        if (ka9Var.v0 && ka9Var.E0) {
                            ka9Var.D0 = false;
                            ka9Var.K0.f(true, 1.0f);
                            sj5 sj5Var = ((odb) ka9Var.a).a.X0;
                            sj5Var.a.t(rf6.M0(2131744075, null), true, true);
                            sj5Var.invalidate();
                            ka9Var.invalidate();
                            return true;
                        }
                        ((odb) ka9Var.a).c();
                        return true;
                    }
                }
                return false;
            default:
                return false;
        }
    }

    @Override
    public final void l(int i, x4 x4Var) {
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
                mz0 mz0Var = (mz0) view;
                ArrayList arrayList = mz0Var.V;
                x4Var.i("android.widget.Button");
                x4Var.b(u4.e);
                if (i == 1) {
                    rq9 rq9Var = mz0Var.m0;
                    if (rq9Var != null) {
                        rect.set(rq9Var.getBounds());
                    } else {
                        rect.set(0, 0, 1, 1);
                        x4Var.p(false);
                    }
                    x4Var.h(rect);
                    x4Var.j(rf6.M0(2131753054, null));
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
                    x4Var.h(rect);
                    x4Var.p(false);
                    return;
                }
                if (i2 >= 0 && i2 < arrayList.size()) {
                    lz0 lz0Var = (lz0) arrayList.get(i2);
                    cz0 cz0Var = lz0Var.c;
                    RectF rectF = lz0Var.a;
                    if (cz0Var != null && cz0Var.b() != null) {
                        str = lz0Var.c.b();
                    }
                    if (z) {
                        Rect bounds = lz0Var.d.l.getBounds();
                        rect.set((int) (rectF.left + bounds.left), (int) (rectF.top + pm.M(24.0f) + bounds.top), (int) (rectF.left + bounds.right), (int) (rectF.top + pm.M(24.0f) + bounds.bottom));
                        x4Var.h(rect);
                        if (TextUtils.isEmpty(str)) {
                            k2 = rf6.M0(2131751964, null);
                        } else {
                            k2 = c50.k(new StringBuilder(rf6.M0(2131751964, null)), ", ", str);
                        }
                        x4Var.j(k2);
                        return;
                    }
                    rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                    x4Var.h(rect);
                    if (TextUtils.isEmpty(str)) {
                        k = rf6.M0(2131747349, null);
                    } else {
                        k = c50.k(new StringBuilder(rf6.M0(2131747349, null)), ", ", str);
                    }
                    x4Var.j(k);
                    return;
                }
                rect.set(0, 0, 1, 1);
                x4Var.h(rect);
                x4Var.p(false);
                return;
            case 1:
                AccessibilityNodeInfo accessibilityNodeInfo = x4Var.a;
                ka9 ka9Var = (ka9) view;
                x4Var.i("android.widget.Button");
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            rect.set(0, 0, 1, 1);
                            x4Var.h(rect);
                            x4Var.p(false);
                            x4Var.j("");
                            return;
                        }
                        int M = pm.M(22.0f);
                        float f = ka9Var.p0;
                        float f2 = M;
                        float f3 = ka9Var.n0;
                        rect.set((int) (f - f2), (int) (f3 - f2), (int) (f + f2), (int) (f3 + f2));
                        x4Var.h(rect);
                        x4Var.j(rf6.M0(2131754747, null));
                        if (ka9Var.y0 || ka9Var.b()) {
                            z2 = false;
                        }
                        accessibilityNodeInfo.setEnabled(z2);
                        if (z2) {
                            x4Var.b(u4.e);
                            return;
                        }
                        return;
                    }
                    int M2 = pm.M(40.0f);
                    float f4 = ka9Var.m0;
                    float f5 = M2;
                    float f6 = ka9Var.n0;
                    rect.set((int) (f4 - f5), (int) (f6 - f5), (int) (f4 + f5), (int) (f6 + f5));
                    x4Var.h(rect);
                    if (ka9Var.b()) {
                        M02 = rf6.M0(2131745163, null);
                    } else if (ka9Var.v0) {
                        M02 = rf6.M0(2131754749, null);
                    } else if (ka9Var.s0) {
                        M02 = rf6.M0(2131754753, null);
                    } else {
                        M02 = rf6.M0(2131754742, null);
                    }
                    x4Var.j(M02);
                    accessibilityNodeInfo.setEnabled(!ka9Var.y0);
                    if (!ka9Var.y0) {
                        x4Var.b(u4.e);
                        return;
                    }
                    return;
                }
                int M3 = pm.M(22.0f);
                float f7 = ka9Var.o0;
                float f8 = M3;
                float f9 = ka9Var.n0;
                rect.set((int) (f7 - f8), (int) (f9 - f8), (int) (f7 + f8), (int) (f9 + f8));
                x4Var.h(rect);
                if (ka9Var.v0 && ka9Var.E0) {
                    M0 = rf6.M0(2131754841, null);
                } else {
                    M0 = rf6.M0(2131754908, null);
                }
                x4Var.j(M0);
                if (ka9Var.y0 || ka9Var.b()) {
                    z2 = false;
                }
                accessibilityNodeInfo.setEnabled(z2);
                if (z2) {
                    x4Var.b(u4.e);
                    return;
                }
                return;
            default:
                fqe fqeVar = (fqe) view;
                if (i >= 0 && i < fqeVar.getChildCount()) {
                    zpe e = fqeVar.e(i);
                    int i3 = e.p;
                    int i4 = e.q;
                    rect.set(i3, i4, e.k + i3, e.l + i4);
                    x4Var.h(rect);
                    x4Var.i("android.widget.TextView");
                    x4Var.a.setEnabled(true);
                    ype ypeVar = e.b;
                    if (ypeVar != null) {
                        str2 = ypeVar.getText();
                    }
                    x4Var.o((str2 == null || str2.length() == 0) ? " " : " ");
                    kmc kmcVar = e.c;
                    if (kmcVar != null && kmcVar.header) {
                        x4Var.k(true);
                        return;
                    }
                    return;
                }
                rect.set(0, 0, 1, 1);
                x4Var.h(rect);
                x4Var.p(false);
                x4Var.j("");
                return;
        }
    }

    public iz0(mz0 mz0Var, mz0 mz0Var2) {
        super(mz0Var2);
        this.q = mz0Var;
        this.p = new Rect();
    }

    public iz0(ka9 ka9Var, ka9 ka9Var2) {
        super(ka9Var2);
        this.q = ka9Var;
        this.p = new Rect();
    }
}
