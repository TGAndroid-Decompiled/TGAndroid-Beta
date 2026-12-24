package defpackage;

import android.view.View;
import java.io.Serializable;
public final class mi9 implements iyc, jyc {
    public final ri9 a;

    @Override
    public final Boolean e(htc htcVar, View view, Integer num, Float f, Float f2) {
        boolean z = false;
        if (htcVar.a == 16) {
            Object obj = htcVar.H;
            if (!(obj instanceof ui9) || !((ui9) obj).g) {
                this.a.p0(htcVar, view);
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.n0((htc) obj, (View) obj2);
    }
}
