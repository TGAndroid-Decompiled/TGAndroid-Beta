package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.io.Serializable;
import org.telegram.ui.ActionBar.a;
public final class tka implements anc, bnc, yz7 {
    public final cla a;

    public tka(cla claVar) {
        this.a = claVar;
    }

    @Override
    public final Boolean i(kic kicVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.k0(kicVar, view));
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.j0((kic) obj);
    }

    @Override
    public final rdd r1(View view, rdd rddVar) {
        xw5 I0 = bm.I0(rddVar, false);
        int i = I0.d;
        cla claVar = this.a;
        claVar.e0 = i;
        int i2 = I0.b;
        if (claVar.Q != null) {
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i2;
            ViewGroup.LayoutParams layoutParams = claVar.Q.getLayoutParams();
            if (layoutParams.height != currentActionBarHeight) {
                layoutParams.height = currentActionBarHeight;
                claVar.Q.setLayoutParams(layoutParams);
            }
        }
        oh0.i(claVar.c, i2, i, bm.M(12.0f), claVar.f0);
        return rdd.b;
    }
}
