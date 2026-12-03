package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class ki3 extends la {
    public final boolean d;
    public final hk3 e;

    public ki3(hk3 hk3Var, boolean z) {
        this.e = hk3Var;
        this.d = z;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        return false;
    }

    @Override
    public final int b() {
        ArrayList arrayList;
        boolean z = this.d;
        hk3 hk3Var = this.e;
        if (z) {
            arrayList = hk3Var.E;
        } else {
            arrayList = hk3Var.y;
        }
        return arrayList.size();
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        ni3 ni3Var = (ni3) pd9Var.a;
        ni3Var.b = i;
        boolean z = this.d;
        hk3 hk3Var = this.e;
        if (z) {
            ni3Var.setDialogId(((li3) hk3Var.E.get(i)).c);
        } else {
            ni3Var.setDialogId(((li3) hk3Var.y.get(i)).c);
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        ni3 ni3Var = new ni3(this.e, viewGroup.getContext());
        boolean z = this.d;
        ni3Var.O = z;
        if (z) {
            ni3Var.d(1.0f, 1.0f, 0.0f, false);
        }
        return new pd9(ni3Var);
    }
}
