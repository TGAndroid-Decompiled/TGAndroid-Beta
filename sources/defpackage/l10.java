package defpackage;

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;
public final class l10 implements View.OnClickListener {
    public final byte a;
    public final qz0 b;

    public l10(qz0 qz0Var, byte b) {
        this.a = b;
        this.b = qz0Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        qz0 qz0Var = this.b;
        switch (b) {
            case 0:
                qz0Var.run();
                return;
            default:
                RectF rectF = ProfileActivity.o7;
                qz0Var.run();
                return;
        }
    }
}
