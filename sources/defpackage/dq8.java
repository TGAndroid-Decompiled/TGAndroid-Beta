package defpackage;

import android.view.View;
import java.io.Serializable;
public final class dq8 implements td, kkc {
    public final byte a;
    public final eq8 b;

    public dq8(eq8 eq8Var, byte b) {
        this.a = b;
        this.b = eq8Var;
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        if (((yfc) obj).d == 1) {
            osb osbVar = (osb) view;
            boolean z = !osbVar.e.h;
            eq8 eq8Var = this.b;
            eq8Var.n = z;
            osbVar.setChecked(z);
            eq8Var.d.h3.O(true);
            eq8Var.Z(true);
        }
    }

    @Override
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        eq8 eq8Var = this.b;
        switch (b) {
            case 0:
                eq8Var.d0();
                return;
            default:
                eq8Var.finishFragment();
                return;
        }
    }
}
