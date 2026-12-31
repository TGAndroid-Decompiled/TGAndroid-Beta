package defpackage;

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;
public final class s00 implements View.OnClickListener {
    public final byte a;
    public final fy0 b;

    public s00(fy0 fy0Var, byte b) {
        this.a = b;
        this.b = fy0Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        fy0 fy0Var = this.b;
        switch (b) {
            case 0:
                fy0Var.run();
                return;
            default:
                RectF rectF = ProfileActivity.o7;
                fy0Var.run();
                return;
        }
    }
}
