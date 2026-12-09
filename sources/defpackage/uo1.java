package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;
public final class uo1 implements View.OnClickListener {
    public final byte a;
    public final wz5 b;

    public uo1(wz5 wz5Var, vc vcVar) {
        this.a = (byte) 1;
        this.b = wz5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        wz5 wz5Var = this.b;
        switch (b) {
            case 0:
                wz5Var.s();
                return;
            case 1:
                if (wz5Var.Q) {
                    wz5Var.v();
                    return;
                }
                return;
            case 2:
                Drawable[] drawableArr = PhotoViewer.f9;
                wz5Var.s();
                return;
            default:
                wz5Var.s();
                return;
        }
    }

    public uo1(wz5 wz5Var, byte b) {
        this.a = b;
        this.b = wz5Var;
    }
}
