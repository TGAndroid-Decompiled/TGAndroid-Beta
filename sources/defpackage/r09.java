package defpackage;

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class r09 implements Runnable {
    public final byte a;
    public final uv8 b;

    public r09(uv8 uv8Var, byte b) {
        this.a = b;
        this.b = uv8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uv8 uv8Var = this.b;
        switch (b) {
            case 0:
                int i = ProfileStoriesView.t0;
                ProfileActivity profileActivity = uv8Var.v0;
                RectF rectF = ProfileActivity.a7;
                profileActivity.a3(false);
                return;
            default:
                uv8Var.invalidate();
                return;
        }
    }
}
