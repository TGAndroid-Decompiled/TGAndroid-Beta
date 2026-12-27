package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.PhotoViewer;
public final class oi implements Runnable {
    public final byte a;
    public final ns5 b;

    public oi(ns5 ns5Var, byte b) {
        this.a = b;
        this.b = ns5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ns5 ns5Var = this.b;
        switch (b) {
            case 0:
                an.F2(ns5Var);
                return;
            case 1:
                an.F2(ns5Var);
                return;
            case 2:
                an.F2(ns5Var);
                return;
            case 3:
                float[] fArr = FragmentContextView.Z0;
                an.F2(ns5Var);
                return;
            case 4:
            case 7:
                ns5Var.f(true);
                return;
            case 5:
                ns5Var.B();
                return;
            case 6:
                Drawable[] drawableArr = PhotoViewer.i9;
                an.F2(ns5Var);
                return;
            case 8:
                an.F2(ns5Var);
                return;
            case 9:
                an.F2(ns5Var);
                return;
            default:
                an.F2(ns5Var);
                return;
        }
    }
}
