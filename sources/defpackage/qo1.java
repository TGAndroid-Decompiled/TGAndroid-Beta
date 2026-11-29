package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;
public final class qo1 implements View.OnClickListener {
    public final byte a;
    public final bw5 b;

    public qo1(bw5 bw5Var, kd kdVar) {
        this.a = (byte) 1;
        this.b = bw5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        bw5 bw5Var = this.b;
        switch (b) {
            case 0:
                bw5Var.r();
                return;
            case 1:
                if (bw5Var.J) {
                    bw5Var.u();
                    return;
                }
                return;
            case 2:
                Drawable[] drawableArr = PhotoViewer.e9;
                bw5Var.r();
                return;
            default:
                bw5Var.r();
                return;
        }
    }

    public qo1(bw5 bw5Var, byte b) {
        this.a = b;
        this.b = bw5Var;
    }
}
