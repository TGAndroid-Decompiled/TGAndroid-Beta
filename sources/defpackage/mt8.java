package defpackage;

import android.view.View;
import java.io.Serializable;
public final class mt8 implements re, sbf {
    public final byte a;
    public final nt8 b;

    public mt8(nt8 nt8Var, byte b) {
        this.a = b;
        this.b = nt8Var;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        if (((v6f) obj).d == 1) {
            tie tieVar = (tie) view;
            boolean z = !tieVar.e.h;
            nt8 nt8Var = this.b;
            nt8Var.n = z;
            tieVar.setChecked(z);
            nt8Var.d.j3.O(true);
            nt8Var.h0(true);
        }
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        nt8 nt8Var = this.b;
        switch (b) {
            case 0:
                nt8Var.l0();
                return;
            default:
                nt8Var.finishFragment();
                return;
        }
    }
}
