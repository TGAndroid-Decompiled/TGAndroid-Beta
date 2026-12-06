package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
public final class p26 implements m8, ikc {
    public final i36 a;

    public p26(i36 i36Var) {
        this.a = i36Var;
    }

    @Override
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        y26 Y = this.a.Y(obj, document, true);
        if (bool.booleanValue()) {
            Y.setScale(1.5f);
        }
    }

    @Override
    public final void l(KeyEvent keyEvent) {
        i36 i36Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (i36Var = this.a).r1) != null && o8Var.isShowing()) {
            i36Var.r1.d(true);
        }
    }
}
