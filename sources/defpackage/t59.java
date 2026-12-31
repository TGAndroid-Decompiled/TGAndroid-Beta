package defpackage;

import android.view.View;
import java.io.Serializable;
public final class t59 implements wjf, xjf {
    public final y59 a;

    @Override
    public final Boolean f(aff affVar, View view, Integer num, Float f, Float f2) {
        boolean z = false;
        if (affVar.a == 16) {
            Object obj = affVar.H;
            if (!(obj instanceof b69) || !((b69) obj).g) {
                this.a.p0(affVar, view);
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
        this.a.n0((aff) obj, (View) obj2);
    }
}
