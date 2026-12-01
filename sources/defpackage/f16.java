package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
public final class f16 implements k8, lhc {
    public final y16 a;

    public f16(y16 y16Var) {
        this.a = y16Var;
    }

    @Override
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        o16 e0 = this.a.e0(obj, document, true);
        if (bool.booleanValue()) {
            e0.setScale(1.5f);
        }
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        y16 y16Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (y16Var = this.a).H1) != null && m8Var.isShowing()) {
            y16Var.H1.d(true);
        }
    }
}
