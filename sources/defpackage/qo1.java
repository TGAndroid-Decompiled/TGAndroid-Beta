package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;
public final class qo1 implements View.OnClickListener {
    public final byte a;
    public final t06 b;

    public qo1(t06 t06Var, vc vcVar) {
        this.a = (byte) 1;
        this.b = t06Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        t06 t06Var = this.b;
        switch (b) {
            case 0:
                t06Var.s();
                return;
            case 1:
                if (t06Var.Q) {
                    t06Var.v();
                    return;
                }
                return;
            case 2:
                Drawable[] drawableArr = PhotoViewer.f9;
                t06Var.s();
                return;
            default:
                t06Var.s();
                return;
        }
    }

    public qo1(t06 t06Var, byte b) {
        this.a = b;
        this.b = t06Var;
    }
}
