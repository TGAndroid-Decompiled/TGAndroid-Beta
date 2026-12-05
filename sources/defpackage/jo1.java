package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;
public final class jo1 implements View.OnClickListener {
    public final byte a;
    public final ny5 b;

    public jo1(ny5 ny5Var, sc scVar) {
        this.a = (byte) 1;
        this.b = ny5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ny5 ny5Var = this.b;
        switch (b) {
            case 0:
                ny5Var.s();
                return;
            case 1:
                if (ny5Var.P) {
                    ny5Var.v();
                    return;
                }
                return;
            case 2:
                Drawable[] drawableArr = PhotoViewer.e9;
                ny5Var.s();
                return;
            default:
                ny5Var.s();
                return;
        }
    }

    public jo1(ny5 ny5Var, byte b) {
        this.a = b;
        this.b = ny5Var;
    }
}
