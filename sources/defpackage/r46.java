package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
public final class r46 implements m8, vmc {
    public final k56 a;

    public r46(k56 k56Var) {
        this.a = k56Var;
    }

    @Override
    public final void h(Object obj, TLRPC.Document document, Boolean bool) {
        a56 Y = this.a.Y(obj, document, true);
        if (bool.booleanValue()) {
            Y.setScale(1.5f);
        }
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        k56 k56Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (k56Var = this.a).s1) != null && o8Var.isShowing()) {
            k56Var.s1.d(true);
        }
    }
}
