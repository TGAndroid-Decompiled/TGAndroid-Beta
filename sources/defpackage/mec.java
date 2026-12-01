package defpackage;

import android.view.View;
import java.io.Serializable;
public final class mec implements nhc, ohc {
    public final nec a;

    @Override
    public final Boolean e(cdc cdcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.b0(cdcVar, view));
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.a0((cdc) obj, (View) obj2);
    }
}
