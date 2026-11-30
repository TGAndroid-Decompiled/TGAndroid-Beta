package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
public final class lz7 implements k8, jgc {
    public final h08 a;

    public lz7(h08 h08Var) {
        this.a = h08Var;
    }

    @Override
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        h08 h08Var = this.a;
        h08Var.f2 = true;
        zz7 k0 = h08Var.k0(obj, document);
        if (bool.booleanValue()) {
            k0.setScale(1.5f);
        }
        h08Var.a0(k0);
    }

    @Override
    public final void q(KeyEvent keyEvent) {
        h08 h08Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (h08Var = this.a).x1) != null && m8Var.isShowing()) {
            h08Var.x1.d(true);
        }
    }
}
