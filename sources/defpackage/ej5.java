package defpackage;

import android.view.View;
import java.io.Serializable;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ej5 implements kkc, lkc {
    public final fj5 a;

    public ej5(fj5 fj5Var) {
        this.a = fj5Var;
    }

    @Override
    public final Boolean h(yfc yfcVar, View view, Integer num, Float f, Float f2) {
        int i = yfcVar.d;
        boolean z = false;
        if (i != 0) {
            fj5 fj5Var = this.a;
            String str = (String) fj5Var.c.get(i - 1);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, fj5Var.b, fj5Var.getContext());
            String M0 = fg6.M0(2131752012, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M0;
            wdVar.U = fg6.a0(null, null, 2131752010, str);
            alertDialog$Builder.j(fg6.M0(2131752013, null), new c64(fj5Var, str, (byte) 8));
            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
            wdVar.show();
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        int i = ((yfc) obj).d;
        fj5 fj5Var = this.a;
        if (i == 0) {
            mj5 a = mj5.a(fj5Var.a);
            a.f.clear();
            a.d();
            fj5Var.f.O(true);
            return;
        }
        mkc mkcVar = fj5Var.h;
        if (mkcVar != null) {
            mkcVar.a((String) fj5Var.c.get(i - 1));
        }
    }
}
