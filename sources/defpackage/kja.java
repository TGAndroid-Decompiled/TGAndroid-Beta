package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.io.Serializable;
import org.telegram.ui.ActionBar.a;
public final class kja implements elc, flc, gz7 {
    public final tja a;

    public kja(tja tjaVar) {
        this.a = tjaVar;
    }

    @Override
    public final sbd f0(View view, sbd sbdVar) {
        yv5 I0 = bm.I0(sbdVar, false);
        int i = I0.d;
        tja tjaVar = this.a;
        tjaVar.e0 = i;
        int i2 = I0.b;
        if (tjaVar.Q != null) {
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i2;
            ViewGroup.LayoutParams layoutParams = tjaVar.Q.getLayoutParams();
            if (layoutParams.height != currentActionBarHeight) {
                layoutParams.height = currentActionBarHeight;
                tjaVar.Q.setLayoutParams(layoutParams);
            }
        }
        nh0.i(tjaVar.c, i2, i, bm.M(12.0f), tjaVar.f0);
        return sbd.b;
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.i0((sgc) obj);
    }

    @Override
    public final Boolean j(sgc sgcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.j0(sgcVar, view));
    }
}
