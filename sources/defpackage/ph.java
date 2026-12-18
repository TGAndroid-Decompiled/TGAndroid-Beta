package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.PhotoViewer;
public final class ph implements Runnable {
    public final byte a;
    public final pr5 b;

    public ph(pr5 pr5Var, byte b) {
        this.a = b;
        this.b = pr5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pr5 pr5Var = this.b;
        switch (b) {
            case 0:
                cm.E2(pr5Var);
                return;
            case 1:
                cm.E2(pr5Var);
                return;
            case 2:
                cm.E2(pr5Var);
                return;
            case 3:
                float[] fArr = FragmentContextView.Z0;
                cm.E2(pr5Var);
                return;
            case 4:
            case 7:
                pr5Var.f(true);
                return;
            case 5:
                pr5Var.A();
                return;
            case 6:
                Drawable[] drawableArr = PhotoViewer.i9;
                cm.E2(pr5Var);
                return;
            case 8:
                cm.E2(pr5Var);
                return;
            case 9:
                cm.E2(pr5Var);
                return;
            default:
                cm.E2(pr5Var);
                return;
        }
    }
}
