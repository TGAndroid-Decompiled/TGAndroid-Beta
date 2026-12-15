package defpackage;

import android.view.View;
import java.io.Serializable;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class el5 implements vmc, wmc {
    public final fl5 a;

    public el5(fl5 fl5Var) {
        this.a = fl5Var;
    }

    @Override
    public final Boolean i(gic gicVar, View view, Integer num, Float f, Float f2) {
        int i = gicVar.d;
        boolean z = false;
        if (i != 0) {
            fl5 fl5Var = this.a;
            String str = (String) fl5Var.c.get(i - 1);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, fl5Var.b, fl5Var.getContext());
            String M0 = hi6.M0(2131752013, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = hi6.a0(null, null, 2131752011, str);
            alertDialog$Builder.j(hi6.M0(2131752014, null), new u64(fl5Var, str, (byte) 9));
            alertDialog$Builder.g(hi6.M0(2131752564, null), null);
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
        int i = ((gic) obj).d;
        fl5 fl5Var = this.a;
        if (i == 0) {
            ml5 a = ml5.a(fl5Var.a);
            a.f.clear();
            a.d();
            fl5Var.f.O(true);
            return;
        }
        xmc xmcVar = fl5Var.h;
        if (xmcVar != null) {
            xmcVar.a((String) fl5Var.c.get(i - 1));
        }
    }
}
