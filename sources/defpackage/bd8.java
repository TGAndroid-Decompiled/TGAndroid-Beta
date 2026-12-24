package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
public final class bd8 implements m8, gyc {
    public final xd8 a;

    public bd8(xd8 xd8Var) {
        this.a = xd8Var;
    }

    @Override
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        xd8 xd8Var = this.a;
        xd8Var.V1 = true;
        qd8 e0 = xd8Var.e0(obj, document);
        if (bool.booleanValue()) {
            e0.setScale(1.5f);
        }
        xd8Var.U(e0);
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        xd8 xd8Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (xd8Var = this.a).n1) != null && o8Var.isShowing()) {
            xd8Var.n1.d(true);
        }
    }
}
