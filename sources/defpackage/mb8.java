package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
public final class mb8 implements m8, uvc {
    public final ic8 a;

    public mb8(ic8 ic8Var) {
        this.a = ic8Var;
    }

    @Override
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        ic8 ic8Var = this.a;
        ic8Var.T1 = true;
        ac8 e0 = ic8Var.e0(obj, document);
        if (bool.booleanValue()) {
            e0.setScale(1.5f);
        }
        ic8Var.U(e0);
    }

    @Override
    public final void o(KeyEvent keyEvent) {
        ic8 ic8Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (ic8Var = this.a).l1) != null && o8Var.isShowing()) {
            ic8Var.l1.d(true);
        }
    }
}
