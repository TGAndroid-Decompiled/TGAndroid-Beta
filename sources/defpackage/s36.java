package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
public final class s36 implements m8, tkc {
    public final l46 a;

    public s36(l46 l46Var) {
        this.a = l46Var;
    }

    @Override
    public final void h(KeyEvent keyEvent) {
        l46 l46Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (l46Var = this.a).r1) != null && o8Var.isShowing()) {
            l46Var.r1.d(true);
        }
    }

    @Override
    public final void k(Object obj, TLRPC.Document document, Boolean bool) {
        b46 Y = this.a.Y(obj, document, true);
        if (bool.booleanValue()) {
            Y.setScale(1.5f);
        }
    }
}
