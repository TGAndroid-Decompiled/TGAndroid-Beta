package defpackage;

import android.view.View;
import java.io.Serializable;
public final class no8 implements md, oic {
    public final byte a;
    public final oo8 b;

    public no8(oo8 oo8Var, byte b) {
        this.a = b;
        this.b = oo8Var;
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        if (((cec) obj).d == 1) {
            uqb uqbVar = (uqb) view;
            boolean z = !uqbVar.e.h;
            oo8 oo8Var = this.b;
            oo8Var.n = z;
            uqbVar.setChecked(z);
            oo8Var.d.g3.O(true);
            oo8Var.Z(true);
        }
    }

    @Override
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        oo8 oo8Var = this.b;
        switch (b) {
            case 0:
                oo8Var.d0();
                return;
            default:
                oo8Var.finishFragment();
                return;
        }
    }
}
