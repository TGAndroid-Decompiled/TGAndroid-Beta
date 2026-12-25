package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.io.Serializable;
import org.telegram.ui.ActionBar.a;
public final class hta implements axc, bxc, a78 {
    public final rta a;

    public hta(rta rtaVar) {
        this.a = rtaVar;
    }

    @Override
    public final Boolean e(yrc yrcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.q0(yrcVar, view));
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.p0((yrc) obj);
    }

    @Override
    public final ipd z1(View view, ipd ipdVar) {
        x26 J0 = cn.J0(ipdVar, false);
        int i = J0.d;
        rta rtaVar = this.a;
        rtaVar.g0 = i;
        int i2 = J0.b;
        if (rtaVar.T != null) {
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i2;
            ViewGroup.LayoutParams layoutParams = rtaVar.T.getLayoutParams();
            if (layoutParams.height != currentActionBarHeight) {
                layoutParams.height = currentActionBarHeight;
                rtaVar.T.setLayoutParams(layoutParams);
            }
        }
        zi0.i(rtaVar.c, i2, i, cn.M(12.0f), rtaVar.h0);
        return ipd.b;
    }
}
