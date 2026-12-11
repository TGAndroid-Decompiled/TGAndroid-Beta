package defpackage;

import android.view.View;
import java.io.Serializable;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class hk5 implements vkc, wkc {
    public final ik5 a;

    public hk5(ik5 ik5Var) {
        this.a = ik5Var;
    }

    @Override
    public final Boolean h(ggc ggcVar, View view, Integer num, Float f, Float f2) {
        int i = ggcVar.d;
        boolean z = false;
        if (i != 0) {
            ik5 ik5Var = this.a;
            String str = (String) ik5Var.c.get(i - 1);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ik5Var.b, ik5Var.getContext());
            String M0 = jh6.M0(2131752013, null);
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = M0;
            ceVar.U = jh6.a0(null, null, 2131752011, str);
            alertDialog$Builder.j(jh6.M0(2131752014, null), new e64(ik5Var, str, (byte) 8));
            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
            ceVar.show();
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        int i = ((ggc) obj).d;
        ik5 ik5Var = this.a;
        if (i == 0) {
            pk5 a = pk5.a(ik5Var.a);
            a.f.clear();
            a.d();
            ik5Var.f.O(true);
            return;
        }
        xkc xkcVar = ik5Var.h;
        if (xkcVar != null) {
            xkcVar.a((String) ik5Var.c.get(i - 1));
        }
    }
}
