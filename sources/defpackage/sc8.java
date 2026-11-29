package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
public final class sc8 implements lhc {
    public final byte a;
    public final nq6 b;

    public sc8(nq6 nq6Var, byte b) {
        this.a = b;
        this.b = nq6Var;
    }

    @Override
    public final void a(vg4 vg4Var) {
        byte b = this.a;
        nq6 nq6Var = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.e9;
                vg4Var.c(new rk6(nq6Var, (byte) 29));
                return;
            default:
                Drawable[] drawableArr2 = PhotoViewer.e9;
                vg4Var.c(new rk6(nq6Var, (byte) 29));
                return;
        }
    }
}
