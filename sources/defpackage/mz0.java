package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import java.util.ArrayList;
public final class mz0 extends ab4 {
    public final RectF o;
    public final Rect p;
    public final oz0 q;

    public mz0(oz0 oz0Var, oz0 oz0Var2) {
        super(oz0Var2);
        this.q = oz0Var;
        this.o = new RectF();
        this.p = new Rect();
    }

    @Override
    public final int g(float f, float f2) {
        lz0 c;
        oz0 oz0Var = this.q;
        if (oz0Var.b) {
            ArrayList<nz0> tabs = oz0Var.getTabs();
            if (!tabs.isEmpty() && (c = oz0Var.c(tabs.get(0))) != null) {
                float c2 = c.c();
                RectF rectF = this.o;
                oz0Var.d(rectF, c2);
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
        oz0 oz0Var = this.q;
        if (oz0Var.b) {
            ArrayList<nz0> tabs = oz0Var.getTabs();
            if (tabs.isEmpty() || oz0Var.c(tabs.get(0)) == null) {
                return;
            }
            arrayList.add(1);
            arrayList.add(2);
        }
    }

    @Override
    public final boolean k(int i, int i2) {
        if (i2 == 16) {
            oz0 oz0Var = this.q;
            ArrayList<nz0> tabs = oz0Var.getTabs();
            if (!tabs.isEmpty()) {
                nz0 nz0Var = tabs.get(0);
                if (i == 1) {
                    oz0Var.b();
                    return true;
                } else if (i == 2) {
                    oz0Var.g(nz0Var, new ao0((byte) 2));
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void l(int i, v4 v4Var) {
        nz0 nz0Var;
        lz0 c;
        String k;
        String k2;
        oz0 oz0Var = this.q;
        ArrayList<nz0> tabs = oz0Var.getTabs();
        if (tabs.isEmpty()) {
            nz0Var = null;
        } else {
            nz0Var = tabs.get(0);
        }
        if (nz0Var == null) {
            c = null;
        } else {
            c = oz0Var.c(nz0Var);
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
        oz0Var.d(rectF, c2);
        if (nz0Var.b() != null) {
            str = nz0Var.b();
        }
        if (i == 2) {
            Rect bounds = c.l.getBounds();
            rect.set((int) (rectF.left + bounds.left), (int) (rectF.centerY() + bounds.top), (int) (rectF.left + bounds.right), (int) (rectF.centerY() + bounds.bottom));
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
    }
}
