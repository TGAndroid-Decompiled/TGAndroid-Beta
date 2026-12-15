package defpackage;

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class j49 implements Runnable {
    public final byte a;
    public final gz8 b;

    public j49(gz8 gz8Var, byte b) {
        this.a = b;
        this.b = gz8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gz8 gz8Var = this.b;
        switch (b) {
            case 0:
                int i = ProfileStoriesView.t0;
                ProfileActivity profileActivity = gz8Var.v0;
                RectF rectF = ProfileActivity.s7;
                profileActivity.l3(false);
                return;
            default:
                gz8Var.invalidate();
                return;
        }
    }
}
