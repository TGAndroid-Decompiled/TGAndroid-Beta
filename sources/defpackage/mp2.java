package defpackage;

import android.view.View;
import java.io.Serializable;
public final class mp2 implements vkc, xk7 {
    public final pp2 a;

    @Override
    public final void a(String str) {
        pp2 pp2Var = this.a;
        pp2Var.getMessagesController().M0(Long.valueOf(-pp2Var.b));
        pp2Var.showDialog(new jp2(pp2Var.getParentActivity(), null, pp2Var.b, new tx1(pp2Var, str, (byte) 10)));
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.c0((ggc) obj);
    }
}
