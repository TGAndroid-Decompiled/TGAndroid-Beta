package defpackage;

import android.view.View;
import java.io.Serializable;
public final class mo8 implements md, nic {
    public final byte a;
    public final no8 b;

    public mo8(no8 no8Var, byte b) {
        this.a = b;
        this.b = no8Var;
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        if (((bec) obj).d == 1) {
            tqb tqbVar = (tqb) view;
            boolean z = !tqbVar.e.h;
            no8 no8Var = this.b;
            no8Var.n = z;
            tqbVar.setChecked(z);
            no8Var.d.g3.O(true);
            no8Var.Z(true);
        }
    }

    @Override
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        no8 no8Var = this.b;
        switch (b) {
            case 0:
                no8Var.d0();
                return;
            default:
                no8Var.finishFragment();
                return;
        }
    }
}
