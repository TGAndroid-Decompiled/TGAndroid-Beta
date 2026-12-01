package defpackage;

import android.view.View;
import java.io.Serializable;
public final class ta implements ed, nhc {
    public final eb a;

    public ta(eb ebVar) {
        this.a = ebVar;
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ts tsVar;
        cdc cdcVar = (cdc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        boolean H = cdcVar.H(wa.class);
        eb ebVar = this.a;
        if (H) {
            String charSequence = cdcVar.m.toString();
            et etVar = ebVar.M;
            if (etVar != null) {
                etVar.a(charSequence);
            }
        } else if (cdcVar.H(ab.class) && (tsVar = ebVar.O) != null) {
            try {
                tsVar.a(eb.a((z77) cdcVar.I));
            } catch (Exception e) {
                zd4.g(e, true);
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
