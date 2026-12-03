package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.PhotoViewer;
public final class ch implements Runnable {
    public final byte a;
    public final gk5 b;

    public ch(gk5 gk5Var, byte b) {
        this.a = b;
        this.b = gk5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gk5 gk5Var = this.b;
        switch (b) {
            case 0:
                pl.D2(gk5Var);
                return;
            case 1:
                pl.D2(gk5Var);
                return;
            case 2:
                pl.D2(gk5Var);
                return;
            case 3:
                float[] fArr = FragmentContextView.W0;
                pl.D2(gk5Var);
                return;
            case 4:
            case 7:
                gk5Var.f(true);
                return;
            case 5:
                gk5Var.z();
                return;
            case 6:
                Drawable[] drawableArr = PhotoViewer.e9;
                pl.D2(gk5Var);
                return;
            case 8:
                pl.D2(gk5Var);
                return;
            case 9:
                pl.D2(gk5Var);
                return;
            default:
                pl.D2(gk5Var);
                return;
        }
    }
}
