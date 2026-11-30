package defpackage;

import android.view.View;
import java.io.Serializable;
public final class sm8 implements fd, lgc {
    public final byte a;
    public final tm8 b;

    public sm8(tm8 tm8Var, byte b) {
        this.a = b;
        this.b = tm8Var;
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        if (((acc) obj).d == 1) {
            tob tobVar = (tob) view;
            boolean z = !tobVar.e.h;
            tm8 tm8Var = this.b;
            tm8Var.n = z;
            tobVar.setChecked(z);
            tm8Var.d.g3.O(true);
            tm8Var.Y(true);
        }
    }

    @Override
    public final void u(id idVar, int i) {
        byte b = this.a;
        tm8 tm8Var = this.b;
        switch (b) {
            case 0:
                tm8Var.c0();
                return;
            default:
                tm8Var.finishFragment();
                return;
        }
    }
}
