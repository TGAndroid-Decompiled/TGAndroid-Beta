package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
public final class n28 implements l8, bkc {
    public final j38 a;

    public n28(j38 j38Var) {
        this.a = j38Var;
    }

    @Override
    public final void h(Object obj, TLRPC.Document document, Boolean bool) {
        j38 j38Var = this.a;
        j38Var.j2 = true;
        b38 m0 = j38Var.m0(obj, document);
        if (bool.booleanValue()) {
            m0.setScale(1.5f);
        }
        j38Var.c0(m0);
    }

    @Override
    public final void m(KeyEvent keyEvent) {
        j38 j38Var;
        n8 n8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (n8Var = (j38Var = this.a).B1) != null && n8Var.isShowing()) {
            j38Var.B1.d(true);
        }
    }
}
