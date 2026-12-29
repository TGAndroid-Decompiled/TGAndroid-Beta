package defpackage;

import android.view.View;
import java.io.Serializable;
public final class jp2 implements sbf, an7 {
    public final np2 a;

    @Override
    public final void a(String str) {
        np2 np2Var = this.a;
        np2Var.getMessagesController().O0(Long.valueOf(-np2Var.b));
        np2Var.showDialog(new gp2(np2Var.getParentActivity(), null, np2Var.b, new ox1(np2Var, str, (byte) 10)));
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.j0((v6f) obj);
    }
}
