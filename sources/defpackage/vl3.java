package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class vl3 extends oa {
    public final boolean d;
    public final qn3 e;

    public vl3(qn3 qn3Var, boolean z) {
        this.e = qn3Var;
        this.d = z;
    }

    @Override
    public final boolean D(co9 co9Var) {
        return false;
    }

    @Override
    public final int b() {
        ArrayList arrayList;
        boolean z = this.d;
        qn3 qn3Var = this.e;
        if (z) {
            arrayList = qn3Var.H;
        } else {
            arrayList = qn3Var.y;
        }
        return arrayList.size();
    }

    @Override
    public final void t(co9 co9Var, int i) {
        yl3 yl3Var = (yl3) co9Var.a;
        yl3Var.b = i;
        boolean z = this.d;
        qn3 qn3Var = this.e;
        if (z) {
            yl3Var.setDialogId(((wl3) qn3Var.H.get(i)).c);
        } else {
            yl3Var.setDialogId(((wl3) qn3Var.y.get(i)).c);
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        yl3 yl3Var = new yl3(this.e, viewGroup.getContext());
        boolean z = this.d;
        yl3Var.R = z;
        if (z) {
            yl3Var.d(1.0f, 1.0f, 0.0f, false);
        }
        return new co9(yl3Var);
    }
}
