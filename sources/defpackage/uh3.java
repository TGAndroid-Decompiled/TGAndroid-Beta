package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class uh3 extends la {
    public final boolean d;
    public final pj3 e;

    public uh3(pj3 pj3Var, boolean z) {
        this.e = pj3Var;
        this.d = z;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        return false;
    }

    @Override
    public final int b() {
        ArrayList arrayList;
        boolean z = this.d;
        pj3 pj3Var = this.e;
        if (z) {
            arrayList = pj3Var.E;
        } else {
            arrayList = pj3Var.y;
        }
        return arrayList.size();
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        xh3 xh3Var = (xh3) xa9Var.a;
        xh3Var.b = i;
        boolean z = this.d;
        pj3 pj3Var = this.e;
        if (z) {
            xh3Var.setDialogId(((vh3) pj3Var.E.get(i)).c);
        } else {
            xh3Var.setDialogId(((vh3) pj3Var.y.get(i)).c);
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        xh3 xh3Var = new xh3(this.e, viewGroup.getContext());
        boolean z = this.d;
        xh3Var.O = z;
        if (z) {
            xh3Var.d(1.0f, 1.0f, 0.0f, false);
        }
        return new xa9(xh3Var);
    }
}
