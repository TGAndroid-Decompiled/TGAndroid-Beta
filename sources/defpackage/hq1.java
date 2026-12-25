package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;
public final class hq1 implements View.OnClickListener {
    public final byte a;
    public final d76 b;

    public hq1(d76 d76Var, wd wdVar) {
        this.a = (byte) 1;
        this.b = d76Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        d76 d76Var = this.b;
        switch (b) {
            case 0:
                d76Var.s();
                return;
            case 1:
                if (d76Var.Q) {
                    d76Var.v();
                    return;
                }
                return;
            case 2:
                Drawable[] drawableArr = PhotoViewer.i9;
                d76Var.s();
                return;
            default:
                d76Var.s();
                return;
        }
    }

    public hq1(d76 d76Var, byte b) {
        this.a = b;
        this.b = d76Var;
    }
}
