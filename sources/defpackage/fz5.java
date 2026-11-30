package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
public final class fz5 implements k8, cfc {
    public final yz5 a;

    public fz5(yz5 yz5Var) {
        this.a = yz5Var;
    }

    @Override
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        oz5 e0 = this.a.e0(obj, document, true);
        if (bool.booleanValue()) {
            e0.setScale(1.5f);
        }
    }

    @Override
    public final void o(KeyEvent keyEvent) {
        yz5 yz5Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (yz5Var = this.a).B1) != null && m8Var.isShowing()) {
            yz5Var.B1.d(true);
        }
    }
}
