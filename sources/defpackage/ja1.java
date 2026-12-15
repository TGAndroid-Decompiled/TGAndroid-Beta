package defpackage;

import android.view.View;
import java.io.Serializable;
public final class ja1 implements xmc, ymc, wz7 {
    public final wa1 a;

    public ja1(wa1 wa1Var) {
        this.a = wa1Var;
    }

    @Override
    public final Boolean i(iic iicVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        Object obj = iicVar.H;
        if (obj instanceof ta1) {
            this.a.b0(((ta1) obj).c, (sa1) view);
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.k0((iic) obj, (View) obj2);
    }

    @Override
    public final pdd r1(View view, pdd pddVar) {
        return this.a.onInsetsInternal(view, pddVar);
    }
}
