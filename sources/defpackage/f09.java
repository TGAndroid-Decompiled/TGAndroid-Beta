package defpackage;

import android.view.View;
import java.io.Serializable;
public final class f09 implements ve, ohe {
    public final byte a;
    public final g09 b;

    public f09(g09 g09Var, byte b) {
        this.a = b;
        this.b = g09Var;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        if (((lce) obj).d == 1) {
            lod lodVar = (lod) view;
            boolean z = !lodVar.e.h;
            g09 g09Var = this.b;
            g09Var.n = z;
            lodVar.setChecked(z);
            g09Var.d.j3.O(true);
            g09Var.h0(true);
        }
    }

    @Override
    public final void o(df dfVar, int i) {
        byte b = this.a;
        g09 g09Var = this.b;
        switch (b) {
            case 0:
                g09Var.l0();
                return;
            default:
                g09Var.finishFragment();
                return;
        }
    }
}
