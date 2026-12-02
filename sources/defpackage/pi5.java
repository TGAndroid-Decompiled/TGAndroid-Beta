package defpackage;

import android.view.View;
import java.io.Serializable;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class pi5 implements oic, pic {
    public final qi5 a;

    public pi5(qi5 qi5Var) {
        this.a = qi5Var;
    }

    @Override
    public final Boolean e(cec cecVar, View view, Integer num, Float f, Float f2) {
        int i = cecVar.d;
        boolean z = false;
        if (i != 0) {
            qi5 qi5Var = this.a;
            String str = (String) qi5Var.c.get(i - 1);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, qi5Var.b, qi5Var.getContext());
            String M0 = pf6.M0(2131752011, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
            pdVar.U = pf6.a0(null, null, 2131752009, str);
            alertDialog$Builder.j(pf6.M0(2131752012, null), new x54(qi5Var, str, (byte) 8));
            alertDialog$Builder.g(pf6.M0(2131752562, null), null);
            pdVar.show();
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        int i = ((cec) obj).d;
        qi5 qi5Var = this.a;
        if (i == 0) {
            xi5 a = xi5.a(qi5Var.a);
            a.f.clear();
            a.d();
            qi5Var.f.O(true);
            return;
        }
        qic qicVar = qi5Var.h;
        if (qicVar != null) {
            qicVar.a((String) qi5Var.c.get(i - 1));
        }
    }
}
