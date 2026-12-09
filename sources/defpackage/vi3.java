package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class vi3 extends oa {
    public final boolean d;
    public final qk3 e;

    public vi3(qk3 qk3Var, boolean z) {
        this.e = qk3Var;
        this.d = z;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        return false;
    }

    @Override
    public final int b() {
        ArrayList arrayList;
        boolean z = this.d;
        qk3 qk3Var = this.e;
        if (z) {
            arrayList = qk3Var.E;
        } else {
            arrayList = qk3Var.y;
        }
        return arrayList.size();
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
        yi3 yi3Var = (yi3) ig9Var.a;
        yi3Var.b = i;
        boolean z = this.d;
        qk3 qk3Var = this.e;
        if (z) {
            yi3Var.setDialogId(((wi3) qk3Var.E.get(i)).c);
        } else {
            yi3Var.setDialogId(((wi3) qk3Var.y.get(i)).c);
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        yi3 yi3Var = new yi3(this.e, viewGroup.getContext());
        boolean z = this.d;
        yi3Var.O = z;
        if (z) {
            yi3Var.d(1.0f, 1.0f, 0.0f, false);
        }
        return new ig9(yi3Var);
    }
}
