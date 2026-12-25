package defpackage;

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;
public final class n10 implements View.OnClickListener {
    public final byte a;
    public final uz0 b;

    public n10(uz0 uz0Var, byte b) {
        this.a = b;
        this.b = uz0Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        uz0 uz0Var = this.b;
        switch (b) {
            case 0:
                uz0Var.run();
                return;
            default:
                RectF rectF = ProfileActivity.o7;
                uz0Var.run();
                return;
        }
    }
}
