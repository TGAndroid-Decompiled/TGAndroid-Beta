package defpackage;

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class h29 implements Runnable {
    public final byte a;
    public final jx8 b;

    public h29(jx8 jx8Var, byte b) {
        this.a = b;
        this.b = jx8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jx8 jx8Var = this.b;
        switch (b) {
            case 0:
                int i = ProfileStoriesView.t0;
                ProfileActivity profileActivity = jx8Var.v0;
                RectF rectF = ProfileActivity.s7;
                profileActivity.k3(false);
                return;
            default:
                jx8Var.invalidate();
                return;
        }
    }
}
