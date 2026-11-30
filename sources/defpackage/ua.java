package defpackage;

import android.view.View;
import java.io.Serializable;
public final class ua implements fd, lgc {
    public final fb a;

    public ua(fb fbVar) {
        this.a = fbVar;
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        us usVar;
        acc accVar = (acc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        boolean H = accVar.H(xa.class);
        fb fbVar = this.a;
        if (H) {
            String charSequence = accVar.m.toString();
            ft ftVar = fbVar.M;
            if (ftVar != null) {
                ftVar.a(charSequence);
            }
        } else if (accVar.H(bb.class) && (usVar = fbVar.O) != null) {
            try {
                usVar.a(fb.a((a77) accVar.I));
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
    }

    @Override
    public final void u(id idVar, int i) {
        fb fbVar = this.a;
        fbVar.getContext().getSharedPreferences("webhistory", 0).edit().remove("queries_json").apply();
        fbVar.x.g3.O(true);
    }
}
