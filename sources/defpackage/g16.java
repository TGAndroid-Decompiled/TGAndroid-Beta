package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
public final class g16 implements k8, ohc {
    public final z16 a;

    public g16(z16 z16Var) {
        this.a = z16Var;
    }

    @Override
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        p16 e0 = this.a.e0(obj, document, true);
        if (bool.booleanValue()) {
            e0.setScale(1.5f);
        }
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        z16 z16Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (z16Var = this.a).H1) != null && m8Var.isShowing()) {
            z16Var.H1.d(true);
        }
    }
}
