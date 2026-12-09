package defpackage;

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class s39 implements Runnable {
    public final byte a;
    public final py8 b;

    public s39(py8 py8Var, byte b) {
        this.a = b;
        this.b = py8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        py8 py8Var = this.b;
        switch (b) {
            case 0:
                int i = ProfileStoriesView.t0;
                ProfileActivity profileActivity = py8Var.v0;
                RectF rectF = ProfileActivity.s7;
                profileActivity.k3(false);
                return;
            default:
                py8Var.invalidate();
                return;
        }
    }
}
