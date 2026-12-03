package defpackage;

import android.view.View;
import java.io.Serializable;
public final class cp2 implements nic, mj7 {
    public final gp2 a;

    @Override
    public final void a(String str) {
        gp2 gp2Var = this.a;
        gp2Var.getMessagesController().M0(Long.valueOf(-gp2Var.b));
        gp2Var.showDialog(new zo2(gp2Var.getParentActivity(), null, gp2Var.b, new ty1(gp2Var, str, (byte) 9)));
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.b0((bec) obj);
    }
}
