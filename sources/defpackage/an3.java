package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class an3 extends oa {
    public final boolean d;
    public final vo3 e;

    public an3(vo3 vo3Var, boolean z) {
        this.e = vo3Var;
        this.d = z;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        return false;
    }

    @Override
    public final int b() {
        ArrayList arrayList;
        boolean z = this.d;
        vo3 vo3Var = this.e;
        if (z) {
            arrayList = vo3Var.H;
        } else {
            arrayList = vo3Var.y;
        }
        return arrayList.size();
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        dn3 dn3Var = (dn3) vp9Var.a;
        dn3Var.b = i;
        boolean z = this.d;
        vo3 vo3Var = this.e;
        if (z) {
            dn3Var.setDialogId(((bn3) vo3Var.H.get(i)).c);
        } else {
            dn3Var.setDialogId(((bn3) vo3Var.y.get(i)).c);
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        dn3 dn3Var = new dn3(this.e, viewGroup.getContext());
        boolean z = this.d;
        dn3Var.R = z;
        if (z) {
            dn3Var.d(1.0f, 1.0f, 0.0f, false);
        }
        return new vp9(dn3Var);
    }
}
