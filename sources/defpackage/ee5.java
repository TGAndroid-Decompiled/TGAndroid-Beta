package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class ee5 extends bd0 {
    public final jg5 V;

    public ee5(jg5 jg5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.V = jg5Var;
    }

    @Override
    public final void c() {
        jg5 jg5Var = this.V;
        k5 k5Var = jg5Var.j1;
        fe5 fe5Var = jg5Var.h1;
        long dialogId = fe5Var.getDialogId();
        if (dialogId > 0) {
            TLRPC.User Z1 = pk7.u1(k5Var.a).Z1(Long.valueOf(dialogId));
            fe5Var.H(null, gu5.m(k5Var.a, 0, Z1), gu5.m(k5Var.a, 1, Z1), false);
        }
    }
}
