package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class qh3 extends ka {
    public final boolean d;
    public final nj3 e;

    public qh3(nj3 nj3Var, boolean z) {
        this.e = nj3Var;
        this.d = z;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        return false;
    }

    @Override
    public final int b() {
        ArrayList arrayList;
        boolean z = this.d;
        nj3 nj3Var = this.e;
        if (z) {
            arrayList = nj3Var.E;
        } else {
            arrayList = nj3Var.y;
        }
        return arrayList.size();
    }

    @Override
    public final void t(yc9 yc9Var, int i) {
        th3 th3Var = (th3) yc9Var.a;
        th3Var.b = i;
        boolean z = this.d;
        nj3 nj3Var = this.e;
        if (z) {
            th3Var.setDialogId(((rh3) nj3Var.E.get(i)).c);
        } else {
            th3Var.setDialogId(((rh3) nj3Var.y.get(i)).c);
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        th3 th3Var = new th3(this.e, viewGroup.getContext());
        boolean z = this.d;
        th3Var.O = z;
        if (z) {
            th3Var.d(1.0f, 1.0f, 0.0f, false);
        }
        return new yc9(th3Var);
    }
}
