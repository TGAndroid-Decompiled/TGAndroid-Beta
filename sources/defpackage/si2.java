package defpackage;

import android.view.View;
import java.io.Serializable;
public final class si2 implements vd, aqc {
    public final byte a;
    public final wi2 b;

    public si2(wi2 wi2Var, byte b) {
        this.a = b;
        this.b = wi2Var;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.b.e0((ykc) obj, (View) obj2);
    }

    @Override
    public final void u(de deVar, int i) {
        byte b = this.a;
        wi2 wi2Var = this.b;
        switch (b) {
            case 0:
                wi2Var.f0();
                return;
            case 1:
                wi2Var.finishFragment();
                return;
            default:
                wi2Var.f0();
                return;
        }
    }
}
