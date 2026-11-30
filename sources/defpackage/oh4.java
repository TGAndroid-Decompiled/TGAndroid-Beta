package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class oh4 extends k99 {
    public final vh4 c;

    public oh4(vh4 vh4Var) {
        this.c = vh4Var;
    }

    @Override
    public final boolean D(na9 na9Var) {
        return true;
    }

    @Override
    public final int b() {
        vh4 vh4Var = this.c;
        ArrayList arrayList = vh4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + (!vh4Var.O ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        if (i >= this.c.f.size()) {
            return 3;
        }
        return 0;
    }

    @Override
    public final void t(na9 na9Var, int i) {
        boolean z;
        boolean z2;
        if (na9Var.f == 0) {
            xf3 xf3Var = (xf3) na9Var.a;
            vh4 vh4Var = this.c;
            y57 y57Var = (y57) vh4Var.f.get(i);
            xf3Var.P = vh4Var.q0;
            xf3Var.e0(y57.B0(y57Var.k), y57Var, y57Var.k.date, false, false);
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            xf3Var.t2 = z;
            if (xf3Var.getMessage() != null && xf3Var.getMessage().e1() == y57Var.e1()) {
                z2 = true;
            } else {
                z2 = false;
            }
            xf3Var.getViewTreeObserver().addOnPreDrawListener(new x32(this, xf3Var, y57Var, z2, (byte) 1));
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        xl3 xl3Var;
        ?? r2;
        if (i != 0) {
            if (i != 3) {
                r2 = new m65(viewGroup.getContext(), null);
                r2.setText(sc6.M0(2131745476, null));
                return uv6.h(r2, r2, -1, -2);
            }
            ?? pl4Var = new pl4(viewGroup.getContext(), null);
            pl4Var.setIsSingleCell(true);
            pl4Var.setViewType(1);
            xl3Var = pl4Var;
        } else {
            xl3Var = new xl3((byte) 1, viewGroup.getContext(), true);
        }
        r2 = xl3Var;
        return uv6.h(r2, r2, -1, -2);
    }
}
