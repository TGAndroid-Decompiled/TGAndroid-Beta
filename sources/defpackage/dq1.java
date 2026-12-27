package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;
public final class dq1 implements View.OnClickListener {
    public final byte a;
    public final y66 b;

    public dq1(y66 y66Var, wd wdVar) {
        this.a = (byte) 1;
        this.b = y66Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        y66 y66Var = this.b;
        switch (b) {
            case 0:
                y66Var.s();
                return;
            case 1:
                if (y66Var.Q) {
                    y66Var.v();
                    return;
                }
                return;
            case 2:
                Drawable[] drawableArr = PhotoViewer.i9;
                y66Var.s();
                return;
            default:
                y66Var.s();
                return;
        }
    }

    public dq1(y66 y66Var, byte b) {
        this.a = b;
        this.b = y66Var;
    }
}
