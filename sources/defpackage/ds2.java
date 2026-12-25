package defpackage;

import android.view.View;
import java.io.Serializable;
public final class ds2 implements axc, os7 {
    public final hs2 a;

    @Override
    public final void a(String str) {
        hs2 hs2Var = this.a;
        hs2Var.getMessagesController().O0(Long.valueOf(-hs2Var.b));
        hs2Var.showDialog(new as2(hs2Var.getParentActivity(), null, hs2Var.b, new uw1(hs2Var, str, (byte) 11)));
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.i0((yrc) obj);
    }
}
