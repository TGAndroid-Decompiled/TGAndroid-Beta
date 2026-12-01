package defpackage;

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class a09 implements Runnable {
    public final byte a;
    public final ev8 b;

    public a09(ev8 ev8Var, byte b) {
        this.a = b;
        this.b = ev8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ev8 ev8Var = this.b;
        switch (b) {
            case 0:
                int i = ProfileStoriesView.t0;
                ProfileActivity profileActivity = ev8Var.v0;
                RectF rectF = ProfileActivity.Z6;
                profileActivity.a3(false);
                return;
            default:
                ev8Var.invalidate();
                return;
        }
    }
}
