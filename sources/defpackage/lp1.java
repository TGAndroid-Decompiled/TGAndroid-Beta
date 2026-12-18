package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;
public final class lp1 implements View.OnClickListener {
    public final byte a;
    public final y56 b;

    public lp1(y56 y56Var, vc vcVar) {
        this.a = (byte) 1;
        this.b = y56Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        y56 y56Var = this.b;
        switch (b) {
            case 0:
                y56Var.s();
                return;
            case 1:
                if (y56Var.Q) {
                    y56Var.v();
                    return;
                }
                return;
            case 2:
                Drawable[] drawableArr = PhotoViewer.i9;
                y56Var.s();
                return;
            default:
                y56Var.s();
                return;
        }
    }

    public lp1(y56 y56Var, byte b) {
        this.a = b;
        this.b = y56Var;
    }
}
