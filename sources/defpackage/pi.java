package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.PhotoViewer;
public final class pi implements Runnable {
    public final byte a;
    public final ss5 b;

    public pi(ss5 ss5Var, byte b) {
        this.a = b;
        this.b = ss5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ss5 ss5Var = this.b;
        switch (b) {
            case 0:
                cn.F2(ss5Var);
                return;
            case 1:
                cn.F2(ss5Var);
                return;
            case 2:
                cn.F2(ss5Var);
                return;
            case 3:
                float[] fArr = FragmentContextView.Z0;
                cn.F2(ss5Var);
                return;
            case 4:
            case 7:
                ss5Var.f(true);
                return;
            case 5:
                ss5Var.B();
                return;
            case 6:
                Drawable[] drawableArr = PhotoViewer.i9;
                cn.F2(ss5Var);
                return;
            case 8:
                cn.F2(ss5Var);
                return;
            case 9:
                cn.F2(ss5Var);
                return;
            default:
                cn.F2(ss5Var);
                return;
        }
    }
}
