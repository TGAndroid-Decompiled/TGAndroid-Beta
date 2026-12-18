package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import java.util.ArrayList;
public final class tz0 extends rd4 {
    public final RectF o;
    public final Rect p;
    public final vz0 q;

    public tz0(vz0 vz0Var, vz0 vz0Var2) {
        super(vz0Var2);
        this.q = vz0Var;
        this.o = new RectF();
        this.p = new Rect();
    }

    @Override
    public final int g(float f, float f2) {
        sz0 c;
        vz0 vz0Var = this.q;
        if (vz0Var.b) {
            ArrayList<uz0> tabs = vz0Var.getTabs();
            if (!tabs.isEmpty() && (c = vz0Var.c(tabs.get(0))) != null) {
                float c2 = c.c();
                RectF rectF = this.o;
                vz0Var.d(rectF, c2);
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
        vz0 vz0Var = this.q;
        if (vz0Var.b) {
            ArrayList<uz0> tabs = vz0Var.getTabs();
            if (tabs.isEmpty() || vz0Var.c(tabs.get(0)) == null) {
                return;
            }
            arrayList.add(1);
            arrayList.add(2);
        }
    }

    @Override
    public final boolean k(int i, int i2) {
        if (i2 == 16) {
            vz0 vz0Var = this.q;
            ArrayList<uz0> tabs = vz0Var.getTabs();
            if (!tabs.isEmpty()) {
                uz0 uz0Var = tabs.get(0);
                if (i == 1) {
                    vz0Var.b();
                    return true;
                } else if (i == 2) {
                    vz0Var.g(uz0Var, new ao0((byte) 2));
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void l(int i, v4 v4Var) {
        uz0 uz0Var;
        sz0 c;
        String k;
        String k2;
        vz0 vz0Var = this.q;
        ArrayList<uz0> tabs = vz0Var.getTabs();
        if (tabs.isEmpty()) {
            uz0Var = null;
        } else {
            uz0Var = tabs.get(0);
        }
        if (uz0Var == null) {
            c = null;
        } else {
            c = vz0Var.c(uz0Var);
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
        vz0Var.d(rectF, c2);
        if (uz0Var.b() != null) {
            str = uz0Var.b();
        }
        if (i == 2) {
            Rect bounds = c.l.getBounds();
            rect.set((int) (rectF.left + bounds.left), (int) (rectF.centerY() + bounds.top), (int) (rectF.left + bounds.right), (int) (rectF.centerY() + bounds.bottom));
            v4Var.h(rect);
            if (TextUtils.isEmpty(str)) {
                k2 = on6.M0(2131752000, null);
            } else {
                k2 = y40.k(new StringBuilder(on6.M0(2131752000, null)), ", ", str);
            }
            v4Var.j(k2);
            return;
        }
        rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        v4Var.h(rect);
        if (TextUtils.isEmpty(str)) {
            k = on6.M0(2131747423, null);
        } else {
            k = y40.k(new StringBuilder(on6.M0(2131747423, null)), ", ", str);
        }
        v4Var.j(k);
    }
}
