package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.io.Serializable;
import org.telegram.ui.ActionBar.a;
public final class dfa implements lgc, mgc, qu7 {
    public final mfa a;

    public dfa(mfa mfaVar) {
        this.a = mfaVar;
    }

    @Override
    public final a7d O(View view, a7d a7dVar) {
        os5 I0 = hl.I0(a7dVar, false);
        int i = I0.d;
        mfa mfaVar = this.a;
        mfaVar.d0 = i;
        int i2 = I0.b;
        if (mfaVar.Q != null) {
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i2;
            ViewGroup.LayoutParams layoutParams = mfaVar.Q.getLayoutParams();
            if (layoutParams.height != currentActionBarHeight) {
                layoutParams.height = currentActionBarHeight;
                mfaVar.Q.setLayoutParams(layoutParams);
            }
        }
        eg0.g(mfaVar.c, i2, i, hl.M(12.0f), mfaVar.e0);
        return a7d.b;
    }

    @Override
    public final Boolean e(acc accVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.i0(accVar, view));
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.h0((acc) obj);
    }
}
