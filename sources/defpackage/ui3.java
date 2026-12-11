package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class ui3 extends na {
    public final boolean d;
    public final pk3 e;

    public ui3(pk3 pk3Var, boolean z) {
        this.e = pk3Var;
        this.d = z;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        return false;
    }

    @Override
    public final int b() {
        ArrayList arrayList;
        boolean z = this.d;
        pk3 pk3Var = this.e;
        if (z) {
            arrayList = pk3Var.E;
        } else {
            arrayList = pk3Var.y;
        }
        return arrayList.size();
    }

    @Override
    public final void t(zf9 zf9Var, int i) {
        xi3 xi3Var = (xi3) zf9Var.a;
        xi3Var.b = i;
        boolean z = this.d;
        pk3 pk3Var = this.e;
        if (z) {
            xi3Var.setDialogId(((vi3) pk3Var.E.get(i)).c);
        } else {
            xi3Var.setDialogId(((vi3) pk3Var.y.get(i)).c);
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        xi3 xi3Var = new xi3(this.e, viewGroup.getContext());
        boolean z = this.d;
        xi3Var.O = z;
        if (z) {
            xi3Var.d(1.0f, 1.0f, 0.0f, false);
        }
        return new zf9(xi3Var);
    }
}
