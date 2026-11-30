package defpackage;

import org.telegram.ui.ProfileActivity;
public final class jt8 implements Runnable {
    public final byte a;
    public final kt8 b;

    public jt8(kt8 kt8Var, byte b) {
        this.a = b;
        this.b = kt8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kt8 kt8Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = kt8Var.n0;
                xs8 xs8Var = profileActivity.T5;
                if (xs8Var != null) {
                    xs8Var.dismiss();
                    profileActivity.T5 = null;
                    return;
                }
                return;
            default:
                try {
                    l99 currentListView = kt8Var.h0.O.getCurrentListView();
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
