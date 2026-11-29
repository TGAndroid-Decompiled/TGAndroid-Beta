package defpackage;

import android.view.View;
import java.io.Serializable;
public final class ua implements fe, pfc {
    public final fb a;

    public ua(fb fbVar) {
        this.a = fbVar;
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        vt vtVar;
        ebc ebcVar = (ebc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        boolean H = ebcVar.H(xa.class);
        fb fbVar = this.a;
        if (H) {
            String charSequence = ebcVar.m.toString();
            gu guVar = fbVar.M;
            if (guVar != null) {
                guVar.a(charSequence);
            }
        } else if (ebcVar.H(bb.class) && (vtVar = fbVar.O) != null) {
            try {
                vtVar.a(fb.a((s67) ebcVar.I));
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
    }

    @Override
    public final void v(ie ieVar, int i) {
        fb fbVar = this.a;
        fbVar.getContext().getSharedPreferences("webhistory", 0).edit().remove("queries_json").apply();
        fbVar.x.g3.O(true);
    }
}
