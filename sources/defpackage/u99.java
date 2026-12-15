package defpackage;

import android.view.View;
import java.io.Serializable;
public final class u99 implements vmc, wmc {
    public final z99 a;

    @Override
    public final Boolean i(gic gicVar, View view, Integer num, Float f, Float f2) {
        boolean z = false;
        if (gicVar.a == 16) {
            Object obj = gicVar.H;
            if (!(obj instanceof ca9) || !((ca9) obj).g) {
                this.a.j0(gicVar, view);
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
        this.a.h0((gic) obj, (View) obj2);
    }
}
