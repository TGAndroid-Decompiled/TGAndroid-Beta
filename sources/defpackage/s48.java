package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
public final class s48 implements m8, mmc {
    public final o58 a;

    public s48(o58 o58Var) {
        this.a = o58Var;
    }

    @Override
    public final void h(Object obj, TLRPC.Document document, Boolean bool) {
        o58 o58Var = this.a;
        o58Var.Q1 = true;
        g58 e0 = o58Var.e0(obj, document);
        if (bool.booleanValue()) {
            e0.setScale(1.5f);
        }
        o58Var.U(e0);
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        o58 o58Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (o58Var = this.a).i1) != null && o8Var.isShowing()) {
            o58Var.i1.d(true);
        }
    }
}
