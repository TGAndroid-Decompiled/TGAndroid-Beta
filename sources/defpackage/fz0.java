package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import java.util.ArrayList;
public final class fz0 extends la4 {
    public final RectF o;
    public final Rect p;
    public final hz0 q;

    public fz0(hz0 hz0Var, hz0 hz0Var2) {
        super(hz0Var2);
        this.q = hz0Var;
        this.o = new RectF();
        this.p = new Rect();
    }

    @Override
    public final int g(float f, float f2) {
        ez0 c;
        hz0 hz0Var = this.q;
        if (hz0Var.b) {
            ArrayList<gz0> tabs = hz0Var.getTabs();
            if (!tabs.isEmpty() && (c = hz0Var.c(tabs.get(0))) != null) {
                float c2 = c.c();
                RectF rectF = this.o;
                hz0Var.d(rectF, c2);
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
        hz0 hz0Var = this.q;
        if (hz0Var.b) {
            ArrayList<gz0> tabs = hz0Var.getTabs();
            if (tabs.isEmpty() || hz0Var.c(tabs.get(0)) == null) {
                return;
            }
            arrayList.add(1);
            arrayList.add(2);
        }
    }

    @Override
    public final boolean k(int i, int i2) {
        if (i2 == 16) {
            hz0 hz0Var = this.q;
            ArrayList<gz0> tabs = hz0Var.getTabs();
            if (!tabs.isEmpty()) {
                gz0 gz0Var = tabs.get(0);
                if (i == 1) {
                    hz0Var.b();
                    return true;
                } else if (i == 2) {
                    hz0Var.g(gz0Var, new jn0((byte) 2));
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void l(int i, v4 v4Var) {
        gz0 gz0Var;
        ez0 c;
        String l;
        String l2;
        hz0 hz0Var = this.q;
        ArrayList<gz0> tabs = hz0Var.getTabs();
        if (tabs.isEmpty()) {
            gz0Var = null;
        } else {
            gz0Var = tabs.get(0);
        }
        if (gz0Var == null) {
            c = null;
        } else {
            c = hz0Var.c(gz0Var);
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
        hz0Var.d(rectF, c2);
        if (gz0Var.b() != null) {
            str = gz0Var.b();
        }
        if (i == 2) {
            Rect bounds = c.l.getBounds();
            rect.set((int) (rectF.left + bounds.left), (int) (rectF.centerY() + bounds.top), (int) (rectF.left + bounds.right), (int) (rectF.centerY() + bounds.bottom));
            v4Var.h(rect);
            if (TextUtils.isEmpty(str)) {
                l2 = ii6.M0(2131752000, null);
            } else {
                l2 = o40.l(new StringBuilder(ii6.M0(2131752000, null)), ", ", str);
            }
            v4Var.j(l2);
            return;
        }
        rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        v4Var.h(rect);
        if (TextUtils.isEmpty(str)) {
            l = ii6.M0(2131747459, null);
        } else {
            l = o40.l(new StringBuilder(ii6.M0(2131747459, null)), ", ", str);
        }
        v4Var.j(l);
    }
}
