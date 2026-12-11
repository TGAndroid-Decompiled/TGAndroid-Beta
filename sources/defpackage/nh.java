package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.PhotoViewer;
public final class nh implements Runnable {
    public final byte a;
    public final xl5 b;

    public nh(xl5 xl5Var, byte b) {
        this.a = b;
        this.b = xl5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xl5 xl5Var = this.b;
        switch (b) {
            case 0:
                am.E2(xl5Var);
                return;
            case 1:
                am.E2(xl5Var);
                return;
            case 2:
                am.E2(xl5Var);
                return;
            case 3:
                float[] fArr = FragmentContextView.W0;
                am.E2(xl5Var);
                return;
            case 4:
            case 7:
                xl5Var.f(true);
                return;
            case 5:
                xl5Var.z();
                return;
            case 6:
                Drawable[] drawableArr = PhotoViewer.f9;
                am.E2(xl5Var);
                return;
            case 8:
                am.E2(xl5Var);
                return;
            case 9:
                am.E2(xl5Var);
                return;
            default:
                am.E2(xl5Var);
                return;
        }
    }
}
