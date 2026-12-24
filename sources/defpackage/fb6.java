package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
public final class fb6 implements m8, gyc {
    public final zb6 a;

    public fb6(zb6 zb6Var) {
        this.a = zb6Var;
    }

    @Override
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        pb6 Y = this.a.Y(obj, document, true);
        if (bool.booleanValue()) {
            Y.setScale(1.5f);
        }
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        zb6 zb6Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (zb6Var = this.a).w1) != null && o8Var.isShowing()) {
            zb6Var.w1.d(true);
        }
    }
}
