package defpackage;

import org.telegram.ui.ProfileActivity;
public final class sv8 implements Runnable {
    public final byte a;
    public final tv8 b;

    public sv8(tv8 tv8Var, byte b) {
        this.a = b;
        this.b = tv8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tv8 tv8Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = tv8Var.t0;
                gv8 gv8Var = profileActivity.T5;
                if (gv8Var != null) {
                    gv8Var.dismiss();
                    profileActivity.T5 = null;
                    return;
                }
                return;
            default:
                try {
                    qb9 currentListView = tv8Var.n0.O.getCurrentListView();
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
