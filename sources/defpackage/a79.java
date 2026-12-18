package defpackage;

import org.telegram.ui.ProfileActivity;
public final class a79 implements Runnable {
    public final byte a;
    public final b79 b;

    public a79(b79 b79Var, byte b) {
        this.a = b;
        this.b = b79Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        b79 b79Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = b79Var.h0;
                o69 o69Var = profileActivity.n6;
                if (o69Var != null) {
                    o69Var.dismiss();
                    profileActivity.n6 = null;
                    return;
                }
                return;
            default:
                try {
                    bn9 currentListView = b79Var.b0.R.getCurrentListView();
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
