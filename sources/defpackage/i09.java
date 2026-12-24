package defpackage;

import android.view.View;
import java.io.Serializable;
public final class i09 implements we, iyc {
    public final byte a;
    public final j09 b;

    public i09(j09 j09Var, byte b) {
        this.a = b;
        this.b = j09Var;
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        if (((htc) obj).d == 1) {
            g5c g5cVar = (g5c) view;
            boolean z = !g5cVar.e.h;
            j09 j09Var = this.b;
            j09Var.n = z;
            g5cVar.setChecked(z);
            j09Var.d.j3.O(true);
            j09Var.g0(true);
        }
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        j09 j09Var = this.b;
        switch (b) {
            case 0:
                j09Var.k0();
                return;
            default:
                j09Var.finishFragment();
                return;
        }
    }
}
