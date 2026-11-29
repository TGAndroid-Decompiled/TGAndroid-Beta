package defpackage;

import android.view.View;
import java.io.Serializable;
public final class oh2 implements fe, pfc {
    public final byte a;
    public final sh2 b;

    public oh2(sh2 sh2Var, byte b) {
        this.a = b;
        this.b = sh2Var;
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.b.e0((ebc) obj, (View) obj2);
    }

    @Override
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        sh2 sh2Var = this.b;
        switch (b) {
            case 0:
                sh2Var.f0();
                return;
            case 1:
                sh2Var.finishFragment();
                return;
            default:
                sh2Var.f0();
                return;
        }
    }
}
