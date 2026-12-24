package defpackage;

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;
public final class n10 implements View.OnClickListener {
    public final byte a;
    public final vz0 b;

    public n10(vz0 vz0Var, byte b) {
        this.a = b;
        this.b = vz0Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        vz0 vz0Var = this.b;
        switch (b) {
            case 0:
                vz0Var.run();
                return;
            default:
                RectF rectF = ProfileActivity.o7;
                vz0Var.run();
                return;
        }
    }
}
