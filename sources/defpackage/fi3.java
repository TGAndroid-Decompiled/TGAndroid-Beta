package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class fi3 extends oa {
    public final boolean d;
    public final bk3 e;

    public fi3(bk3 bk3Var, boolean z) {
        this.e = bk3Var;
        this.d = z;
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        return false;
    }

    @Override
    public final int b() {
        ArrayList arrayList;
        boolean z = this.d;
        bk3 bk3Var = this.e;
        if (z) {
            arrayList = bk3Var.H;
        } else {
            arrayList = bk3Var.y;
        }
        return arrayList.size();
    }

    @Override
    public final void t(rc9 rc9Var, int i) {
        ii3 ii3Var = (ii3) rc9Var.a;
        ii3Var.b = i;
        boolean z = this.d;
        bk3 bk3Var = this.e;
        if (z) {
            ii3Var.setDialogId(((gi3) bk3Var.H.get(i)).c);
        } else {
            ii3Var.setDialogId(((gi3) bk3Var.y.get(i)).c);
        }
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        ii3 ii3Var = new ii3(this.e, viewGroup.getContext());
        boolean z = this.d;
        ii3Var.R = z;
        if (z) {
            ii3Var.d(1.0f, 1.0f, 0.0f, false);
        }
        return new rc9(ii3Var);
    }
}
