package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;
public final class po1 implements View.OnClickListener {
    public final byte a;
    public final sy5 b;

    public po1(sy5 sy5Var, uc ucVar) {
        this.a = (byte) 1;
        this.b = sy5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        sy5 sy5Var = this.b;
        switch (b) {
            case 0:
                sy5Var.s();
                return;
            case 1:
                if (sy5Var.Q) {
                    sy5Var.v();
                    return;
                }
                return;
            case 2:
                Drawable[] drawableArr = PhotoViewer.e9;
                sy5Var.s();
                return;
            default:
                sy5Var.s();
                return;
        }
    }

    public po1(sy5 sy5Var, byte b) {
        this.a = b;
        this.b = sy5Var;
    }
}
