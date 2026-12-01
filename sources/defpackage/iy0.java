package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import java.util.ArrayList;
public final class iy0 extends t84 {
    public final RectF o;
    public final Rect p;
    public final ky0 q;

    public iy0(ky0 ky0Var, ky0 ky0Var2) {
        super(ky0Var2);
        this.q = ky0Var;
        this.o = new RectF();
        this.p = new Rect();
    }

    @Override
    public final int g(float f, float f2) {
        hy0 c;
        ky0 ky0Var = this.q;
        if (ky0Var.b) {
            ArrayList<jy0> tabs = ky0Var.getTabs();
            if (!tabs.isEmpty() && (c = ky0Var.c(tabs.get(0))) != null) {
                float c2 = c.c();
                RectF rectF = this.o;
                ky0Var.d(rectF, c2);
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
        ky0 ky0Var = this.q;
        if (ky0Var.b) {
            ArrayList<jy0> tabs = ky0Var.getTabs();
            if (tabs.isEmpty() || ky0Var.c(tabs.get(0)) == null) {
                return;
            }
            arrayList.add(1);
            arrayList.add(2);
        }
    }

    @Override
    public final boolean k(int i, int i2) {
        if (i2 == 16) {
            ky0 ky0Var = this.q;
            ArrayList<jy0> tabs = ky0Var.getTabs();
            if (!tabs.isEmpty()) {
                jy0 jy0Var = tabs.get(0);
                if (i == 1) {
                    ky0Var.b();
                    return true;
                } else if (i == 2) {
                    ky0Var.g(jy0Var, new mm0((byte) 2));
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void l(int i, v4 v4Var) {
        jy0 jy0Var;
        hy0 c;
        String k;
        String k2;
        ky0 ky0Var = this.q;
        ArrayList<jy0> tabs = ky0Var.getTabs();
        if (tabs.isEmpty()) {
            jy0Var = null;
        } else {
            jy0Var = tabs.get(0);
        }
        if (jy0Var == null) {
            c = null;
        } else {
            c = ky0Var.c(jy0Var);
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
        ky0Var.d(rectF, c2);
        if (jy0Var.b() != null) {
            str = jy0Var.b();
        }
        if (i == 2) {
            Rect bounds = c.l.getBounds();
            rect.set((int) (rectF.left + bounds.left), (int) (rectF.centerY() + bounds.top), (int) (rectF.left + bounds.right), (int) (rectF.centerY() + bounds.bottom));
            v4Var.h(rect);
            if (TextUtils.isEmpty(str)) {
                k2 = ve6.M0(2131751998, null);
            } else {
                k2 = m00.k(new StringBuilder(ve6.M0(2131751998, null)), ", ", str);
            }
            v4Var.j(k2);
            return;
        }
        rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        v4Var.h(rect);
        if (TextUtils.isEmpty(str)) {
            k = ve6.M0(2131747536, null);
        } else {
            k = m00.k(new StringBuilder(ve6.M0(2131747536, null)), ", ", str);
        }
        v4Var.j(k);
    }
}
