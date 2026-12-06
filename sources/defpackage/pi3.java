package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class pi3 extends na {
    public final boolean d;
    public final mk3 e;

    public pi3(mk3 mk3Var, boolean z) {
        this.e = mk3Var;
        this.d = z;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        return false;
    }

    @Override
    public final int b() {
        ArrayList arrayList;
        boolean z = this.d;
        mk3 mk3Var = this.e;
        if (z) {
            arrayList = mk3Var.E;
        } else {
            arrayList = mk3Var.y;
        }
        return arrayList.size();
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        si3 si3Var = (si3) ef9Var.a;
        si3Var.b = i;
        boolean z = this.d;
        mk3 mk3Var = this.e;
        if (z) {
            si3Var.setDialogId(((qi3) mk3Var.E.get(i)).c);
        } else {
            si3Var.setDialogId(((qi3) mk3Var.y.get(i)).c);
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        si3 si3Var = new si3(this.e, viewGroup.getContext());
        boolean z = this.d;
        si3Var.O = z;
        if (z) {
            si3Var.d(1.0f, 1.0f, 0.0f, false);
        }
        return new ef9(si3Var);
    }
}
