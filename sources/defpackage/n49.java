package defpackage;

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class n49 implements Runnable {
    public final byte a;
    public final lz8 b;

    public n49(lz8 lz8Var, byte b) {
        this.a = b;
        this.b = lz8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lz8 lz8Var = this.b;
        switch (b) {
            case 0:
                int i = ProfileStoriesView.t0;
                ProfileActivity profileActivity = lz8Var.v0;
                RectF rectF = ProfileActivity.s7;
                profileActivity.l3(false);
                return;
            default:
                lz8Var.invalidate();
                return;
        }
    }
}
