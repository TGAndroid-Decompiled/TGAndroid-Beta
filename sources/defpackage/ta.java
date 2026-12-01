package defpackage;

import android.view.View;
import java.io.Serializable;
public final class ta implements ed, qhc {
    public final eb a;

    public ta(eb ebVar) {
        this.a = ebVar;
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ts tsVar;
        fdc fdcVar = (fdc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        boolean I = fdcVar.I(wa.class);
        eb ebVar = this.a;
        if (I) {
            String charSequence = fdcVar.m.toString();
            et etVar = ebVar.M;
            if (etVar != null) {
                etVar.a(charSequence);
            }
        } else if (fdcVar.I(ab.class) && (tsVar = ebVar.O) != null) {
            try {
                tsVar.a(eb.a((a87) fdcVar.I));
            } catch (Exception e) {
                ae4.g(e, true);
            }
        }
    }

    @Override
    public final void r(hd hdVar, int i) {
        eb ebVar = this.a;
        ebVar.getContext().getSharedPreferences("webhistory", 0).edit().remove("queries_json").apply();
        ebVar.x.g3.O(true);
    }
}
