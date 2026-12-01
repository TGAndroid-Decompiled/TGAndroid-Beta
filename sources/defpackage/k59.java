package defpackage;

import android.view.View;
import java.io.Serializable;
public final class k59 implements thc, uhc {
    public final p59 a;

    @Override
    public final Boolean e(hdc hdcVar, View view, Integer num, Float f, Float f2) {
        boolean z = false;
        if (hdcVar.a == 16) {
            Object obj = hdcVar.H;
            if (!(obj instanceof s59) || !((s59) obj).g) {
                this.a.i0(hdcVar, view);
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.g0((hdc) obj, (View) obj2);
    }
}
