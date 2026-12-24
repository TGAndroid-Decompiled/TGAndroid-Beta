package defpackage;

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;
public final class i00 implements View.OnClickListener {
    public final byte a;
    public final ey0 b;

    public i00(ey0 ey0Var, byte b) {
        this.a = b;
        this.b = ey0Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ey0 ey0Var = this.b;
        switch (b) {
            case 0:
                ey0Var.run();
                return;
            default:
                RectF rectF = ProfileActivity.g7;
                ey0Var.run();
                return;
        }
    }
}
