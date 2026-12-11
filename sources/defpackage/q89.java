package defpackage;

import android.view.View;
import java.io.Serializable;
public final class q89 implements vkc, wkc {
    public final v89 a;

    @Override
    public final Boolean h(ggc ggcVar, View view, Integer num, Float f, Float f2) {
        boolean z = false;
        if (ggcVar.a == 16) {
            Object obj = ggcVar.H;
            if (!(obj instanceof y89) || !((y89) obj).g) {
                this.a.j0(ggcVar, view);
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.h0((ggc) obj, (View) obj2);
    }
}
