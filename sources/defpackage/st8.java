package defpackage;

import org.telegram.ui.ProfileActivity;
public final class st8 implements Runnable {
    public final byte a;
    public final tt8 b;

    public st8(tt8 tt8Var, byte b) {
        this.a = b;
        this.b = tt8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tt8 tt8Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = tt8Var.t0;
                gt8 gt8Var = profileActivity.Y5;
                if (gt8Var != null) {
                    gt8Var.dismiss();
                    profileActivity.Y5 = null;
                    return;
                }
                return;
            default:
                try {
                    u99 currentListView = tt8Var.n0.O.getCurrentListView();
                    if (currentListView != null && currentListView.getAdapter() != null) {
                        currentListView.getAdapter().f();
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
        }
    }
}
