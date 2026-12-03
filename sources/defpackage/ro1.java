package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;
public final class ro1 implements View.OnClickListener {
    public final byte a;
    public final by5 b;

    public ro1(by5 by5Var, rc rcVar) {
        this.a = (byte) 1;
        this.b = by5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        by5 by5Var = this.b;
        switch (b) {
            case 0:
                by5Var.s();
                return;
            case 1:
                if (by5Var.O) {
                    by5Var.v();
                    return;
                }
                return;
            case 2:
                Drawable[] drawableArr = PhotoViewer.e9;
                by5Var.s();
                return;
            default:
                by5Var.s();
                return;
        }
    }

    public ro1(by5 by5Var, byte b) {
        this.a = b;
        this.b = by5Var;
    }
}
