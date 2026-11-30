package defpackage;

import android.view.View;
import java.io.Serializable;
public final class kdc implements lgc, mgc {
    public final ldc a;

    @Override
    public final Boolean e(acc accVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.b0(accVar, view));
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.a0((acc) obj, (View) obj2);
    }
}
