package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
public final class p08 implements k8, ohc {
    public final l18 a;

    public p08(l18 l18Var) {
        this.a = l18Var;
    }

    @Override
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        l18 l18Var = this.a;
        l18Var.f2 = true;
        d18 k0 = l18Var.k0(obj, document);
        if (bool.booleanValue()) {
            k0.setScale(1.5f);
        }
        l18Var.a0(k0);
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        l18 l18Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (l18Var = this.a).x1) != null && m8Var.isShowing()) {
            l18Var.x1.d(true);
        }
    }
}
