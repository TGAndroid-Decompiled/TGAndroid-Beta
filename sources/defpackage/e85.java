package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class e85 extends sb0 {
    public final ha5 V;

    public e85(ha5 ha5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.V = ha5Var;
    }

    @Override
    public final void c() {
        ha5 ha5Var = this.V;
        k5 k5Var = ha5Var.n1;
        f85 f85Var = ha5Var.l1;
        long dialogId = f85Var.getDialogId();
        if (dialogId > 0) {
            TLRPC.User X1 = ce7.s1(k5Var.a).X1(Long.valueOf(dialogId));
            f85Var.H(null, io5.m(k5Var.a, 0, X1), io5.m(k5Var.a, 1, X1), false);
        }
    }
}
