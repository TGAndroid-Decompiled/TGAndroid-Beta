package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
public final class a56 implements k8, z7f {
    public final t56 a;

    public a56(t56 t56Var) {
        this.a = t56Var;
    }

    @Override
    public final void i(Object obj, TLRPC.Document document, Boolean bool) {
        j56 Y = this.a.Y(obj, document, true);
        if (bool.booleanValue()) {
            Y.setScale(1.5f);
        }
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        t56 t56Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (t56Var = this.a).w1) != null && m8Var.isShowing()) {
            t56Var.w1.d(true);
        }
    }
}
