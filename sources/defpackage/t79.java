package defpackage;

import android.view.View;
import java.io.Serializable;
public final class t79 implements kkc, lkc {
    public final z79 a;

    @Override
    public final Boolean h(yfc yfcVar, View view, Integer num, Float f, Float f2) {
        boolean z = false;
        if (yfcVar.a == 16) {
            Object obj = yfcVar.H;
            if (!(obj instanceof c89) || !((c89) obj).g) {
                this.a.i0(yfcVar, view);
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.g0((yfc) obj, (View) obj2);
    }
}
