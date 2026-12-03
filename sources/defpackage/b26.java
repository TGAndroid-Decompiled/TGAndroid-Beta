package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
public final class b26 implements k8, mic {
    public final u26 a;

    public b26(u26 u26Var) {
        this.a = u26Var;
    }

    @Override
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        k26 g0 = this.a.g0(obj, document, true);
        if (bool.booleanValue()) {
            g0.setScale(1.5f);
        }
    }

    @Override
    public final void j(KeyEvent keyEvent) {
        u26 u26Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (u26Var = this.a).L1) != null && m8Var.isShowing()) {
            u26Var.L1.d(true);
        }
    }
}
