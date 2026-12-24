package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import java.util.ArrayList;
public final class t01 extends ve4 {
    public final RectF o;
    public final Rect p;
    public final v01 q;

    public t01(v01 v01Var, v01 v01Var2) {
        super(v01Var2);
        this.q = v01Var;
        this.o = new RectF();
        this.p = new Rect();
    }

    @Override
    public final int g(float f, float f2) {
        s01 c;
        v01 v01Var = this.q;
        if (v01Var.b) {
            ArrayList<u01> tabs = v01Var.getTabs();
            if (!tabs.isEmpty() && (c = v01Var.c(tabs.get(0))) != null) {
                float c2 = c.c();
                RectF rectF = this.o;
                v01Var.d(rectF, c2);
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
        v01 v01Var = this.q;
        if (v01Var.b) {
            ArrayList<u01> tabs = v01Var.getTabs();
            if (tabs.isEmpty() || v01Var.c(tabs.get(0)) == null) {
                return;
            }
            arrayList.add(1);
            arrayList.add(2);
        }
    }

    @Override
    public final boolean k(int i, int i2) {
        if (i2 == 16) {
            v01 v01Var = this.q;
            ArrayList<u01> tabs = v01Var.getTabs();
            if (!tabs.isEmpty()) {
                u01 u01Var = tabs.get(0);
                if (i == 1) {
                    v01Var.b();
                    return true;
                } else if (i == 2) {
                    v01Var.g(u01Var, new ap0((byte) 2));
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void l(int i, v4 v4Var) {
        u01 u01Var;
        s01 c;
        String k;
        String k2;
        v01 v01Var = this.q;
        ArrayList<u01> tabs = v01Var.getTabs();
        if (tabs.isEmpty()) {
            u01Var = null;
        } else {
            u01Var = tabs.get(0);
        }
        if (u01Var == null) {
            c = null;
        } else {
            c = v01Var.c(u01Var);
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
        v01Var.d(rectF, c2);
        if (u01Var.b() != null) {
            str = u01Var.b();
        }
        if (i == 2) {
            Rect bounds = c.l.getBounds();
            rect.set((int) (rectF.left + bounds.left), (int) (rectF.centerY() + bounds.top), (int) (rectF.left + bounds.right), (int) (rectF.centerY() + bounds.bottom));
            v4Var.h(rect);
            if (TextUtils.isEmpty(str)) {
                k2 = xo6.M0(2131751964, null);
            } else {
                k2 = y50.k(new StringBuilder(xo6.M0(2131751964, null)), ", ", str);
            }
            v4Var.j(k2);
            return;
        }
        rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        v4Var.h(rect);
        if (TextUtils.isEmpty(str)) {
            k = xo6.M0(2131747379, null);
        } else {
            k = y50.k(new StringBuilder(xo6.M0(2131747379, null)), ", ", str);
        }
        v4Var.j(k);
    }
}
