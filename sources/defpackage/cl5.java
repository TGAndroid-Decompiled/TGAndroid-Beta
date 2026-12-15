package defpackage;

import android.view.View;
import java.io.Serializable;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class cl5 implements omc, pmc {
    public final dl5 a;

    public cl5(dl5 dl5Var) {
        this.a = dl5Var;
    }

    @Override
    public final Boolean i(zhc zhcVar, View view, Integer num, Float f, Float f2) {
        int i = zhcVar.d;
        boolean z = false;
        if (i != 0) {
            dl5 dl5Var = this.a;
            String str = (String) dl5Var.c.get(i - 1);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, dl5Var.b, dl5Var.getContext());
            String M0 = fi6.M0(2131752013, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = fi6.a0(null, null, 2131752011, str);
            alertDialog$Builder.j(fi6.M0(2131752014, null), new s64(dl5Var, str, (byte) 9));
            alertDialog$Builder.g(fi6.M0(2131752564, null), null);
            deVar.show();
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
        int i = ((zhc) obj).d;
        dl5 dl5Var = this.a;
        if (i == 0) {
            kl5 a = kl5.a(dl5Var.a);
            a.f.clear();
            a.d();
            dl5Var.f.O(true);
            return;
        }
        qmc qmcVar = dl5Var.h;
        if (qmcVar != null) {
            qmcVar.a((String) dl5Var.c.get(i - 1));
        }
    }
}
