package defpackage;

import android.view.View;
import java.io.Serializable;
public final class v99 implements xmc, ymc {
    public final aa9 a;

    @Override
    public final Boolean i(iic iicVar, View view, Integer num, Float f, Float f2) {
        boolean z = false;
        if (iicVar.a == 16) {
            Object obj = iicVar.H;
            if (!(obj instanceof da9) || !((da9) obj).g) {
                this.a.j0(iicVar, view);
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
        this.a.h0((iic) obj, (View) obj2);
    }
}
