package defpackage;

import org.telegram.ui.ProfileActivity;
public final class g09 implements Runnable {
    public final byte a;
    public final h09 b;

    public g09(h09 h09Var, byte b) {
        this.a = b;
        this.b = h09Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        h09 h09Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = h09Var.e0;
                sz8 sz8Var = profileActivity.k6;
                if (sz8Var != null) {
                    sz8Var.dismiss();
                    profileActivity.k6 = null;
                    return;
                }
                return;
            default:
                try {
                    dg9 currentListView = h09Var.V.O.getCurrentListView();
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
