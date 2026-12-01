package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.io.Serializable;
import org.telegram.ui.ActionBar.a;
public final class hga implements qhc, rhc, uv7 {
    public final qga a;

    public hga(qga qgaVar) {
        this.a = qgaVar;
    }

    @Override
    public final Boolean e(fdc fdcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.i0(fdcVar, view));
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.h0((fdc) obj);
    }

    @Override
    public final e8d q0(View view, e8d e8dVar) {
        lt5 I0 = gl.I0(e8dVar, false);
        int i = I0.d;
        qga qgaVar = this.a;
        qgaVar.d0 = i;
        int i2 = I0.b;
        if (qgaVar.Q != null) {
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i2;
            ViewGroup.LayoutParams layoutParams = qgaVar.Q.getLayoutParams();
            if (layoutParams.height != currentActionBarHeight) {
                layoutParams.height = currentActionBarHeight;
                qgaVar.Q.setLayoutParams(layoutParams);
            }
        }
        pg0.i(qgaVar.c, i2, i, gl.M(12.0f), qgaVar.e0);
        return e8d.b;
    }
}
