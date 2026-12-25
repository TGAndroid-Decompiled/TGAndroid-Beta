package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import java.util.ArrayList;
public final class s01 extends te4 {
    public final RectF o;
    public final Rect p;
    public final u01 q;

    public s01(u01 u01Var, u01 u01Var2) {
        super(u01Var2);
        this.q = u01Var;
        this.o = new RectF();
        this.p = new Rect();
    }

    @Override
    public final int g(float f, float f2) {
        r01 c;
        u01 u01Var = this.q;
        if (u01Var.b) {
            ArrayList<t01> tabs = u01Var.getTabs();
            if (!tabs.isEmpty() && (c = u01Var.c(tabs.get(0))) != null) {
                float c2 = c.c();
                RectF rectF = this.o;
                u01Var.d(rectF, c2);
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
        u01 u01Var = this.q;
        if (u01Var.b) {
            ArrayList<t01> tabs = u01Var.getTabs();
            if (tabs.isEmpty() || u01Var.c(tabs.get(0)) == null) {
                return;
            }
            arrayList.add(1);
            arrayList.add(2);
        }
    }

    @Override
    public final boolean k(int i, int i2) {
        if (i2 == 16) {
            u01 u01Var = this.q;
            ArrayList<t01> tabs = u01Var.getTabs();
            if (!tabs.isEmpty()) {
                t01 t01Var = tabs.get(0);
                if (i == 1) {
                    u01Var.b();
                    return true;
                } else if (i == 2) {
                    u01Var.g(t01Var, new zo0((byte) 2));
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void l(int i, v4 v4Var) {
        t01 t01Var;
        r01 c;
        String k;
        String k2;
        u01 u01Var = this.q;
        ArrayList<t01> tabs = u01Var.getTabs();
        if (tabs.isEmpty()) {
            t01Var = null;
        } else {
            t01Var = tabs.get(0);
        }
        if (t01Var == null) {
            c = null;
        } else {
            c = u01Var.c(t01Var);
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
        u01Var.d(rectF, c2);
        if (t01Var.b() != null) {
            str = t01Var.b();
        }
        if (i == 2) {
            Rect bounds = c.l.getBounds();
            rect.set((int) (rectF.left + bounds.left), (int) (rectF.centerY() + bounds.top), (int) (rectF.left + bounds.right), (int) (rectF.centerY() + bounds.bottom));
            v4Var.h(rect);
            if (TextUtils.isEmpty(str)) {
                k2 = uo6.M0(2131751964, null);
            } else {
                k2 = y50.k(new StringBuilder(uo6.M0(2131751964, null)), ", ", str);
            }
            v4Var.j(k2);
            return;
        }
        rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        v4Var.h(rect);
        if (TextUtils.isEmpty(str)) {
            k = uo6.M0(2131747382, null);
        } else {
            k = y50.k(new StringBuilder(uo6.M0(2131747382, null)), ", ", str);
        }
        v4Var.j(k);
    }
}
