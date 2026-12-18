package defpackage;

import android.view.View;
import java.io.Serializable;
public final class sg9 implements wvc, xvc {
    public final xg9 a;

    @Override
    public final Boolean e(zqc zqcVar, View view, Integer num, Float f, Float f2) {
        boolean z = false;
        if (zqcVar.a == 16) {
            Object obj = zqcVar.H;
            if (!(obj instanceof ah9) || !((ah9) obj).g) {
                this.a.p0(zqcVar, view);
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
        this.a.n0((zqc) obj, (View) obj2);
    }
}
