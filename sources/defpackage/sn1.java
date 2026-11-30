package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;
public final class sn1 implements View.OnClickListener {
    public final byte a;
    public final jw5 b;

    public sn1(jw5 jw5Var, kc kcVar) {
        this.a = (byte) 1;
        this.b = jw5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        jw5 jw5Var = this.b;
        switch (b) {
            case 0:
                jw5Var.s();
                return;
            case 1:
                if (jw5Var.O) {
                    jw5Var.v();
                    return;
                }
                return;
            case 2:
                Drawable[] drawableArr = PhotoViewer.e9;
                jw5Var.s();
                return;
            default:
                jw5Var.s();
                return;
        }
    }

    public sn1(jw5 jw5Var, byte b) {
        this.a = b;
        this.b = jw5Var;
    }
}
