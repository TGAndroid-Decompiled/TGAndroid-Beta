package defpackage;

import org.telegram.ui.ProfileActivity;
public final class b09 implements Runnable {
    public final byte a;
    public final c09 b;

    public b09(c09 c09Var, byte b) {
        this.a = b;
        this.b = c09Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        c09 c09Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = c09Var.e0;
                oz8 oz8Var = profileActivity.k6;
                if (oz8Var != null) {
                    oz8Var.dismiss();
                    profileActivity.k6 = null;
                    return;
                }
                return;
            default:
                try {
                    ag9 currentListView = c09Var.V.O.getCurrentListView();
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
