package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;
public final class ro1 implements View.OnClickListener {
    public final byte a;
    public final cy5 b;

    public ro1(cy5 cy5Var, rc rcVar) {
        this.a = (byte) 1;
        this.b = cy5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        cy5 cy5Var = this.b;
        switch (b) {
            case 0:
                cy5Var.s();
                return;
            case 1:
                if (cy5Var.O) {
                    cy5Var.v();
                    return;
                }
                return;
            case 2:
                Drawable[] drawableArr = PhotoViewer.e9;
                cy5Var.s();
                return;
            default:
                cy5Var.s();
                return;
        }
    }

    public ro1(cy5 cy5Var, byte b) {
        this.a = b;
        this.b = cy5Var;
    }
}
