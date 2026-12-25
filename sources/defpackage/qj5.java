package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class qj5 extends me0 {
    public final ul5 b0;

    public qj5(ul5 ul5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.b0 = ul5Var;
    }

    @Override
    public final void c() {
        ul5 ul5Var = this.b0;
        k5 k5Var = ul5Var.m1;
        rj5 rj5Var = ul5Var.k1;
        long dialogId = rj5Var.getDialogId();
        if (dialogId > 0) {
            TLRPC.User b2 = cq7.w1(k5Var.a).b2(Long.valueOf(dialogId));
            rj5Var.H(null, tz5.m(k5Var.a, 0, b2), tz5.m(k5Var.a, 1, b2), false);
        }
    }
}
