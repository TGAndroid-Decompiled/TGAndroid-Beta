package defpackage;

import android.view.View;
import java.io.Serializable;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class uh5 implements nhc, ohc {
    public final vh5 a;

    public uh5(vh5 vh5Var) {
        this.a = vh5Var;
    }

    @Override
    public final Boolean e(cdc cdcVar, View view, Integer num, Float f, Float f2) {
        int i = cdcVar.d;
        boolean z = false;
        if (i != 0) {
            vh5 vh5Var = this.a;
            String str = (String) vh5Var.c.get(i - 1);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, vh5Var.b, vh5Var.getContext());
            String M0 = ue6.M0(2131752011, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = ue6.a0(null, null, 2131752009, str);
            alertDialog$Builder.j(ue6.M0(2131752012, null), new c54(vh5Var, str, (byte) 8));
            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
            hdVar.show();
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
        int i = ((cdc) obj).d;
        vh5 vh5Var = this.a;
        if (i == 0) {
            ci5 a = ci5.a(vh5Var.a);
            a.f.clear();
            a.d();
            vh5Var.f.O(true);
            return;
        }
        phc phcVar = vh5Var.h;
        if (phcVar != null) {
            phcVar.a((String) vh5Var.c.get(i - 1));
        }
    }
}
