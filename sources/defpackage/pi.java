package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.PhotoViewer;
public final class pi implements Runnable {
    public final byte a;
    public final ws5 b;

    public pi(ws5 ws5Var, byte b) {
        this.a = b;
        this.b = ws5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ws5 ws5Var = this.b;
        switch (b) {
            case 0:
                cn.F2(ws5Var);
                return;
            case 1:
                cn.F2(ws5Var);
                return;
            case 2:
                cn.F2(ws5Var);
                return;
            case 3:
                float[] fArr = FragmentContextView.Z0;
                cn.F2(ws5Var);
                return;
            case 4:
            case 7:
                ws5Var.f(true);
                return;
            case 5:
                ws5Var.B();
                return;
            case 6:
                Drawable[] drawableArr = PhotoViewer.i9;
                cn.F2(ws5Var);
                return;
            case 8:
                cn.F2(ws5Var);
                return;
            case 9:
                cn.F2(ws5Var);
                return;
            default:
                cn.F2(ws5Var);
                return;
        }
    }
}
