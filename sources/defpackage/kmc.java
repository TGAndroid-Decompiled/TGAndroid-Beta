package defpackage;

import android.view.View;
import java.io.Serializable;
public final class kmc implements aqc, bqc {
    public final lmc a;

    @Override
    public final Boolean d(ykc ykcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.c0(ykcVar, view));
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.b0((ykc) obj, (View) obj2);
    }
}
