package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.io.Serializable;
import org.telegram.ui.ActionBar.a;
public final class rka implements xmc, ymc, wz7 {
    public final ala a;

    public rka(ala alaVar) {
        this.a = alaVar;
    }

    @Override
    public final Boolean i(iic iicVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.k0(iicVar, view));
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.j0((iic) obj);
    }

    @Override
    public final pdd r1(View view, pdd pddVar) {
        vw5 I0 = bm.I0(pddVar, false);
        int i = I0.d;
        ala alaVar = this.a;
        alaVar.e0 = i;
        int i2 = I0.b;
        if (alaVar.Q != null) {
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i2;
            ViewGroup.LayoutParams layoutParams = alaVar.Q.getLayoutParams();
            if (layoutParams.height != currentActionBarHeight) {
                layoutParams.height = currentActionBarHeight;
                alaVar.Q.setLayoutParams(layoutParams);
            }
        }
        oh0.i(alaVar.c, i2, i, bm.M(12.0f), alaVar.f0);
        return pdd.b;
    }
}
