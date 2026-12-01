package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;
public final class eo1 implements View.OnClickListener {
    public final byte a;
    public final hx5 b;

    public eo1(hx5 hx5Var, jc jcVar) {
        this.a = (byte) 1;
        this.b = hx5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        hx5 hx5Var = this.b;
        switch (b) {
            case 0:
                hx5Var.s();
                return;
            case 1:
                if (hx5Var.O) {
                    hx5Var.v();
                    return;
                }
                return;
            case 2:
                Drawable[] drawableArr = PhotoViewer.e9;
                hx5Var.s();
                return;
            default:
                hx5Var.s();
                return;
        }
    }

    public eo1(hx5 hx5Var, byte b) {
        this.a = b;
        this.b = hx5Var;
    }
}
