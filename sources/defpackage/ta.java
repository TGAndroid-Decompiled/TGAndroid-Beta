package defpackage;

import android.view.View;
import java.io.Serializable;
public final class ta implements ed, efc {
    public final eb a;

    public ta(eb ebVar) {
        this.a = ebVar;
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        us usVar;
        tac tacVar = (tac) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        boolean H = tacVar.H(wa.class);
        eb ebVar = this.a;
        if (H) {
            String charSequence = tacVar.m.toString();
            ft ftVar = ebVar.M;
            if (ftVar != null) {
                ftVar.a(charSequence);
            }
        } else if (tacVar.H(ab.class) && (usVar = ebVar.O) != null) {
            try {
                usVar.a(eb.a((y57) tacVar.I));
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
    }

    @Override
    public final void w(hd hdVar, int i) {
        eb ebVar = this.a;
        ebVar.getContext().getSharedPreferences("webhistory", 0).edit().remove("queries_json").apply();
        ebVar.x.g3.O(true);
    }
}
