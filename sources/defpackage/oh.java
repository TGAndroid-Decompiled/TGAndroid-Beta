package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.PhotoViewer;
public final class oh implements Runnable {
    public final byte a;
    public final in5 b;

    public oh(in5 in5Var, byte b) {
        this.a = b;
        this.b = in5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        in5 in5Var = this.b;
        switch (b) {
            case 0:
                bm.F2(in5Var);
                return;
            case 1:
                bm.F2(in5Var);
                return;
            case 2:
                bm.F2(in5Var);
                return;
            case 3:
                float[] fArr = FragmentContextView.W0;
                bm.F2(in5Var);
                return;
            case 4:
            case 7:
                in5Var.f(true);
                return;
            case 5:
                in5Var.A();
                return;
            case 6:
                Drawable[] drawableArr = PhotoViewer.f9;
                bm.F2(in5Var);
                return;
            case 8:
                bm.F2(in5Var);
                return;
            case 9:
                bm.F2(in5Var);
                return;
            default:
                bm.F2(in5Var);
                return;
        }
    }
}
