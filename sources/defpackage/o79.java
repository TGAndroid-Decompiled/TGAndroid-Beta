package defpackage;

import org.telegram.ui.ProfileActivity;
public final class o79 implements Runnable {
    public final byte a;
    public final p79 b;

    public o79(p79 p79Var, byte b) {
        this.a = b;
        this.b = p79Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        p79 p79Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = p79Var.h0;
                c79 c79Var = profileActivity.f6;
                if (c79Var != null) {
                    c79Var.dismiss();
                    profileActivity.f6 = null;
                    return;
                }
                return;
            default:
                try {
                    un9 currentListView = p79Var.b0.R.getCurrentListView();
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
