package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
public final class o46 implements m8, mmc {
    public final h56 a;

    public o46(h56 h56Var) {
        this.a = h56Var;
    }

    @Override
    public final void h(Object obj, TLRPC.Document document, Boolean bool) {
        x46 Y = this.a.Y(obj, document, true);
        if (bool.booleanValue()) {
            Y.setScale(1.5f);
        }
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        h56 h56Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (h56Var = this.a).s1) != null && o8Var.isShowing()) {
            h56Var.s1.d(true);
        }
    }
}
