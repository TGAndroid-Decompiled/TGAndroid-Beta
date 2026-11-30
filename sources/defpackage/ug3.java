package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class ug3 extends ka {
    public final boolean d;
    public final ri3 e;

    public ug3(ri3 ri3Var, boolean z) {
        this.e = ri3Var;
        this.d = z;
    }

    @Override
    public final boolean D(na9 na9Var) {
        return false;
    }

    @Override
    public final int b() {
        ArrayList arrayList;
        boolean z = this.d;
        ri3 ri3Var = this.e;
        if (z) {
            arrayList = ri3Var.E;
        } else {
            arrayList = ri3Var.y;
        }
        return arrayList.size();
    }

    @Override
    public final void t(na9 na9Var, int i) {
        xg3 xg3Var = (xg3) na9Var.a;
        xg3Var.b = i;
        boolean z = this.d;
        ri3 ri3Var = this.e;
        if (z) {
            xg3Var.setDialogId(((vg3) ri3Var.E.get(i)).c);
        } else {
            xg3Var.setDialogId(((vg3) ri3Var.y.get(i)).c);
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        xg3 xg3Var = new xg3(this.e, viewGroup.getContext());
        boolean z = this.d;
        xg3Var.O = z;
        if (z) {
            xg3Var.d(1.0f, 1.0f, 0.0f, false);
        }
        return new na9(xg3Var);
    }
}
