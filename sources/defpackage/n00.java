package defpackage;

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;
public final class n00 implements View.OnClickListener {
    public final byte a;
    public final wy0 b;

    public n00(wy0 wy0Var, byte b) {
        this.a = b;
        this.b = wy0Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        wy0 wy0Var = this.b;
        switch (b) {
            case 0:
                wy0Var.run();
                return;
            default:
                RectF rectF = ProfileActivity.v7;
                wy0Var.run();
                return;
        }
    }
}
