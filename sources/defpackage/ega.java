package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.io.Serializable;
import org.telegram.ui.ActionBar.a;
public final class ega implements nhc, ohc, rv7 {
    public final nga a;

    public ega(nga ngaVar) {
        this.a = ngaVar;
    }

    @Override
    public final Boolean e(cdc cdcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.i0(cdcVar, view));
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.h0((cdc) obj);
    }

    @Override
    public final b8d q0(View view, b8d b8dVar) {
        kt5 I0 = gl.I0(b8dVar, false);
        int i = I0.d;
        nga ngaVar = this.a;
        ngaVar.d0 = i;
        int i2 = I0.b;
        if (ngaVar.Q != null) {
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i2;
            ViewGroup.LayoutParams layoutParams = ngaVar.Q.getLayoutParams();
            if (layoutParams.height != currentActionBarHeight) {
                layoutParams.height = currentActionBarHeight;
                ngaVar.Q.setLayoutParams(layoutParams);
            }
        }
        pg0.i(ngaVar.c, i2, i, gl.M(12.0f), ngaVar.e0);
        return b8d.b;
    }
}
