package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.io.Serializable;
import org.telegram.ui.ActionBar.a;
public final class hua implements iyc, jyc, x78 {
    public final rua a;

    public hua(rua ruaVar) {
        this.a = ruaVar;
    }

    @Override
    public final rqd A1(View view, rqd rqdVar) {
        b36 J0 = cn.J0(rqdVar, false);
        int i = J0.d;
        rua ruaVar = this.a;
        ruaVar.h0 = i;
        int i2 = J0.b;
        if (ruaVar.T != null) {
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i2;
            ViewGroup.LayoutParams layoutParams = ruaVar.T.getLayoutParams();
            if (layoutParams.height != currentActionBarHeight) {
                layoutParams.height = currentActionBarHeight;
                ruaVar.T.setLayoutParams(layoutParams);
            }
        }
        zi0.i(ruaVar.c, i2, i, cn.M(12.0f), ruaVar.i0);
        return rqd.b;
    }

    @Override
    public final Boolean e(htc htcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.q0(htcVar, view));
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.p0((htc) obj);
    }
}
