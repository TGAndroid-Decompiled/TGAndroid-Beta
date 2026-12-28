package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
public final class b58 implements k8, z7f {
    public final y58 a;

    public b58(y58 y58Var) {
        this.a = y58Var;
    }

    @Override
    public final void i(Object obj, TLRPC.Document document, Boolean bool) {
        y58 y58Var = this.a;
        y58Var.V1 = true;
        r58 e0 = y58Var.e0(obj, document);
        if (bool.booleanValue()) {
            e0.setScale(1.5f);
        }
        y58Var.U(e0);
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        y58 y58Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (y58Var = this.a).n1) != null && m8Var.isShowing()) {
            y58Var.n1.d(true);
        }
    }
}
