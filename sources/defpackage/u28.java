package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
public final class u28 implements m8, ikc {
    public final q38 a;

    public u28(q38 q38Var) {
        this.a = q38Var;
    }

    @Override
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        q38 q38Var = this.a;
        q38Var.P1 = true;
        i38 e0 = q38Var.e0(obj, document);
        if (bool.booleanValue()) {
            e0.setScale(1.5f);
        }
        q38Var.U(e0);
    }

    @Override
    public final void l(KeyEvent keyEvent) {
        q38 q38Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (q38Var = this.a).h1) != null && o8Var.isShowing()) {
            q38Var.h1.d(true);
        }
    }
}
