package defpackage;

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class q59 implements Runnable {
    public final byte a;
    public final r09 b;

    public q59(r09 r09Var, byte b) {
        this.a = b;
        this.b = r09Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        r09 r09Var = this.b;
        switch (b) {
            case 0:
                int i = ProfileStoriesView.w0;
                ProfileActivity profileActivity = r09Var.y0;
                RectF rectF = ProfileActivity.o7;
                profileActivity.x3(false);
                return;
            default:
                r09Var.invalidate();
                return;
        }
    }
}
