package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class ji3 extends la {
    public final boolean d;
    public final gk3 e;

    public ji3(gk3 gk3Var, boolean z) {
        this.e = gk3Var;
        this.d = z;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        return false;
    }

    @Override
    public final int b() {
        ArrayList arrayList;
        boolean z = this.d;
        gk3 gk3Var = this.e;
        if (z) {
            arrayList = gk3Var.E;
        } else {
            arrayList = gk3Var.y;
        }
        return arrayList.size();
    }

    @Override
    public final void t(ue9 ue9Var, int i) {
        mi3 mi3Var = (mi3) ue9Var.a;
        mi3Var.b = i;
        boolean z = this.d;
        gk3 gk3Var = this.e;
        if (z) {
            mi3Var.setDialogId(((ki3) gk3Var.E.get(i)).c);
        } else {
            mi3Var.setDialogId(((ki3) gk3Var.y.get(i)).c);
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        mi3 mi3Var = new mi3(this.e, viewGroup.getContext());
        boolean z = this.d;
        mi3Var.O = z;
        if (z) {
            mi3Var.d(1.0f, 1.0f, 0.0f, false);
        }
        return new ue9(mi3Var);
    }
}
