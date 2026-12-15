package defpackage;

import org.telegram.ui.ProfileActivity;
public final class h09 implements Runnable {
    public final byte a;
    public final i09 b;

    public h09(i09 i09Var, byte b) {
        this.a = b;
        this.b = i09Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        i09 i09Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = i09Var.e0;
                tz8 tz8Var = profileActivity.k6;
                if (tz8Var != null) {
                    tz8Var.dismiss();
                    profileActivity.k6 = null;
                    return;
                }
                return;
            default:
                try {
                    eg9 currentListView = i09Var.V.O.getCurrentListView();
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
