package defpackage;

import org.telegram.ui.ProfileActivity;
public final class i19 implements Runnable {
    public final byte a;
    public final j19 b;

    public i19(j19 j19Var, byte b) {
        this.a = b;
        this.b = j19Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        j19 j19Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = j19Var.h0;
                w09 w09Var = profileActivity.f6;
                if (w09Var != null) {
                    w09Var.dismiss();
                    profileActivity.f6 = null;
                    return;
                }
                return;
            default:
                try {
                    ch9 currentListView = j19Var.b0.R.getCurrentListView();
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
