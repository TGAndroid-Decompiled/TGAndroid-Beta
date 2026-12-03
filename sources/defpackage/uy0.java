package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import java.util.ArrayList;
public final class uy0 extends n94 {
    public final RectF o;
    public final Rect p;
    public final wy0 q;

    public uy0(wy0 wy0Var, wy0 wy0Var2) {
        super(wy0Var2);
        this.q = wy0Var;
        this.o = new RectF();
        this.p = new Rect();
    }

    @Override
    public final int g(float f, float f2) {
        ty0 c;
        wy0 wy0Var = this.q;
        if (wy0Var.b) {
            ArrayList<vy0> tabs = wy0Var.getTabs();
            if (!tabs.isEmpty() && (c = wy0Var.c(tabs.get(0))) != null) {
                float c2 = c.c();
                RectF rectF = this.o;
                wy0Var.d(rectF, c2);
                Rect bounds = c.l.getBounds();
                if (!bounds.isEmpty() && bounds.contains((int) (f - rectF.left), (int) (f2 - rectF.centerY()))) {
                    return 2;
                }
                if (rectF.contains(f, f2)) {
                    return 1;
                }
                return -1;
            }
            return -1;
        }
        return -1;
    }

    @Override
    public final void h(ArrayList arrayList) {
        wy0 wy0Var = this.q;
        if (wy0Var.b) {
            ArrayList<vy0> tabs = wy0Var.getTabs();
            if (tabs.isEmpty() || wy0Var.c(tabs.get(0)) == null) {
                return;
            }
            arrayList.add(1);
            arrayList.add(2);
        }
    }

    @Override
    public final boolean k(int i, int i2) {
        if (i2 == 16) {
            wy0 wy0Var = this.q;
            ArrayList<vy0> tabs = wy0Var.getTabs();
            if (!tabs.isEmpty()) {
                vy0 vy0Var = tabs.get(0);
                if (i == 1) {
                    wy0Var.b();
                    return true;
                } else if (i == 2) {
                    wy0Var.g(vy0Var, new ym0((byte) 2));
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void l(int i, v4 v4Var) {
        vy0 vy0Var;
        ty0 c;
        String k;
        String k2;
        wy0 wy0Var = this.q;
        ArrayList<vy0> tabs = wy0Var.getTabs();
        if (tabs.isEmpty()) {
            vy0Var = null;
        } else {
            vy0Var = tabs.get(0);
        }
        if (vy0Var == null) {
            c = null;
        } else {
            c = wy0Var.c(vy0Var);
        }
        v4Var.i("android.widget.Button");
        v4Var.b(s4.e);
        String str = "";
        Rect rect = this.p;
        if (c == null) {
            rect.set(0, 0, 1, 1);
            v4Var.h(rect);
            v4Var.j("");
            v4Var.p(false);
            return;
        }
        float c2 = c.c();
        RectF rectF = this.o;
        wy0Var.d(rectF, c2);
        if (vy0Var.b() != null) {
            str = vy0Var.b();
        }
        if (i == 2) {
            Rect bounds = c.l.getBounds();
            rect.set((int) (rectF.left + bounds.left), (int) (rectF.centerY() + bounds.top), (int) (rectF.left + bounds.right), (int) (rectF.centerY() + bounds.bottom));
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
    }
}
