package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class uj5 extends me0 {
    public final yl5 b0;

    public uj5(yl5 yl5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.b0 = yl5Var;
    }

    @Override
    public final void c() {
        yl5 yl5Var = this.b0;
        k5 k5Var = yl5Var.m1;
        vj5 vj5Var = yl5Var.k1;
        long dialogId = vj5Var.getDialogId();
        if (dialogId > 0) {
            TLRPC.User a2 = pq7.v1(k5Var.a).a2(Long.valueOf(dialogId));
            vj5Var.H(null, xz5.m(k5Var.a, 0, a2), xz5.m(k5Var.a, 1, a2), false);
        }
    }
}
