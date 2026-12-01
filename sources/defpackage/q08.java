package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
public final class q08 implements k8, rhc {
    public final m18 a;

    public q08(m18 m18Var) {
        this.a = m18Var;
    }

    @Override
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        m18 m18Var = this.a;
        m18Var.f2 = true;
        e18 k0 = m18Var.k0(obj, document);
        if (bool.booleanValue()) {
            k0.setScale(1.5f);
        }
        m18Var.a0(k0);
    }

    @Override
    public final void m(KeyEvent keyEvent) {
        m18 m18Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (m18Var = this.a).x1) != null && m8Var.isShowing()) {
            m18Var.x1.d(true);
        }
    }
}
