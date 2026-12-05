package defpackage;

import android.view.View;
import java.io.Serializable;
public final class dp2 implements dkc, yj7 {
    public final hp2 a;

    @Override
    public final void a(String str) {
        hp2 hp2Var = this.a;
        hp2Var.getMessagesController().M0(Long.valueOf(-hp2Var.b));
        hp2Var.showDialog(new ap2(hp2Var.getParentActivity(), null, hp2Var.b, new ty1(hp2Var, str, (byte) 9)));
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.b0((rfc) obj);
    }
}
