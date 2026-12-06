package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import java.util.ArrayList;
public final class az0 extends r94 {
    public final RectF o;
    public final Rect p;
    public final cz0 q;

    public az0(cz0 cz0Var, cz0 cz0Var2) {
        super(cz0Var2);
        this.q = cz0Var;
        this.o = new RectF();
        this.p = new Rect();
    }

    @Override
    public final int g(float f, float f2) {
        zy0 c;
        cz0 cz0Var = this.q;
        if (cz0Var.b) {
            ArrayList<bz0> tabs = cz0Var.getTabs();
            if (!tabs.isEmpty() && (c = cz0Var.c(tabs.get(0))) != null) {
                float c2 = c.c();
                RectF rectF = this.o;
                cz0Var.d(rectF, c2);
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
        cz0 cz0Var = this.q;
        if (cz0Var.b) {
            ArrayList<bz0> tabs = cz0Var.getTabs();
            if (tabs.isEmpty() || cz0Var.c(tabs.get(0)) == null) {
                return;
            }
            arrayList.add(1);
            arrayList.add(2);
        }
    }

    @Override
    public final boolean k(int i, int i2) {
        if (i2 == 16) {
            cz0 cz0Var = this.q;
            ArrayList<bz0> tabs = cz0Var.getTabs();
            if (!tabs.isEmpty()) {
                bz0 bz0Var = tabs.get(0);
                if (i == 1) {
                    cz0Var.b();
                    return true;
                } else if (i == 2) {
                    cz0Var.g(bz0Var, new en0((byte) 2));
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void l(int i, v4 v4Var) {
        bz0 bz0Var;
        zy0 c;
        String k;
        String k2;
        cz0 cz0Var = this.q;
        ArrayList<bz0> tabs = cz0Var.getTabs();
        if (tabs.isEmpty()) {
            bz0Var = null;
        } else {
            bz0Var = tabs.get(0);
        }
        if (bz0Var == null) {
            c = null;
        } else {
            c = cz0Var.c(bz0Var);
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
        cz0Var.d(rectF, c2);
        if (bz0Var.b() != null) {
            str = bz0Var.b();
        }
        if (i == 2) {
            Rect bounds = c.l.getBounds();
            rect.set((int) (rectF.left + bounds.left), (int) (rectF.centerY() + bounds.top), (int) (rectF.left + bounds.right), (int) (rectF.centerY() + bounds.bottom));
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
    }
}
