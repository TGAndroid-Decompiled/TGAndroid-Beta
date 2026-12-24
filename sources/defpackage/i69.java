package defpackage;

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class i69 implements Runnable {
    public final byte a;
    public final c19 b;

    public i69(c19 c19Var, byte b) {
        this.a = b;
        this.b = c19Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        c19 c19Var = this.b;
        switch (b) {
            case 0:
                int i = ProfileStoriesView.t0;
                ProfileActivity profileActivity = c19Var.v0;
                RectF rectF = ProfileActivity.g7;
                profileActivity.n3(false);
                return;
            default:
                c19Var.invalidate();
                return;
        }
    }
}
