package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
public final class a06 implements k8, nfc {
    public final t06 a;

    public a06(t06 t06Var) {
        this.a = t06Var;
    }

    @Override
    public final void h(Object obj, TLRPC.Document document, Boolean bool) {
        j06 e0 = this.a.e0(obj, document, true);
        if (bool.booleanValue()) {
            e0.setScale(1.5f);
        }
    }

    @Override
    public final void q(KeyEvent keyEvent) {
        t06 t06Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (t06Var = this.a).H1) != null && m8Var.isShowing()) {
            t06Var.H1.d(true);
        }
    }
}
