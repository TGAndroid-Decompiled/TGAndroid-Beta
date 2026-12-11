package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.io.Serializable;
import org.telegram.ui.ActionBar.a;
public final class dja implements vkc, wkc, ty7 {
    public final mja a;

    public dja(mja mjaVar) {
        this.a = mjaVar;
    }

    @Override
    public final kbd F0(View view, kbd kbdVar) {
        xv5 I0 = am.I0(kbdVar, false);
        int i = I0.d;
        mja mjaVar = this.a;
        mjaVar.e0 = i;
        int i2 = I0.b;
        if (mjaVar.Q != null) {
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i2;
            ViewGroup.LayoutParams layoutParams = mjaVar.Q.getLayoutParams();
            if (layoutParams.height != currentActionBarHeight) {
                layoutParams.height = currentActionBarHeight;
                mjaVar.Q.setLayoutParams(layoutParams);
            }
        }
        oh0.i(mjaVar.c, i2, i, am.M(12.0f), mjaVar.f0);
        return kbd.b;
    }

    @Override
    public final Boolean h(ggc ggcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.k0(ggcVar, view));
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.j0((ggc) obj);
    }
}
