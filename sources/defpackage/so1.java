package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;
public final class so1 implements View.OnClickListener {
    public final byte a;
    public final g16 b;

    public so1(g16 g16Var, sd sdVar) {
        this.a = (byte) 1;
        this.b = g16Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        g16 g16Var = this.b;
        switch (b) {
            case 0:
                g16Var.s();
                return;
            case 1:
                if (g16Var.Q) {
                    g16Var.v();
                    return;
                }
                return;
            case 2:
                Drawable[] drawableArr = PhotoViewer.i9;
                g16Var.s();
                return;
            default:
                g16Var.s();
                return;
        }
    }

    public so1(g16 g16Var, byte b) {
        this.a = b;
        this.b = g16Var;
    }
}
