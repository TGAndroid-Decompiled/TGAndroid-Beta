package defpackage;

import org.telegram.ui.ProfileActivity;
public final class j89 implements Runnable {
    public final byte a;
    public final k89 b;

    public j89(k89 k89Var, byte b) {
        this.a = b;
        this.b = k89Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k89 k89Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = k89Var.h0;
                w79 w79Var = profileActivity.f6;
                if (w79Var != null) {
                    w79Var.dismiss();
                    profileActivity.f6 = null;
                    return;
                }
                return;
            default:
                try {
                    oo9 currentListView = k89Var.b0.R.getCurrentListView();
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
