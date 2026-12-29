package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;
public final class vo1 implements View.OnClickListener {
    public final byte a;
    public final h16 b;

    public vo1(h16 h16Var, sd sdVar) {
        this.a = (byte) 1;
        this.b = h16Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        h16 h16Var = this.b;
        switch (b) {
            case 0:
                h16Var.s();
                return;
            case 1:
                if (h16Var.Q) {
                    h16Var.v();
                    return;
                }
                return;
            case 2:
                Drawable[] drawableArr = PhotoViewer.m9;
                h16Var.s();
                return;
            default:
                h16Var.s();
                return;
        }
    }

    public vo1(h16 h16Var, byte b) {
        this.a = b;
        this.b = h16Var;
    }
}
