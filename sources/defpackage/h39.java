package defpackage;

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class h39 implements Runnable {
    public final byte a;
    public final gy8 b;

    public h39(gy8 gy8Var, byte b) {
        this.a = b;
        this.b = gy8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gy8 gy8Var = this.b;
        switch (b) {
            case 0:
                int i = ProfileStoriesView.t0;
                ProfileActivity profileActivity = gy8Var.v0;
                RectF rectF = ProfileActivity.s7;
                profileActivity.l3(false);
                return;
            default:
                gy8Var.invalidate();
                return;
        }
    }
}
