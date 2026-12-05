package defpackage;

import android.view.View;
import java.io.Serializable;
public final class k79 implements dkc, ekc {
    public final q79 a;

    @Override
    public final Boolean e(rfc rfcVar, View view, Integer num, Float f, Float f2) {
        boolean z = false;
        if (rfcVar.a == 16) {
            Object obj = rfcVar.H;
            if (!(obj instanceof t79) || !((t79) obj).g) {
                this.a.i0(rfcVar, view);
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.g0((rfc) obj, (View) obj2);
    }
}
