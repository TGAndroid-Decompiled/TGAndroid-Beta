package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
public final class k26 implements l8, bkc {
    public final d36 a;

    public k26(d36 d36Var) {
        this.a = d36Var;
    }

    @Override
    public final void h(Object obj, TLRPC.Document document, Boolean bool) {
        t26 g0 = this.a.g0(obj, document, true);
        if (bool.booleanValue()) {
            g0.setScale(1.5f);
        }
    }

    @Override
    public final void m(KeyEvent keyEvent) {
        d36 d36Var;
        n8 n8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (n8Var = (d36Var = this.a).L1) != null && n8Var.isShowing()) {
            d36Var.L1.d(true);
        }
    }
}
