package defpackage;

import android.view.View;
import java.io.Serializable;
public final class ua implements nd, dkc {
    public final fb a;

    public ua(fb fbVar) {
        this.a = fbVar;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ht htVar;
        rfc rfcVar = (rfc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        boolean I = rfcVar.I(xa.class);
        fb fbVar = this.a;
        if (I) {
            String charSequence = rfcVar.m.toString();
            tt ttVar = fbVar.M;
            if (ttVar != null) {
                ttVar.a(charSequence);
            }
        } else if (rfcVar.I(bb.class) && (htVar = fbVar.O) != null) {
            try {
                htVar.a(fb.a((e97) rfcVar.I));
            } catch (Exception e) {
                ef4.g(e, true);
            }
        }
    }

    @Override
    public final void n(qd qdVar, int i) {
        fb fbVar = this.a;
        fbVar.getContext().getSharedPreferences("webhistory", 0).edit().remove("queries_json").apply();
        fbVar.x.g3.O(true);
    }
}
