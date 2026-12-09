package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
public final class u36 implements m8, clc {
    public final o46 a;

    public u36(o46 o46Var) {
        this.a = o46Var;
    }

    @Override
    public final void h(KeyEvent keyEvent) {
        o46 o46Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (o46Var = this.a).r1) != null && o8Var.isShowing()) {
            o46Var.r1.d(true);
        }
    }

    @Override
    public final void j(Object obj, TLRPC.Document document, Boolean bool) {
        d46 Y = this.a.Y(obj, document, true);
        if (bool.booleanValue()) {
            Y.setScale(1.5f);
        }
    }
}
