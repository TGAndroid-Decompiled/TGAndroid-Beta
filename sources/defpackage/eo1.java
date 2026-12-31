package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;
public final class eo1 implements View.OnClickListener {
    public final byte a;
    public final wx5 b;

    public eo1(wx5 wx5Var, ud udVar) {
        this.a = (byte) 1;
        this.b = wx5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        wx5 wx5Var = this.b;
        switch (b) {
            case 0:
                wx5Var.s();
                return;
            case 1:
                if (wx5Var.Q) {
                    wx5Var.v();
                    return;
                }
                return;
            case 2:
                Drawable[] drawableArr = PhotoViewer.m9;
                wx5Var.s();
                return;
            default:
                wx5Var.s();
                return;
        }
    }

    public eo1(wx5 wx5Var, byte b) {
        this.a = b;
        this.b = wx5Var;
    }
}
