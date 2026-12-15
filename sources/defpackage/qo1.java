package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;
public final class qo1 implements View.OnClickListener {
    public final byte a;
    public final v06 b;

    public qo1(v06 v06Var, vc vcVar) {
        this.a = (byte) 1;
        this.b = v06Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        v06 v06Var = this.b;
        switch (b) {
            case 0:
                v06Var.s();
                return;
            case 1:
                if (v06Var.Q) {
                    v06Var.v();
                    return;
                }
                return;
            case 2:
                Drawable[] drawableArr = PhotoViewer.f9;
                v06Var.s();
                return;
            default:
                v06Var.s();
                return;
        }
    }

    public qo1(v06 v06Var, byte b) {
        this.a = b;
        this.b = v06Var;
    }
}
