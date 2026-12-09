package defpackage;

import org.telegram.ui.ProfileActivity;
public final class jz8 implements Runnable {
    public final byte a;
    public final kz8 b;

    public jz8(kz8 kz8Var, byte b) {
        this.a = b;
        this.b = kz8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kz8 kz8Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = kz8Var.d0;
                xy8 xy8Var = profileActivity.k6;
                if (xy8Var != null) {
                    xy8Var.dismiss();
                    profileActivity.k6 = null;
                    return;
                }
                return;
            default:
                try {
                    hf9 currentListView = kz8Var.U.O.getCurrentListView();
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
