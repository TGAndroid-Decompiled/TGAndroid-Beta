package defpackage;

import org.telegram.ui.LaunchActivity;
public final class ec5 extends od0 {
    public final rd5 b0;

    public ec5(rd5 rd5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.b0 = rd5Var;
    }

    @Override
    public final void c() {
        rd5 rd5Var = this.b0;
        l5 l5Var = rd5Var.m1;
        fc5 fc5Var = rd5Var.k1;
        long dialogId = fc5Var.getDialogId();
        if (dialogId > 0) {
            s8d b2 = gg7.w1(l5Var.a).b2(Long.valueOf(dialogId));
            fc5Var.H(null, tq5.m(l5Var.a, 0, b2), tq5.m(l5Var.a, 1, b2), false);
        }
    }
}
