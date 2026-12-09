package defpackage;

import android.view.View;
import java.io.Serializable;
public final class ir8 implements vd, elc {
    public final byte a;
    public final jr8 b;

    public ir8(jr8 jr8Var, byte b) {
        this.a = b;
        this.b = jr8Var;
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        if (((sgc) obj).d == 1) {
            ktb ktbVar = (ktb) view;
            boolean z = !ktbVar.e.h;
            jr8 jr8Var = this.b;
            jr8Var.n = z;
            ktbVar.setChecked(z);
            jr8Var.d.h3.O(true);
            jr8Var.Z(true);
        }
    }

    @Override
    public final void m(de deVar, int i) {
        byte b = this.a;
        jr8 jr8Var = this.b;
        switch (b) {
            case 0:
                jr8Var.d0();
                return;
            default:
                jr8Var.finishFragment();
                return;
        }
    }
}
