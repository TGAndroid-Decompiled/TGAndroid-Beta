package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
public final class u68 implements k8, qbf {
    public final q78 a;

    public u68(q78 q78Var) {
        this.a = q78Var;
    }

    @Override
    public final void i(Object obj, TLRPC.Document document, Boolean bool) {
        q78 q78Var = this.a;
        q78Var.V1 = true;
        j78 e0 = q78Var.e0(obj, document);
        if (bool.booleanValue()) {
            e0.setScale(1.5f);
        }
        q78Var.U(e0);
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        q78 q78Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (q78Var = this.a).n1) != null && m8Var.isShowing()) {
            q78Var.n1.d(true);
        }
    }
}
