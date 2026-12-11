package defpackage;

import android.view.View;
import java.io.Serializable;
public final class shc implements vkc, wkc {
    public final thc a;

    @Override
    public final Boolean h(ggc ggcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.d0(ggcVar, view));
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.c0((ggc) obj, (View) obj2);
    }
}
