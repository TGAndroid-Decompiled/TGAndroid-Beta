package defpackage;

import org.telegram.ui.ProfileActivity;
public final class su8 implements Runnable {
    public final byte a;
    public final tu8 b;

    public su8(tu8 tu8Var, byte b) {
        this.a = b;
        this.b = tu8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tu8 tu8Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = tu8Var.t0;
                gu8 gu8Var = profileActivity.T5;
                if (gu8Var != null) {
                    gu8Var.dismiss();
                    profileActivity.T5 = null;
                    return;
                }
                return;
            default:
                try {
                    ra9 currentListView = tu8Var.n0.O.getCurrentListView();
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
