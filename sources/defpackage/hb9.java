package defpackage;

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class hb9 implements Runnable {
    public final byte a;
    public final g69 b;

    public hb9(g69 g69Var, byte b) {
        this.a = b;
        this.b = g69Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g69 g69Var = this.b;
        switch (b) {
            case 0:
                int i = ProfileStoriesView.w0;
                ProfileActivity profileActivity = g69Var.y0;
                RectF rectF = ProfileActivity.v7;
                profileActivity.s3(false);
                return;
            default:
                g69Var.invalidate();
                return;
        }
    }
}
