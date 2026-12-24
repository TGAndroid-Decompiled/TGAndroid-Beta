package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
public final class e56 implements m8, ypc {
    public final y56 a;

    public e56(y56 y56Var) {
        this.a = y56Var;
    }

    @Override
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        o56 Y = this.a.Y(obj, document, true);
        if (bool.booleanValue()) {
            Y.setScale(1.5f);
        }
    }

    @Override
    public final void m(KeyEvent keyEvent) {
        y56 y56Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (y56Var = this.a).t1) != null && o8Var.isShowing()) {
            y56Var.t1.d(true);
        }
    }
}
