package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.PhotoViewer;
public final class tg implements Runnable {
    public final byte a;
    public final kj5 b;

    public tg(kj5 kj5Var, byte b) {
        this.a = b;
        this.b = kj5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kj5 kj5Var = this.b;
        switch (b) {
            case 0:
                gl.C2(kj5Var);
                return;
            case 1:
                gl.C2(kj5Var);
                return;
            case 2:
                gl.C2(kj5Var);
                return;
            case 3:
                float[] fArr = FragmentContextView.W0;
                gl.C2(kj5Var);
                return;
            case 4:
            case 7:
                kj5Var.f(true);
                return;
            case 5:
                kj5Var.z();
                return;
            case 6:
                Drawable[] drawableArr = PhotoViewer.e9;
                gl.C2(kj5Var);
                return;
            case 8:
                gl.C2(kj5Var);
                return;
            case 9:
                gl.C2(kj5Var);
                return;
            default:
                gl.C2(kj5Var);
                return;
        }
    }
}
