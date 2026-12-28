package defpackage;

import android.view.View;
import java.io.Serializable;
public final class va implements re, b8f {
    public final gb a;

    public va(gb gbVar) {
        this.a = gbVar;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        gu guVar;
        d3f d3fVar = (d3f) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        boolean J = d3fVar.J(ya.class);
        gb gbVar = this.a;
        if (J) {
            String charSequence = d3fVar.m.toString();
            sh7 sh7Var = gbVar.P;
            if (sh7Var != null) {
                sh7Var.a(charSequence);
            }
        } else if (d3fVar.J(cb.class) && (guVar = gbVar.R) != null) {
            try {
                guVar.a(gb.a((xa7) d3fVar.I));
            } catch (Exception e) {
                tg4.g(e, true);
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
