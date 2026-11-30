package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
public final class i06 implements k8, jgc {
    public final b16 a;

    public i06(b16 b16Var) {
        this.a = b16Var;
    }

    @Override
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        r06 e0 = this.a.e0(obj, document, true);
        if (bool.booleanValue()) {
            e0.setScale(1.5f);
        }
    }

    @Override
    public final void q(KeyEvent keyEvent) {
        b16 b16Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (b16Var = this.a).H1) != null && m8Var.isShowing()) {
            b16Var.H1.d(true);
        }
    }
}
