package defpackage;

import android.view.View;
import java.io.Serializable;
public final class jz8 implements we, axc {
    public final byte a;
    public final kz8 b;

    public jz8(kz8 kz8Var, byte b) {
        this.a = b;
        this.b = kz8Var;
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        if (((yrc) obj).d == 1) {
            a4c a4cVar = (a4c) view;
            boolean z = !a4cVar.e.h;
            kz8 kz8Var = this.b;
            kz8Var.n = z;
            a4cVar.setChecked(z);
            kz8Var.d.j3.O(true);
            kz8Var.g0(true);
        }
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        kz8 kz8Var = this.b;
        switch (b) {
            case 0:
                kz8Var.k0();
                return;
            default:
                kz8Var.finishFragment();
                return;
        }
    }
}
