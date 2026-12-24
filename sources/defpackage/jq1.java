package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;
public final class jq1 implements View.OnClickListener {
    public final byte a;
    public final g76 b;

    public jq1(g76 g76Var, wd wdVar) {
        this.a = (byte) 1;
        this.b = g76Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        g76 g76Var = this.b;
        switch (b) {
            case 0:
                g76Var.s();
                return;
            case 1:
                if (g76Var.Q) {
                    g76Var.v();
                    return;
                }
                return;
            case 2:
                Drawable[] drawableArr = PhotoViewer.i9;
                g76Var.s();
                return;
            default:
                g76Var.s();
                return;
        }
    }

    public jq1(g76 g76Var, byte b) {
        this.a = b;
        this.b = g76Var;
    }
}
