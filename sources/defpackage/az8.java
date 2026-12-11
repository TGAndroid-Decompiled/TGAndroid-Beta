package defpackage;

import org.telegram.ui.ProfileActivity;
public final class az8 implements Runnable {
    public final byte a;
    public final bz8 b;

    public az8(bz8 bz8Var, byte b) {
        this.a = b;
        this.b = bz8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bz8 bz8Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = bz8Var.d0;
                oy8 oy8Var = profileActivity.k6;
                if (oy8Var != null) {
                    oy8Var.dismiss();
                    profileActivity.k6 = null;
                    return;
                }
                return;
            default:
                try {
                    ye9 currentListView = bz8Var.U.O.getCurrentListView();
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
