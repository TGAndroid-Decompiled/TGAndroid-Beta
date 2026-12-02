package defpackage;

import android.view.View;
import java.io.Serializable;
public final class ua implements md, oic {
    public final fb a;

    public ua(fb fbVar) {
        this.a = fbVar;
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        gt gtVar;
        cec cecVar = (cec) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        boolean I = cecVar.I(xa.class);
        fb fbVar = this.a;
        if (I) {
            String charSequence = cecVar.m.toString();
            st stVar = fbVar.M;
            if (stVar != null) {
                stVar.a(charSequence);
            }
        } else if (cecVar.I(bb.class) && (gtVar = fbVar.O) != null) {
            try {
                gtVar.a(fb.a((t87) cecVar.I));
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }

    @Override
    public final void n(pd pdVar, int i) {
        fb fbVar = this.a;
        fbVar.getContext().getSharedPreferences("webhistory", 0).edit().remove("queries_json").apply();
        fbVar.x.g3.O(true);
    }
}
