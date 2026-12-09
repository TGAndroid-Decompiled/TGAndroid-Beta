package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class uc5 extends ad0 {
    public final xe5 V;

    public uc5(xe5 xe5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.V = xe5Var;
    }

    @Override
    public final void c() {
        xe5 xe5Var = this.V;
        k5 k5Var = xe5Var.j1;
        vc5 vc5Var = xe5Var.h1;
        long dialogId = vc5Var.getDialogId();
        if (dialogId > 0) {
            TLRPC.User X1 = xi7.s1(k5Var.a).X1(Long.valueOf(dialogId));
            vc5Var.H(null, ws5.m(k5Var.a, 0, X1), ws5.m(k5Var.a, 1, X1), false);
        }
    }
}
