package defpackage;

import android.view.View;
import java.io.Serializable;
public final class ga1 implements vkc, wkc, ty7 {
    public final ta1 a;

    public ga1(ta1 ta1Var) {
        this.a = ta1Var;
    }

    @Override
    public final kbd F0(View view, kbd kbdVar) {
        return this.a.onInsetsInternal(view, kbdVar);
    }

    @Override
    public final Boolean h(ggc ggcVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        Object obj = ggcVar.H;
        if (obj instanceof qa1) {
            this.a.b0(((qa1) obj).c, (pa1) view);
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.k0((ggc) obj, (View) obj2);
    }
}
