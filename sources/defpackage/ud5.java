package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class ud5 extends bd0 {
    public final xf5 V;

    public ud5(xf5 xf5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.V = xf5Var;
    }

    @Override
    public final void c() {
        xf5 xf5Var = this.V;
        k5 k5Var = xf5Var.j1;
        vd5 vd5Var = xf5Var.h1;
        long dialogId = vd5Var.getDialogId();
        if (dialogId > 0) {
            TLRPC.User X1 = oj7.s1(k5Var.a).X1(Long.valueOf(dialogId));
            vd5Var.H(null, vt5.m(k5Var.a, 0, X1), vt5.m(k5Var.a, 1, X1), false);
        }
    }
}
