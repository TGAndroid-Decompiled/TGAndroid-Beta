package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
public final class b48 implements m8, clc {
    public final y48 a;

    public b48(y48 y48Var) {
        this.a = y48Var;
    }

    @Override
    public final void h(KeyEvent keyEvent) {
        y48 y48Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (y48Var = this.a).h1) != null && o8Var.isShowing()) {
            y48Var.h1.d(true);
        }
    }

    @Override
    public final void j(Object obj, TLRPC.Document document, Boolean bool) {
        y48 y48Var = this.a;
        y48Var.P1 = true;
        p48 e0 = y48Var.e0(obj, document);
        if (bool.booleanValue()) {
            e0.setScale(1.5f);
        }
        y48Var.U(e0);
    }
}
