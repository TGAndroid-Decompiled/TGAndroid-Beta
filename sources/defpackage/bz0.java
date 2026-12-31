package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import java.util.ArrayList;
public final class bz0 extends z84 {
    public final RectF o;
    public final Rect p;
    public final dz0 q;

    public bz0(dz0 dz0Var, dz0 dz0Var2) {
        super(dz0Var2);
        this.q = dz0Var;
        this.o = new RectF();
        this.p = new Rect();
    }

    @Override
    public final int g(float f, float f2) {
        az0 c;
        dz0 dz0Var = this.q;
        if (dz0Var.b) {
            ArrayList<cz0> tabs = dz0Var.getTabs();
            if (!tabs.isEmpty() && (c = dz0Var.c(tabs.get(0))) != null) {
                float c2 = c.c();
                RectF rectF = this.o;
                dz0Var.d(rectF, c2);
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
        dz0 dz0Var = this.q;
        if (dz0Var.b) {
            ArrayList<cz0> tabs = dz0Var.getTabs();
            if (tabs.isEmpty() || dz0Var.c(tabs.get(0)) == null) {
                return;
            }
            arrayList.add(1);
            arrayList.add(2);
        }
    }

    @Override
    public final boolean k(int i, int i2) {
        if (i2 == 16) {
            dz0 dz0Var = this.q;
            ArrayList<cz0> tabs = dz0Var.getTabs();
            if (!tabs.isEmpty()) {
                cz0 cz0Var = tabs.get(0);
                if (i == 1) {
                    dz0Var.b();
                    return true;
                } else if (i == 2) {
                    dz0Var.g(cz0Var, new un0((byte) 2));
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void l(int i, x4 x4Var) {
        cz0 cz0Var;
        az0 c;
        String k;
        String k2;
        dz0 dz0Var = this.q;
        ArrayList<cz0> tabs = dz0Var.getTabs();
        if (tabs.isEmpty()) {
            cz0Var = null;
        } else {
            cz0Var = tabs.get(0);
        }
        if (cz0Var == null) {
            c = null;
        } else {
            c = dz0Var.c(cz0Var);
        }
        x4Var.i("android.widget.Button");
        x4Var.b(u4.e);
        String str = "";
        Rect rect = this.p;
        if (c == null) {
            rect.set(0, 0, 1, 1);
            x4Var.h(rect);
            x4Var.j("");
            x4Var.p(false);
            return;
        }
        float c2 = c.c();
        RectF rectF = this.o;
        dz0Var.d(rectF, c2);
        if (cz0Var.b() != null) {
            str = cz0Var.b();
        }
        if (i == 2) {
            Rect bounds = c.l.getBounds();
            rect.set((int) (rectF.left + bounds.left), (int) (rectF.centerY() + bounds.top), (int) (rectF.left + bounds.right), (int) (rectF.centerY() + bounds.bottom));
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
    }
}
