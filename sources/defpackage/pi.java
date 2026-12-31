package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.PhotoViewer;
public final class pi implements Runnable {
    public final byte a;
    public final wj5 b;

    public pi(wj5 wj5Var, byte b) {
        this.a = b;
        this.b = wj5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wj5 wj5Var = this.b;
        switch (b) {
            case 0:
                pm.F2(wj5Var);
                return;
            case 1:
                pm.F2(wj5Var);
                return;
            case 2:
                pm.F2(wj5Var);
                return;
            case 3:
                float[] fArr = FragmentContextView.Z0;
                pm.F2(wj5Var);
                return;
            case 4:
            case 7:
                wj5Var.f(true);
                return;
            case 5:
                wj5Var.B();
                return;
            case 6:
                Drawable[] drawableArr = PhotoViewer.m9;
                pm.F2(wj5Var);
                return;
            case 8:
                pm.F2(wj5Var);
                return;
            case 9:
                pm.F2(wj5Var);
                return;
            default:
                pm.F2(wj5Var);
                return;
        }
    }
}
