package defpackage;

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;
public final class h00 implements View.OnClickListener {
    public final byte a;
    public final iy0 b;

    public h00(iy0 iy0Var, byte b) {
        this.a = b;
        this.b = iy0Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        iy0 iy0Var = this.b;
        switch (b) {
            case 0:
                iy0Var.run();
                return;
            default:
                RectF rectF = ProfileActivity.s7;
                iy0Var.run();
                return;
        }
    }
}
