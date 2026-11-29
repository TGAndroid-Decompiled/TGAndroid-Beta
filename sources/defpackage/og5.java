package defpackage;

import android.view.View;
import java.io.Serializable;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class og5 implements pfc, qfc {
    public final pg5 a;

    public og5(pg5 pg5Var) {
        this.a = pg5Var;
    }

    @Override
    public final Boolean d(ebc ebcVar, View view, Integer num, Float f, Float f2) {
        int i = ebcVar.d;
        boolean z = false;
        if (i != 0) {
            pg5 pg5Var = this.a;
            String str = (String) pg5Var.c.get(i - 1);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, pg5Var.b, pg5Var.getContext());
            String M0 = nd6.M0(2131751987, null);
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = M0;
            ieVar.U = nd6.a0(null, null, 2131751985, str);
            alertDialog$Builder.j(nd6.M0(2131751988, null), new z44(pg5Var, str, (byte) 8));
            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
            ieVar.show();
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
        int i = ((ebc) obj).d;
        pg5 pg5Var = this.a;
        if (i == 0) {
            wg5 a = wg5.a(pg5Var.a);
            a.f.clear();
            a.d();
            pg5Var.f.O(true);
            return;
        }
        rfc rfcVar = pg5Var.h;
        if (rfcVar != null) {
            rfcVar.a((String) pg5Var.c.get(i - 1));
        }
    }
}
