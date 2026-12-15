package defpackage;

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class m49 implements Runnable {
    public final byte a;
    public final kz8 b;

    public m49(kz8 kz8Var, byte b) {
        this.a = b;
        this.b = kz8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kz8 kz8Var = this.b;
        switch (b) {
            case 0:
                int i = ProfileStoriesView.t0;
                ProfileActivity profileActivity = kz8Var.v0;
                RectF rectF = ProfileActivity.s7;
                profileActivity.l3(false);
                return;
            default:
                kz8Var.invalidate();
                return;
        }
    }
}
