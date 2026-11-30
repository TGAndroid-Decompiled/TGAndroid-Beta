package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;
public final class sn1 implements View.OnClickListener {
    public final byte a;
    public final gv5 b;

    public sn1(gv5 gv5Var, jc jcVar) {
        this.a = (byte) 1;
        this.b = gv5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        gv5 gv5Var = this.b;
        switch (b) {
            case 0:
                gv5Var.s();
                return;
            case 1:
                if (gv5Var.O) {
                    gv5Var.v();
                    return;
                }
                return;
            case 2:
                Drawable[] drawableArr = PhotoViewer.d9;
                gv5Var.s();
                return;
            default:
                gv5Var.s();
                return;
        }
    }

    public sn1(gv5 gv5Var, byte b) {
        this.a = b;
        this.b = gv5Var;
    }
}
