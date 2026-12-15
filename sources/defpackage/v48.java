package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
public final class v48 implements m8, tmc {
    public final r58 a;

    public v48(r58 r58Var) {
        this.a = r58Var;
    }

    @Override
    public final void h(Object obj, TLRPC.Document document, Boolean bool) {
        r58 r58Var = this.a;
        r58Var.Q1 = true;
        j58 e0 = r58Var.e0(obj, document);
        if (bool.booleanValue()) {
            e0.setScale(1.5f);
        }
        r58Var.U(e0);
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        r58 r58Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (r58Var = this.a).i1) != null && o8Var.isShowing()) {
            r58Var.i1.d(true);
        }
    }
}
