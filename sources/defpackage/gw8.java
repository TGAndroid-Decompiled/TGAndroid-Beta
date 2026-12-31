package defpackage;

import org.telegram.ui.ProfileActivity;
public final class gw8 implements Runnable {
    public final byte a;
    public final hw8 b;

    public gw8(hw8 hw8Var, byte b) {
        this.a = b;
        this.b = hw8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hw8 hw8Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = hw8Var.h0;
                vv8 vv8Var = profileActivity.f6;
                if (vv8Var != null) {
                    vv8Var.dismiss();
                    profileActivity.f6 = null;
                    return;
                }
                return;
            default:
                try {
                    rb9 currentListView = hw8Var.b0.R.getCurrentListView();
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
