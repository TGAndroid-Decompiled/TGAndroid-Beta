package defpackage;

import android.view.View;
import java.io.Serializable;
public final class to2 implements pfc, lh7 {
    public final wo2 a;

    @Override
    public final void a(String str) {
        wo2 wo2Var = this.a;
        wo2Var.getMessagesController().N0(Long.valueOf(-wo2Var.b));
        wo2Var.showDialog(new qo2(wo2Var.getParentActivity(), null, wo2Var.b, new ox1(wo2Var, str, (byte) 10)));
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.b0((ebc) obj);
    }
}
