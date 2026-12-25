package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
public final class cb6 implements m8, ywc {
    public final wb6 a;

    public cb6(wb6 wb6Var) {
        this.a = wb6Var;
    }

    @Override
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        mb6 Y = this.a.Y(obj, document, true);
        if (bool.booleanValue()) {
            Y.setScale(1.5f);
        }
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        wb6 wb6Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (wb6Var = this.a).w1) != null && o8Var.isShowing()) {
            wb6Var.w1.d(true);
        }
    }
}
