package defpackage;

import org.telegram.ui.ProfileActivity;
public final class mw8 implements Runnable {
    public final byte a;
    public final nw8 b;

    public mw8(nw8 nw8Var, byte b) {
        this.a = b;
        this.b = nw8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nw8 nw8Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = nw8Var.x0;
                zv8 zv8Var = profileActivity.T5;
                if (zv8Var != null) {
                    zv8Var.dismiss();
                    profileActivity.T5 = null;
                    return;
                }
                return;
            default:
                try {
                    lc9 currentListView = nw8Var.r0.O.getCurrentListView();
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
