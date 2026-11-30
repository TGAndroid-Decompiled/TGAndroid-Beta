package defpackage;

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class nx8 implements Runnable {
    public final byte a;
    public final qs8 b;

    public nx8(qs8 qs8Var, byte b) {
        this.a = b;
        this.b = qs8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qs8 qs8Var = this.b;
        switch (b) {
            case 0:
                int i = ProfileStoriesView.t0;
                ProfileActivity profileActivity = qs8Var.v0;
                RectF rectF = ProfileActivity.Z6;
                profileActivity.Z2(false);
                return;
            default:
                qs8Var.invalidate();
                return;
        }
    }
}
