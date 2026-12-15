package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.io.Serializable;
import org.telegram.ui.ActionBar.a;
public final class nka implements omc, pmc, sz7 {
    public final wka a;

    public nka(wka wkaVar) {
        this.a = wkaVar;
    }

    @Override
    public final Boolean i(zhc zhcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.k0(zhcVar, view));
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.j0((zhc) obj);
    }

    @Override
    public final edd r1(View view, edd eddVar) {
        sw5 I0 = bm.I0(eddVar, false);
        int i = I0.d;
        wka wkaVar = this.a;
        wkaVar.e0 = i;
        int i2 = I0.b;
        if (wkaVar.Q != null) {
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i2;
            ViewGroup.LayoutParams layoutParams = wkaVar.Q.getLayoutParams();
            if (layoutParams.height != currentActionBarHeight) {
                layoutParams.height = currentActionBarHeight;
                wkaVar.Q.setLayoutParams(layoutParams);
            }
        }
        oh0.i(wkaVar.c, i2, i, bm.M(12.0f), wkaVar.f0);
        return edd.b;
    }
}
