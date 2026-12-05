package defpackage;

import org.telegram.ui.ProfileActivity;
public final class tx8 implements Runnable {
    public final byte a;
    public final ux8 b;

    public tx8(ux8 ux8Var, byte b) {
        this.a = b;
        this.b = ux8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ux8 ux8Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = ux8Var.x0;
                hx8 hx8Var = profileActivity.T5;
                if (hx8Var != null) {
                    hx8Var.dismiss();
                    profileActivity.T5 = null;
                    return;
                }
                return;
            default:
                try {
                    td9 currentListView = ux8Var.r0.O.getCurrentListView();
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
