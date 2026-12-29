package defpackage;

import android.view.View;
import java.io.Serializable;
public final class va implements re, sbf {
    public final gb a;

    public va(gb gbVar) {
        this.a = gbVar;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        gu guVar;
        v6f v6fVar = (v6f) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        boolean J = v6fVar.J(ya.class);
        gb gbVar = this.a;
        if (J) {
            String charSequence = v6fVar.m.toString();
            xi7 xi7Var = gbVar.P;
            if (xi7Var != null) {
                xi7Var.a(charSequence);
            }
        } else if (v6fVar.J(cb.class) && (guVar = gbVar.R) != null) {
            try {
                guVar.a(gb.a((dc7) v6fVar.I));
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }

    @Override
    public final void u(ze zeVar, int i) {
        gb gbVar = this.a;
        gbVar.getContext().getSharedPreferences("webhistory", 0).edit().remove("queries_json").apply();
        gbVar.x.j3.O(true);
    }
}
