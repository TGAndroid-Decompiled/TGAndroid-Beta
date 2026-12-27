package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class tm3 extends oa {
    public final boolean d;
    public final oo3 e;

    public tm3(oo3 oo3Var, boolean z) {
        this.e = oo3Var;
        this.d = z;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        return false;
    }

    @Override
    public final int b() {
        ArrayList arrayList;
        boolean z = this.d;
        oo3 oo3Var = this.e;
        if (z) {
            arrayList = oo3Var.H;
        } else {
            arrayList = oo3Var.y;
        }
        return arrayList.size();
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        wm3 wm3Var = (wm3) pp9Var.a;
        wm3Var.b = i;
        boolean z = this.d;
        oo3 oo3Var = this.e;
        if (z) {
            wm3Var.setDialogId(((um3) oo3Var.H.get(i)).c);
        } else {
            wm3Var.setDialogId(((um3) oo3Var.y.get(i)).c);
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        wm3 wm3Var = new wm3(this.e, viewGroup.getContext());
        boolean z = this.d;
        wm3Var.R = z;
        if (z) {
            wm3Var.d(1.0f, 1.0f, 0.0f, false);
        }
        return new pp9(wm3Var);
    }
}
