package defpackage;

import org.telegram.ui.ProfileActivity;
public final class dy8 implements Runnable {
    public final byte a;
    public final ey8 b;

    public dy8(ey8 ey8Var, byte b) {
        this.a = b;
        this.b = ey8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ey8 ey8Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = ey8Var.d0;
                rx8 rx8Var = profileActivity.k6;
                if (rx8Var != null) {
                    rx8Var.dismiss();
                    profileActivity.k6 = null;
                    return;
                }
                return;
            default:
                try {
                    ce9 currentListView = ey8Var.U.O.getCurrentListView();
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
