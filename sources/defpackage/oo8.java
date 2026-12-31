package defpackage;

import android.view.View;
import java.io.Serializable;
public final class oo8 implements te, wjf {
    public final byte a;
    public final qo8 b;

    public oo8(qo8 qo8Var, byte b) {
        this.a = b;
        this.b = qo8Var;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        if (((aff) obj).d == 1) {
            vre vreVar = (vre) view;
            boolean z = !vreVar.e.h;
            qo8 qo8Var = this.b;
            qo8Var.n = z;
            vreVar.setChecked(z);
            qo8Var.d.j3.O(true);
            qo8Var.e0(true);
        }
    }

    @Override
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        qo8 qo8Var = this.b;
        switch (b) {
            case 0:
                qo8Var.k0();
                return;
            default:
                qo8Var.finishFragment();
                return;
        }
    }
}
