package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;
public final class qo1 implements View.OnClickListener {
    public final byte a;
    public final q06 b;

    public qo1(q06 q06Var, vc vcVar) {
        this.a = (byte) 1;
        this.b = q06Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        q06 q06Var = this.b;
        switch (b) {
            case 0:
                q06Var.s();
                return;
            case 1:
                if (q06Var.Q) {
                    q06Var.v();
                    return;
                }
                return;
            case 2:
                Drawable[] drawableArr = PhotoViewer.f9;
                q06Var.s();
                return;
            default:
                q06Var.s();
                return;
        }
    }

    public qo1(q06 q06Var, byte b) {
        this.a = b;
        this.b = q06Var;
    }
}
