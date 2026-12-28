package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class vj3 extends ma {
    public final boolean d;
    public final ql3 e;

    public vj3(ql3 ql3Var, boolean z) {
        this.e = ql3Var;
        this.d = z;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        return false;
    }

    @Override
    public final int b() {
        ArrayList arrayList;
        boolean z = this.d;
        ql3 ql3Var = this.e;
        if (z) {
            arrayList = ql3Var.H;
        } else {
            arrayList = ql3Var.y;
        }
        return arrayList.size();
    }

    @Override
    public final void t(kg9 kg9Var, int i) {
        yj3 yj3Var = (yj3) kg9Var.a;
        yj3Var.b = i;
        boolean z = this.d;
        ql3 ql3Var = this.e;
        if (z) {
            yj3Var.setDialogId(((wj3) ql3Var.H.get(i)).c);
        } else {
            yj3Var.setDialogId(((wj3) ql3Var.y.get(i)).c);
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        yj3 yj3Var = new yj3(this.e, viewGroup.getContext());
        boolean z = this.d;
        yj3Var.R = z;
        if (z) {
            yj3Var.d(1.0f, 1.0f, 0.0f, false);
        }
        return new kg9(yj3Var);
    }
}
