package defpackage;

import android.view.View;
import java.io.Serializable;
public final class ga1 implements aqc, bqc, l18 {
    public final ta1 a;

    public ga1(ta1 ta1Var) {
        this.a = ta1Var;
    }

    @Override
    public final bhd N1(View view, bhd bhdVar) {
        return this.a.onInsetsInternal(view, bhdVar);
    }

    @Override
    public final Boolean d(ykc ykcVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        Object obj = ykcVar.H;
        if (obj instanceof qa1) {
            this.a.a0(((qa1) obj).c, (pa1) view);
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
        this.a.j0((ykc) obj, (View) obj2);
    }
}
