package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.PhotoViewer;
public final class ug implements Runnable {
    public final byte a;
    public final ni5 b;

    public ug(ni5 ni5Var, byte b) {
        this.a = b;
        this.b = ni5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ni5 ni5Var = this.b;
        switch (b) {
            case 0:
                hl.C2(ni5Var);
                return;
            case 1:
                hl.C2(ni5Var);
                return;
            case 2:
                hl.C2(ni5Var);
                return;
            case 3:
                float[] fArr = FragmentContextView.W0;
                hl.C2(ni5Var);
                return;
            case 4:
            case 7:
                ni5Var.f(true);
                return;
            case 5:
                ni5Var.z();
                return;
            case 6:
                Drawable[] drawableArr = PhotoViewer.e9;
                hl.C2(ni5Var);
                return;
            case 8:
                hl.C2(ni5Var);
                return;
            case 9:
                hl.C2(ni5Var);
                return;
            default:
                hl.C2(ni5Var);
                return;
        }
    }
}
