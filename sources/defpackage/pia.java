package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.io.Serializable;
import org.telegram.ui.ActionBar.a;
public final class pia implements kkc, lkc, by7 {
    public final yia a;

    public pia(yia yiaVar) {
        this.a = yiaVar;
    }

    @Override
    public final Boolean h(yfc yfcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.j0(yfcVar, view));
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.i0((yfc) obj);
    }

    @Override
    public final zad w0(View view, zad zadVar) {
        uu5 I0 = ul.I0(zadVar, false);
        int i = I0.d;
        yia yiaVar = this.a;
        yiaVar.d0 = i;
        int i2 = I0.b;
        if (yiaVar.Q != null) {
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i2;
            ViewGroup.LayoutParams layoutParams = yiaVar.Q.getLayoutParams();
            if (layoutParams.height != currentActionBarHeight) {
                layoutParams.height = currentActionBarHeight;
                yiaVar.Q.setLayoutParams(layoutParams);
            }
        }
        hh0.i(yiaVar.c, i2, i, ul.M(12.0f), yiaVar.e0);
        return zad.b;
    }
}
