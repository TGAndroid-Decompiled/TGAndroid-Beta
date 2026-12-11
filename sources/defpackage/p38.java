package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
public final class p38 implements m8, tkc {
    public final m48 a;

    public p38(m48 m48Var) {
        this.a = m48Var;
    }

    @Override
    public final void h(KeyEvent keyEvent) {
        m48 m48Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (m48Var = this.a).h1) != null && o8Var.isShowing()) {
            m48Var.h1.d(true);
        }
    }

    @Override
    public final void k(Object obj, TLRPC.Document document, Boolean bool) {
        m48 m48Var = this.a;
        m48Var.P1 = true;
        d48 e0 = m48Var.e0(obj, document);
        if (bool.booleanValue()) {
            e0.setScale(1.5f);
        }
        m48Var.U(e0);
    }
}
