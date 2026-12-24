package defpackage;

import android.view.View;
import java.io.Serializable;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class sl5 implements aqc, bqc {
    public final tl5 a;

    public sl5(tl5 tl5Var) {
        this.a = tl5Var;
    }

    @Override
    public final Boolean d(ykc ykcVar, View view, Integer num, Float f, Float f2) {
        int i = ykcVar.d;
        boolean z = false;
        if (i != 0) {
            tl5 tl5Var = this.a;
            String str = (String) tl5Var.c.get(i - 1);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, tl5Var.b, tl5Var.getContext());
            String M0 = wi6.M0(2131752010, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = wi6.a0(null, null, 2131752008, str);
            alertDialog$Builder.j(wi6.M0(2131752011, null), new t64(tl5Var, str, (byte) 9));
            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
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
        int i = ((ykc) obj).d;
        tl5 tl5Var = this.a;
        if (i == 0) {
            am5 a = am5.a(tl5Var.a);
            a.f.clear();
            a.d();
            tl5Var.f.O(true);
            return;
        }
        cqc cqcVar = tl5Var.h;
        if (cqcVar != null) {
            cqcVar.a((String) tl5Var.c.get(i - 1));
        }
    }
}
