package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
public final class q16 implements m8, ujf {
    public final j26 a;

    public q16(j26 j26Var) {
        this.a = j26Var;
    }

    @Override
    public final void e(Object obj, TLRPC.Document document, Boolean bool) {
        z16 Y = this.a.Y(obj, document, true);
        if (bool.booleanValue()) {
            Y.setScale(1.5f);
        }
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        j26 j26Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (j26Var = this.a).w1) != null && o8Var.isShowing()) {
            j26Var.w1.d(true);
        }
    }
}
