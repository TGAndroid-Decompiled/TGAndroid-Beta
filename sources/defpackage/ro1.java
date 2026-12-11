package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;
public final class ro1 implements View.OnClickListener {
    public final byte a;
    public final uz5 b;

    public ro1(uz5 uz5Var, uc ucVar) {
        this.a = (byte) 1;
        this.b = uz5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        uz5 uz5Var = this.b;
        switch (b) {
            case 0:
                uz5Var.s();
                return;
            case 1:
                if (uz5Var.Q) {
                    uz5Var.v();
                    return;
                }
                return;
            case 2:
                Drawable[] drawableArr = PhotoViewer.f9;
                uz5Var.s();
                return;
            default:
                uz5Var.s();
                return;
        }
    }

    public ro1(uz5 uz5Var, byte b) {
        this.a = b;
        this.b = uz5Var;
    }
}
