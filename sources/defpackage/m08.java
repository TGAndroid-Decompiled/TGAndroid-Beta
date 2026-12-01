package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
public final class m08 implements k8, lhc {
    public final i18 a;

    public m08(i18 i18Var) {
        this.a = i18Var;
    }

    @Override
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        i18 i18Var = this.a;
        i18Var.f2 = true;
        a18 k0 = i18Var.k0(obj, document);
        if (bool.booleanValue()) {
            k0.setScale(1.5f);
        }
        i18Var.a0(k0);
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        i18 i18Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (i18Var = this.a).x1) != null && m8Var.isShowing()) {
            i18Var.x1.d(true);
        }
    }
}
