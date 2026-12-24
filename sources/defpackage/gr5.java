package defpackage;

import android.view.View;
import java.io.Serializable;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class gr5 implements iyc, jyc {
    public final hr5 a;

    public gr5(hr5 hr5Var) {
        this.a = hr5Var;
    }

    @Override
    public final Boolean e(htc htcVar, View view, Integer num, Float f, Float f2) {
        int i = htcVar.d;
        boolean z = false;
        if (i != 0) {
            hr5 hr5Var = this.a;
            String str = (String) hr5Var.c.get(i - 1);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hr5Var.b, hr5Var.getContext());
            String M0 = xo6.M0(2131751977, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = xo6.a0(null, null, 2131751975, str);
            alertDialog$Builder.j(xo6.M0(2131751978, null), new x44(hr5Var, str, (byte) 10));
            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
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
        int i = ((htc) obj).d;
        hr5 hr5Var = this.a;
        if (i == 0) {
            or5 a = or5.a(hr5Var.a);
            a.f.clear();
            a.d();
            hr5Var.f.O(true);
            return;
        }
        kyc kycVar = hr5Var.h;
        if (kycVar != null) {
            kycVar.a((String) hr5Var.c.get(i - 1));
        }
    }
}
