package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;
public final class qo1 implements View.OnClickListener {
    public final byte a;
    public final s06 b;

    public qo1(s06 s06Var, vc vcVar) {
        this.a = (byte) 1;
        this.b = s06Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        s06 s06Var = this.b;
        switch (b) {
            case 0:
                s06Var.s();
                return;
            case 1:
                if (s06Var.Q) {
                    s06Var.v();
                    return;
                }
                return;
            case 2:
                Drawable[] drawableArr = PhotoViewer.f9;
                s06Var.s();
                return;
            default:
                s06Var.s();
                return;
        }
    }

    public qo1(s06 s06Var, byte b) {
        this.a = b;
        this.b = s06Var;
    }
}
