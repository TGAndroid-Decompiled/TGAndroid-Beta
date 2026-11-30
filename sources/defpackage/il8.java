package defpackage;

import android.view.View;
import java.io.Serializable;
public final class il8 implements ed, efc {
    public final byte a;
    public final kl8 b;

    public il8(kl8 kl8Var, byte b) {
        this.a = b;
        this.b = kl8Var;
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        if (((tac) obj).d == 1) {
            lnb lnbVar = (lnb) view;
            boolean z = !lnbVar.e.h;
            kl8 kl8Var = this.b;
            kl8Var.n = z;
            lnbVar.setChecked(z);
            kl8Var.d.g3.O(true);
            kl8Var.X(true);
        }
    }

    @Override
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        kl8 kl8Var = this.b;
        switch (b) {
            case 0:
                kl8Var.b0();
                return;
            default:
                kl8Var.finishFragment();
                return;
        }
    }
}
