package defpackage;

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class uc9 implements Runnable {
    public final byte a;
    public final q79 b;

    public uc9(q79 q79Var, byte b) {
        this.a = b;
        this.b = q79Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        q79 q79Var = this.b;
        switch (b) {
            case 0:
                int i = ProfileStoriesView.w0;
                ProfileActivity profileActivity = q79Var.y0;
                RectF rectF = ProfileActivity.o7;
                profileActivity.x3(false);
                return;
            default:
                q79Var.invalidate();
                return;
        }
    }
}
