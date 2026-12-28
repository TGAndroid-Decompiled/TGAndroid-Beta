package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.PhotoViewer;
public final class ni implements Runnable {
    public final byte a;
    public final ym5 b;

    public ni(ym5 ym5Var, byte b) {
        this.a = b;
        this.b = ym5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ym5 ym5Var = this.b;
        switch (b) {
            case 0:
                nm.F2(ym5Var);
                return;
            case 1:
                nm.F2(ym5Var);
                return;
            case 2:
                nm.F2(ym5Var);
                return;
            case 3:
                float[] fArr = FragmentContextView.Z0;
                nm.F2(ym5Var);
                return;
            case 4:
            case 7:
                ym5Var.f(true);
                return;
            case 5:
                ym5Var.B();
                return;
            case 6:
                Drawable[] drawableArr = PhotoViewer.i9;
                nm.F2(ym5Var);
                return;
            case 8:
                nm.F2(ym5Var);
                return;
            case 9:
                nm.F2(ym5Var);
                return;
            default:
                nm.F2(ym5Var);
                return;
        }
    }
}
