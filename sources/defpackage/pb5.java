package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class pb5 extends vc0 {
    public final td5 V;

    public pb5(td5 td5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.V = td5Var;
    }

    @Override
    public final void c() {
        td5 td5Var = this.V;
        k5 k5Var = td5Var.j1;
        qb5 qb5Var = td5Var.h1;
        long dialogId = qb5Var.getDialogId();
        if (dialogId > 0) {
            TLRPC.User X1 = qh7.s1(k5Var.a).X1(Long.valueOf(dialogId));
            qb5Var.H(null, sr5.m(k5Var.a, 0, X1), sr5.m(k5Var.a, 1, X1), false);
        }
    }
}
