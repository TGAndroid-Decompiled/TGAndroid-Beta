package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;
public final class eo1 implements View.OnClickListener {
    public final byte a;
    public final ix5 b;

    public eo1(ix5 ix5Var, jc jcVar) {
        this.a = (byte) 1;
        this.b = ix5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ix5 ix5Var = this.b;
        switch (b) {
            case 0:
                ix5Var.s();
                return;
            case 1:
                if (ix5Var.O) {
                    ix5Var.v();
                    return;
                }
                return;
            case 2:
                Drawable[] drawableArr = PhotoViewer.e9;
                ix5Var.s();
                return;
            default:
                ix5Var.s();
                return;
        }
    }

    public eo1(ix5 ix5Var, byte b) {
        this.a = b;
        this.b = ix5Var;
    }
}
