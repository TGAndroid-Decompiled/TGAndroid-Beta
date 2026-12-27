package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.io.Serializable;
import org.telegram.ui.ActionBar.a;
public final class aua implements ohe, phe, s78 {
    public final jua a;

    public aua(jua juaVar) {
        this.a = juaVar;
    }

    @Override
    public final w9f D1(View view, w9f w9fVar) {
        t26 J0 = an.J0(w9fVar, false);
        int i = J0.d;
        jua juaVar = this.a;
        juaVar.g0 = i;
        int i2 = J0.b;
        if (juaVar.T != null) {
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i2;
            ViewGroup.LayoutParams layoutParams = juaVar.T.getLayoutParams();
            if (layoutParams.height != currentActionBarHeight) {
                layoutParams.height = currentActionBarHeight;
                juaVar.T.setLayoutParams(layoutParams);
            }
        }
        wi0.i(juaVar.c, i2, i, an.M(12.0f), juaVar.h0);
        return w9f.b;
    }

    @Override
    public final Boolean e(lce lceVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.r0(lceVar, view));
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.q0((lce) obj);
    }
}
