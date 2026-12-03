package defpackage;

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class q09 implements Runnable {
    public final byte a;
    public final tv8 b;

    public q09(tv8 tv8Var, byte b) {
        this.a = b;
        this.b = tv8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tv8 tv8Var = this.b;
        switch (b) {
            case 0:
                int i = ProfileStoriesView.t0;
                ProfileActivity profileActivity = tv8Var.v0;
                RectF rectF = ProfileActivity.Z6;
                profileActivity.a3(false);
                return;
            default:
                tv8Var.invalidate();
                return;
        }
    }
}
