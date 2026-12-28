package defpackage;

import android.view.View;
import java.io.Serializable;
public final class ur8 implements re, b8f {
    public final byte a;
    public final vr8 b;

    public ur8(vr8 vr8Var, byte b) {
        this.a = b;
        this.b = vr8Var;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        if (((d3f) obj).d == 1) {
            xfe xfeVar = (xfe) view;
            boolean z = !xfeVar.e.h;
            vr8 vr8Var = this.b;
            vr8Var.n = z;
            xfeVar.setChecked(z);
            vr8Var.d.j3.O(true);
            vr8Var.h0(true);
        }
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        vr8 vr8Var = this.b;
        switch (b) {
            case 0:
                vr8Var.l0();
                return;
            default:
                vr8Var.finishFragment();
                return;
        }
    }
}
