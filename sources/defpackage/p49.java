package defpackage;

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class p49 implements Runnable {
    public final byte a;
    public final nz8 b;

    public p49(nz8 nz8Var, byte b) {
        this.a = b;
        this.b = nz8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nz8 nz8Var = this.b;
        switch (b) {
            case 0:
                int i = ProfileStoriesView.t0;
                ProfileActivity profileActivity = nz8Var.v0;
                RectF rectF = ProfileActivity.s7;
                profileActivity.l3(false);
                return;
            default:
                nz8Var.invalidate();
                return;
        }
    }
}
