package defpackage;

import android.view.View;
import java.io.Serializable;
public final class vn2 implements wjf, ui7 {
    public final zn2 a;

    @Override
    public final void a(String str) {
        zn2 zn2Var = this.a;
        zn2Var.getMessagesController().O0(Long.valueOf(-zn2Var.b));
        zn2Var.showDialog(new sn2(zn2Var.getParentActivity(), null, zn2Var.b, new mw1(zn2Var, str, (byte) 10)));
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.i0((aff) obj);
    }
}
