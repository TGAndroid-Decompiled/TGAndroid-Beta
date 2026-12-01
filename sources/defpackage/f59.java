package defpackage;

import android.view.View;
import java.io.Serializable;
public final class f59 implements nhc, ohc {
    public final k59 a;

    @Override
    public final Boolean e(cdc cdcVar, View view, Integer num, Float f, Float f2) {
        boolean z = false;
        if (cdcVar.a == 16) {
            Object obj = cdcVar.H;
            if (!(obj instanceof n59) || !((n59) obj).g) {
                this.a.h0(cdcVar, view);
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
        this.a.f0((cdc) obj, (View) obj2);
    }
}
