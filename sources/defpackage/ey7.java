package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
public final class ey7 implements k8, cfc {
    public final az7 a;

    public ey7(az7 az7Var) {
        this.a = az7Var;
    }

    @Override
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        az7 az7Var = this.a;
        az7Var.Z1 = true;
        sy7 k0 = az7Var.k0(obj, document);
        if (bool.booleanValue()) {
            k0.setScale(1.5f);
        }
        az7Var.a0(k0);
    }

    @Override
    public final void o(KeyEvent keyEvent) {
        az7 az7Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (az7Var = this.a).r1) != null && m8Var.isShowing()) {
            az7Var.r1.d(true);
        }
    }
}
