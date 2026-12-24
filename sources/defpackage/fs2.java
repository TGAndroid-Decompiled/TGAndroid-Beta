package defpackage;

import android.view.View;
import java.io.Serializable;
public final class fs2 implements iyc, ct7 {
    public final js2 a;

    @Override
    public final void a(String str) {
        js2 js2Var = this.a;
        js2Var.getMessagesController().N0(Long.valueOf(-js2Var.b));
        js2Var.showDialog(new cs2(js2Var.getParentActivity(), null, js2Var.b, new ww1(js2Var, str, (byte) 11)));
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.i0((htc) obj);
    }
}
