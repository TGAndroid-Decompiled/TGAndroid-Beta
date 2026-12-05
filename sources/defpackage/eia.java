package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.io.Serializable;
import org.telegram.ui.ActionBar.a;
public final class eia implements dkc, ekc, ux7 {
    public final nia a;

    public eia(nia niaVar) {
        this.a = niaVar;
    }

    @Override
    public final tad A0(View view, tad tadVar) {
        nu5 I0 = pl.I0(tadVar, false);
        int i = I0.d;
        nia niaVar = this.a;
        niaVar.d0 = i;
        int i2 = I0.b;
        if (niaVar.Q != null) {
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i2;
            ViewGroup.LayoutParams layoutParams = niaVar.Q.getLayoutParams();
            if (layoutParams.height != currentActionBarHeight) {
                layoutParams.height = currentActionBarHeight;
                niaVar.Q.setLayoutParams(layoutParams);
            }
        }
        dh0.i(niaVar.c, i2, i, pl.M(12.0f), niaVar.e0);
        return tad.b;
    }

    @Override
    public final Boolean e(rfc rfcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.j0(rfcVar, view));
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.i0((rfc) obj);
    }
}
