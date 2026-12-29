package defpackage;

import android.view.View;
import java.io.Serializable;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ll5 implements sbf, tbf {
    public final ml5 a;

    public ll5(ml5 ml5Var) {
        this.a = ml5Var;
    }

    @Override
    public final Boolean f(v6f v6fVar, View view, Integer num, Float f, Float f2) {
        int i = v6fVar.d;
        boolean z = false;
        if (i != 0) {
            ml5 ml5Var = this.a;
            String str = (String) ml5Var.c.get(i - 1);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ml5Var.b, ml5Var.getContext());
            String M0 = fj6.M0(2131751977, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = fj6.a0(null, null, 2131751975, str);
            alertDialog$Builder.j(fj6.M0(2131751978, null), new jx3(ml5Var, str, (byte) 11));
            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
            zeVar.show();
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        int i = ((v6f) obj).d;
        ml5 ml5Var = this.a;
        if (i == 0) {
            tl5 a = tl5.a(ml5Var.a);
            a.f.clear();
            a.d();
            ml5Var.f.O(true);
            return;
        }
        ubf ubfVar = ml5Var.h;
        if (ubfVar != null) {
            ubfVar.a((String) ml5Var.c.get(i - 1));
        }
    }
}
