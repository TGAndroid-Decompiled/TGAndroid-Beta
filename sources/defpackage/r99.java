package defpackage;

import android.view.View;
import java.io.Serializable;
public final class r99 implements omc, pmc {
    public final w99 a;

    @Override
    public final Boolean i(zhc zhcVar, View view, Integer num, Float f, Float f2) {
        boolean z = false;
        if (zhcVar.a == 16) {
            Object obj = zhcVar.H;
            if (!(obj instanceof z99) || !((z99) obj).g) {
                this.a.j0(zhcVar, view);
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
        this.a.h0((zhc) obj, (View) obj2);
    }
}
