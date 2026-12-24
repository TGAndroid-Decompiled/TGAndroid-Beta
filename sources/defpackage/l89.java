package defpackage;

import org.telegram.ui.ProfileActivity;
public final class l89 implements Runnable {
    public final byte a;
    public final m89 b;

    public l89(m89 m89Var, byte b) {
        this.a = b;
        this.b = m89Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        m89 m89Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = m89Var.h0;
                z79 z79Var = profileActivity.f6;
                if (z79Var != null) {
                    z79Var.dismiss();
                    profileActivity.f6 = null;
                    return;
                }
                return;
            default:
                try {
                    uo9 currentListView = m89Var.b0.R.getCurrentListView();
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
