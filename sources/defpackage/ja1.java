package defpackage;

import android.view.View;
import java.io.Serializable;
public final class ja1 implements anc, bnc, yz7 {
    public final wa1 a;

    public ja1(wa1 wa1Var) {
        this.a = wa1Var;
    }

    @Override
    public final Boolean i(kic kicVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        Object obj = kicVar.H;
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
        this.a.k0((kic) obj, (View) obj2);
    }

    @Override
    public final rdd r1(View view, rdd rddVar) {
        return this.a.onInsetsInternal(view, rddVar);
    }
}
