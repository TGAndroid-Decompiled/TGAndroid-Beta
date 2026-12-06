package defpackage;

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;
public final class b00 implements View.OnClickListener {
    public final byte a;
    public final dy0 b;

    public b00(dy0 dy0Var, byte b) {
        this.a = b;
        this.b = dy0Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        dy0 dy0Var = this.b;
        switch (b) {
            case 0:
                dy0Var.run();
                return;
            default:
                RectF rectF = ProfileActivity.s7;
                dy0Var.run();
                return;
        }
    }
}
