package defpackage;

import android.view.View;
import java.io.Serializable;
public final class cr2 implements wvc, qr7 {
    public final gr2 a;

    @Override
    public final void a(String str) {
        gr2 gr2Var = this.a;
        gr2Var.getMessagesController().M0(Long.valueOf(-gr2Var.b));
        gr2Var.showDialog(new zq2(gr2Var.getParentActivity(), null, gr2Var.b, new py1(gr2Var, str, (byte) 10)));
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.i0((zqc) obj);
    }
}
