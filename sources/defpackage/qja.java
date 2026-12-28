package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.io.Serializable;
import org.telegram.ui.ActionBar.a;
public final class qja implements b8f, c8f, c08 {
    public final zja a;

    public qja(zja zjaVar) {
        this.a = zjaVar;
    }

    @Override
    public final Boolean f(d3f d3fVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.r0(d3fVar, view));
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.q0((d3f) obj);
    }

    @Override
    public final g0g q1(View view, g0g g0gVar) {
        dx5 J0 = nm.J0(g0gVar, false);
        int i = J0.d;
        zja zjaVar = this.a;
        zjaVar.g0 = i;
        int i2 = J0.b;
        if (zjaVar.T != null) {
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i2;
            ViewGroup.LayoutParams layoutParams = zjaVar.T.getLayoutParams();
            if (layoutParams.height != currentActionBarHeight) {
                layoutParams.height = currentActionBarHeight;
                zjaVar.T.setLayoutParams(layoutParams);
            }
        }
        di0.i(zjaVar.c, i2, i, nm.M(12.0f), zjaVar.h0);
        return g0g.b;
    }
}
