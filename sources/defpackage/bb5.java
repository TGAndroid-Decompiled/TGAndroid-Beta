package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class bb5 extends qc0 {
    public final fd5 V;

    public bb5(fd5 fd5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.V = fd5Var;
    }

    @Override
    public final void c() {
        fd5 fd5Var = this.V;
        k5 k5Var = fd5Var.j1;
        cb5 cb5Var = fd5Var.h1;
        long dialogId = cb5Var.getDialogId();
        if (dialogId > 0) {
            TLRPC.User X1 = ah7.s1(k5Var.a).X1(Long.valueOf(dialogId));
            cb5Var.H(null, er5.m(k5Var.a, 0, X1), er5.m(k5Var.a, 1, X1), false);
        }
    }
}
