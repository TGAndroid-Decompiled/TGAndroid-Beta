package defpackage;

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;
public final class iz implements View.OnClickListener {
    public final byte a;
    public final lx0 b;

    public iz(lx0 lx0Var, byte b) {
        this.a = b;
        this.b = lx0Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        lx0 lx0Var = this.b;
        switch (b) {
            case 0:
                lx0Var.run();
                return;
            default:
                RectF rectF = ProfileActivity.Z6;
                lx0Var.run();
                return;
        }
    }
}
