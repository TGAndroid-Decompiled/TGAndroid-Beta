package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;
public final class q46 implements m8, tmc {
    public final j56 a;

    public q46(j56 j56Var) {
        this.a = j56Var;
    }

    @Override
    public final void h(Object obj, TLRPC.Document document, Boolean bool) {
        z46 Y = this.a.Y(obj, document, true);
        if (bool.booleanValue()) {
            Y.setScale(1.5f);
        }
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        j56 j56Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (j56Var = this.a).s1) != null && o8Var.isShowing()) {
            j56Var.s1.d(true);
        }
    }
}
