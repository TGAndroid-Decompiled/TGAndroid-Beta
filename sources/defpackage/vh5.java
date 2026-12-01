package defpackage;

import android.view.View;
import java.io.Serializable;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class vh5 implements qhc, rhc {
    public final wh5 a;

    public vh5(wh5 wh5Var) {
        this.a = wh5Var;
    }

    @Override
    public final Boolean e(fdc fdcVar, View view, Integer num, Float f, Float f2) {
        int i = fdcVar.d;
        boolean z = false;
        if (i != 0) {
            wh5 wh5Var = this.a;
            String str = (String) wh5Var.c.get(i - 1);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wh5Var.b, wh5Var.getContext());
            String M0 = ve6.M0(2131752011, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = ve6.a0(null, null, 2131752009, str);
            alertDialog$Builder.j(ve6.M0(2131752012, null), new d54(wh5Var, str, (byte) 8));
            alertDialog$Builder.g(ve6.M0(2131752562, null), null);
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
        int i = ((fdc) obj).d;
        wh5 wh5Var = this.a;
        if (i == 0) {
            di5 a = di5.a(wh5Var.a);
            a.f.clear();
            a.d();
            wh5Var.f.O(true);
            return;
        }
        shc shcVar = wh5Var.h;
        if (shcVar != null) {
            shcVar.a((String) wh5Var.c.get(i - 1));
        }
    }
}
