package defpackage;

import android.view.View;
import java.io.Serializable;
public final class mp2 implements elc, kl7 {
    public final qp2 a;

    @Override
    public final void a(String str) {
        qp2 qp2Var = this.a;
        qp2Var.getMessagesController().M0(Long.valueOf(-qp2Var.b));
        qp2Var.showDialog(new jp2(qp2Var.getParentActivity(), null, qp2Var.b, new xx1(qp2Var, str, (byte) 10)));
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.b0((sgc) obj);
    }
}
