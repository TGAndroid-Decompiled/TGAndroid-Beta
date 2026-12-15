package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class hj3 extends oa {
    public final boolean d;
    public final dl3 e;

    public hj3(dl3 dl3Var, boolean z) {
        this.e = dl3Var;
        this.d = z;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        return false;
    }

    @Override
    public final int b() {
        ArrayList arrayList;
        boolean z = this.d;
        dl3 dl3Var = this.e;
        if (z) {
            arrayList = dl3Var.E;
        } else {
            arrayList = dl3Var.y;
        }
        return arrayList.size();
    }

    @Override
    public final void t(fh9 fh9Var, int i) {
        kj3 kj3Var = (kj3) fh9Var.a;
        kj3Var.b = i;
        boolean z = this.d;
        dl3 dl3Var = this.e;
        if (z) {
            kj3Var.setDialogId(((ij3) dl3Var.E.get(i)).c);
        } else {
            kj3Var.setDialogId(((ij3) dl3Var.y.get(i)).c);
        }
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        kj3 kj3Var = new kj3(this.e, viewGroup.getContext());
        boolean z = this.d;
        kj3Var.O = z;
        if (z) {
            kj3Var.d(1.0f, 1.0f, 0.0f, false);
        }
        return new fh9(kj3Var);
    }
}
