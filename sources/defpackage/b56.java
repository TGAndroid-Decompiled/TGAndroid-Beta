package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
public final class b56 implements k8, qbf {
    public final u56 a;

    public b56(u56 u56Var) {
        this.a = u56Var;
    }

    @Override
    public final void i(Object obj, TLRPC.Document document, Boolean bool) {
        k56 Y = this.a.Y(obj, document, true);
        if (bool.booleanValue()) {
            Y.setScale(1.5f);
        }
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        u56 u56Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (u56Var = this.a).w1) != null && m8Var.isShowing()) {
            u56Var.w1.d(true);
        }
    }
}
