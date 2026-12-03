package defpackage;

import android.view.View;
import java.io.Serializable;
public final class b69 implements nic, oic {
    public final g69 a;

    @Override
    public final Boolean e(bec becVar, View view, Integer num, Float f, Float f2) {
        boolean z = false;
        if (becVar.a == 16) {
            Object obj = becVar.H;
            if (!(obj instanceof j69) || !((j69) obj).g) {
                this.a.i0(becVar, view);
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.g0((bec) obj, (View) obj2);
    }
}
