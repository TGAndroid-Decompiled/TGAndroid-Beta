package defpackage;

import android.view.View;
import java.io.Serializable;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class oi5 implements nic, oic {
    public final pi5 a;

    public oi5(pi5 pi5Var) {
        this.a = pi5Var;
    }

    @Override
    public final Boolean e(bec becVar, View view, Integer num, Float f, Float f2) {
        int i = becVar.d;
        boolean z = false;
        if (i != 0) {
            pi5 pi5Var = this.a;
            String str = (String) pi5Var.c.get(i - 1);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, pi5Var.b, pi5Var.getContext());
            String M0 = of6.M0(2131752011, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
            pdVar.U = of6.a0(null, null, 2131752009, str);
            alertDialog$Builder.j(of6.M0(2131752012, null), new x54(pi5Var, str, (byte) 8));
            alertDialog$Builder.g(of6.M0(2131752562, null), null);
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
        int i = ((bec) obj).d;
        pi5 pi5Var = this.a;
        if (i == 0) {
            wi5 a = wi5.a(pi5Var.a);
            a.f.clear();
            a.d();
            pi5Var.f.O(true);
            return;
        }
        pic picVar = pi5Var.h;
        if (picVar != null) {
            picVar.a((String) pi5Var.c.get(i - 1));
        }
    }
}
