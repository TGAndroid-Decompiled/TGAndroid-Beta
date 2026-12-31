package defpackage;

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class k09 implements Runnable {
    public final byte a;
    public final qv8 b;

    public k09(qv8 qv8Var, byte b) {
        this.a = b;
        this.b = qv8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qv8 qv8Var = this.b;
        switch (b) {
            case 0:
                int i = ProfileStoriesView.w0;
                ProfileActivity profileActivity = qv8Var.y0;
                RectF rectF = ProfileActivity.o7;
                profileActivity.x3(false);
                return;
            default:
                qv8Var.invalidate();
                return;
        }
    }
}
