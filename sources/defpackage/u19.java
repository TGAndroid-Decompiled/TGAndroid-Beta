package defpackage;

import org.telegram.ui.ProfileActivity;
public final class u19 implements Runnable {
    public final byte a;
    public final v19 b;

    public u19(v19 v19Var, byte b) {
        this.a = b;
        this.b = v19Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        v19 v19Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = v19Var.e0;
                i19 i19Var = profileActivity.X5;
                if (i19Var != null) {
                    i19Var.dismiss();
                    profileActivity.X5 = null;
                    return;
                }
                return;
            default:
                try {
                    bi9 currentListView = v19Var.V.O.getCurrentListView();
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
