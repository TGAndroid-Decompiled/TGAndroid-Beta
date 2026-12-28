package defpackage;

import android.view.View;
import java.io.Serializable;
public final class ip2 implements b8f, vl7 {
    public final mp2 a;

    @Override
    public final void a(String str) {
        mp2 mp2Var = this.a;
        mp2Var.getMessagesController().O0(Long.valueOf(-mp2Var.b));
        mp2Var.showDialog(new fp2(mp2Var.getParentActivity(), null, mp2Var.b, new av1(mp2Var, str, (byte) 11)));
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.j0((d3f) obj);
    }
}
