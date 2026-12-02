package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class ab5 extends pc0 {
    public final ed5 V;

    public ab5(ed5 ed5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.V = ed5Var;
    }

    @Override
    public final void c() {
        ed5 ed5Var = this.V;
        k5 k5Var = ed5Var.j1;
        bb5 bb5Var = ed5Var.h1;
        long dialogId = bb5Var.getDialogId();
        if (dialogId > 0) {
            TLRPC.User X1 = zg7.s1(k5Var.a).X1(Long.valueOf(dialogId));
            bb5Var.H(null, dr5.m(k5Var.a, 0, X1), dr5.m(k5Var.a, 1, X1), false);
        }
    }
}
