package defpackage;

import android.view.View;
import java.io.Serializable;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ii5 implements wjf, xjf {
    public final ji5 a;

    public ii5(ji5 ji5Var) {
        this.a = ji5Var;
    }

    @Override
    public final Boolean f(aff affVar, View view, Integer num, Float f, Float f2) {
        int i = affVar.d;
        boolean z = false;
        if (i != 0) {
            ji5 ji5Var = this.a;
            String str = (String) ji5Var.c.get(i - 1);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ji5Var.b, ji5Var.getContext());
            String M0 = rf6.M0(2131751977, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = rf6.a0(null, null, 2131751975, str);
            alertDialog$Builder.j(rf6.M0(2131751978, null), new sv3(ji5Var, str, (byte) 11));
            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
            bfVar.show();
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
        int i = ((aff) obj).d;
        ji5 ji5Var = this.a;
        if (i == 0) {
            qi5 a = qi5.a(ji5Var.a);
            a.f.clear();
            a.d();
            ji5Var.f.O(true);
            return;
        }
        yjf yjfVar = ji5Var.h;
        if (yjfVar != null) {
            yjfVar.a((String) ji5Var.c.get(i - 1));
        }
    }
}
