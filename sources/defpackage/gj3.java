package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class gj3 extends oa {
    public final boolean d;
    public final cl3 e;

    public gj3(cl3 cl3Var, boolean z) {
        this.e = cl3Var;
        this.d = z;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        return false;
    }

    @Override
    public final int b() {
        ArrayList arrayList;
        boolean z = this.d;
        cl3 cl3Var = this.e;
        if (z) {
            arrayList = cl3Var.E;
        } else {
            arrayList = cl3Var.y;
        }
        return arrayList.size();
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        jj3 jj3Var = (jj3) cj9Var.a;
        jj3Var.b = i;
        boolean z = this.d;
        cl3 cl3Var = this.e;
        if (z) {
            jj3Var.setDialogId(((hj3) cl3Var.E.get(i)).c);
        } else {
            jj3Var.setDialogId(((hj3) cl3Var.y.get(i)).c);
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        jj3 jj3Var = new jj3(this.e, viewGroup.getContext());
        boolean z = this.d;
        jj3Var.O = z;
        if (z) {
            jj3Var.d(1.0f, 1.0f, 0.0f, false);
        }
        return new cj9(jj3Var);
    }
}
