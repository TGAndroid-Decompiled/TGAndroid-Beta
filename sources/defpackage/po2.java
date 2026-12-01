package defpackage;

import android.view.View;
import java.io.Serializable;
public final class po2 implements nhc, si7 {
    public final to2 a;

    @Override
    public final void a(String str) {
        to2 to2Var = this.a;
        to2Var.getMessagesController().M0(Long.valueOf(-to2Var.b));
        to2Var.showDialog(new mo2(to2Var.getParentActivity(), null, to2Var.b, new gy1(to2Var, str, (byte) 9)));
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.a0((cdc) obj);
    }
}
