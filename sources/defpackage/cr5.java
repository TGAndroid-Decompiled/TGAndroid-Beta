package defpackage;

import android.view.View;
import java.io.Serializable;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class cr5 implements axc, bxc {
    public final dr5 a;

    public cr5(dr5 dr5Var) {
        this.a = dr5Var;
    }

    @Override
    public final Boolean e(yrc yrcVar, View view, Integer num, Float f, Float f2) {
        int i = yrcVar.d;
        boolean z = false;
        if (i != 0) {
            dr5 dr5Var = this.a;
            String str = (String) dr5Var.c.get(i - 1);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, dr5Var.b, dr5Var.getContext());
            String M0 = uo6.M0(2131751977, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = uo6.a0(null, null, 2131751975, str);
            alertDialog$Builder.j(uo6.M0(2131751978, null), new v44(dr5Var, str, (byte) 10));
            alertDialog$Builder.g(uo6.M0(2131752532, null), null);
            efVar.show();
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        int i = ((yrc) obj).d;
        dr5 dr5Var = this.a;
        if (i == 0) {
            kr5 a = kr5.a(dr5Var.a);
            a.f.clear();
            a.d();
            dr5Var.f.O(true);
            return;
        }
        cxc cxcVar = dr5Var.h;
        if (cxcVar != null) {
            cxcVar.a((String) dr5Var.c.get(i - 1));
        }
    }
}
