package defpackage;

import org.telegram.ui.ProfileActivity;
public final class j09 implements Runnable {
    public final byte a;
    public final k09 b;

    public j09(k09 k09Var, byte b) {
        this.a = b;
        this.b = k09Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k09 k09Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = k09Var.e0;
                vz8 vz8Var = profileActivity.k6;
                if (vz8Var != null) {
                    vz8Var.dismiss();
                    profileActivity.k6 = null;
                    return;
                }
                return;
            default:
                try {
                    gg9 currentListView = k09Var.V.O.getCurrentListView();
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
