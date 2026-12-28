package defpackage;

import org.telegram.ui.ProfileActivity;
public final class rz8 implements Runnable {
    public final byte a;
    public final sz8 b;

    public rz8(sz8 sz8Var, byte b) {
        this.a = b;
        this.b = sz8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sz8 sz8Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = sz8Var.h0;
                fz8 fz8Var = profileActivity.f6;
                if (fz8Var != null) {
                    fz8Var.dismiss();
                    profileActivity.f6 = null;
                    return;
                }
                return;
            default:
                try {
                    kf9 currentListView = sz8Var.b0.R.getCurrentListView();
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
