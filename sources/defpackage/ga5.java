package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class ga5 extends cc0 {
    public final jc5 V;

    public ga5(jc5 jc5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.V = jc5Var;
    }

    @Override
    public final void c() {
        jc5 jc5Var = this.V;
        k5 k5Var = jc5Var.j1;
        ha5 ha5Var = jc5Var.h1;
        long dialogId = ha5Var.getDialogId();
        if (dialogId > 0) {
            TLRPC.User X1 = fg7.s1(k5Var.a).X1(Long.valueOf(dialogId));
            ha5Var.H(null, jq5.m(k5Var.a, 0, X1), jq5.m(k5Var.a, 1, X1), false);
        }
    }
}
