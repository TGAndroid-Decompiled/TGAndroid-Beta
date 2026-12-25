package defpackage;

import android.view.View;
import java.io.Serializable;
public final class mh9 implements axc, bxc {
    public final rh9 a;

    @Override
    public final Boolean e(yrc yrcVar, View view, Integer num, Float f, Float f2) {
        boolean z = false;
        if (yrcVar.a == 16) {
            Object obj = yrcVar.H;
            if (!(obj instanceof uh9) || !((uh9) obj).g) {
                this.a.p0(yrcVar, view);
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
        this.a.n0((yrc) obj, (View) obj2);
    }
}
