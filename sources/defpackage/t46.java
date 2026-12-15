package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
public final class t46 implements m8, ymc {
    public final m56 a;

    public t46(m56 m56Var) {
        this.a = m56Var;
    }

    @Override
    public final void h(Object obj, TLRPC.Document document, Boolean bool) {
        c56 Y = this.a.Y(obj, document, true);
        if (bool.booleanValue()) {
            Y.setScale(1.5f);
        }
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        m56 m56Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (m56Var = this.a).s1) != null && o8Var.isShowing()) {
            m56Var.s1.d(true);
        }
    }
}
