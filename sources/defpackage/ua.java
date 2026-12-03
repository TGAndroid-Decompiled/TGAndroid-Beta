package defpackage;

import android.view.View;
import java.io.Serializable;
public final class ua implements md, nic {
    public final fb a;

    public ua(fb fbVar) {
        this.a = fbVar;
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        gt gtVar;
        bec becVar = (bec) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        boolean I = becVar.I(xa.class);
        fb fbVar = this.a;
        if (I) {
            String charSequence = becVar.m.toString();
            st stVar = fbVar.M;
            if (stVar != null) {
                stVar.a(charSequence);
            }
        } else if (becVar.I(bb.class) && (gtVar = fbVar.O) != null) {
            try {
                gtVar.a(fb.a((s87) becVar.I));
            } catch (Exception e) {
                ue4.g(e, true);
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
