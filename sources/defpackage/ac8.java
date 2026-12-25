package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
public final class ac8 implements m8, ywc {
    public final xc8 a;

    public ac8(xc8 xc8Var) {
        this.a = xc8Var;
    }

    @Override
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        xc8 xc8Var = this.a;
        xc8Var.V1 = true;
        qc8 e0 = xc8Var.e0(obj, document);
        if (bool.booleanValue()) {
            e0.setScale(1.5f);
        }
        xc8Var.U(e0);
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        xc8 xc8Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (xc8Var = this.a).n1) != null && o8Var.isShowing()) {
            xc8Var.n1.d(true);
        }
    }
}
