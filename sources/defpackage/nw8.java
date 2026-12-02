package defpackage;

import org.telegram.ui.ProfileActivity;
public final class nw8 implements Runnable {
    public final byte a;
    public final ow8 b;

    public nw8(ow8 ow8Var, byte b) {
        this.a = b;
        this.b = ow8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ow8 ow8Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = ow8Var.x0;
                aw8 aw8Var = profileActivity.T5;
                if (aw8Var != null) {
                    aw8Var.dismiss();
                    profileActivity.T5 = null;
                    return;
                }
                return;
            default:
                try {
                    mc9 currentListView = ow8Var.r0.O.getCurrentListView();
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
