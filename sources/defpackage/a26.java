package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
public final class a26 implements k8, mic {
    public final t26 a;

    public a26(t26 t26Var) {
        this.a = t26Var;
    }

    @Override
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        j26 g0 = this.a.g0(obj, document, true);
        if (bool.booleanValue()) {
            g0.setScale(1.5f);
        }
    }

    @Override
    public final void j(KeyEvent keyEvent) {
        t26 t26Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (t26Var = this.a).L1) != null && m8Var.isShowing()) {
            t26Var.L1.d(true);
        }
    }
}
