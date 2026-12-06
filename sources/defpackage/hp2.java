package defpackage;

import android.view.View;
import java.io.Serializable;
public final class hp2 implements kkc, ek7 {
    public final lp2 a;

    @Override
    public final void a(String str) {
        lp2 lp2Var = this.a;
        lp2Var.getMessagesController().M0(Long.valueOf(-lp2Var.b));
        lp2Var.showDialog(new ep2(lp2Var.getParentActivity(), null, lp2Var.b, new yy1(lp2Var, str, (byte) 9)));
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.b0((yfc) obj);
    }
}
