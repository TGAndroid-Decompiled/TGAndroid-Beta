package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class jb5 extends qc0 {
    public final nd5 V;

    public jb5(nd5 nd5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.V = nd5Var;
    }

    @Override
    public final void c() {
        nd5 nd5Var = this.V;
        k5 k5Var = nd5Var.j1;
        kb5 kb5Var = nd5Var.h1;
        long dialogId = kb5Var.getDialogId();
        if (dialogId > 0) {
            TLRPC.User X1 = kh7.s1(k5Var.a).X1(Long.valueOf(dialogId));
            kb5Var.H(null, lr5.m(k5Var.a, 0, X1), lr5.m(k5Var.a, 1, X1), false);
        }
    }
}
