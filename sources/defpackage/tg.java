package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.PhotoViewer;
public final class tg implements Runnable {
    public final byte a;
    public final jh5 b;

    public tg(jh5 jh5Var, byte b) {
        this.a = b;
        this.b = jh5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jh5 jh5Var = this.b;
        switch (b) {
            case 0:
                gl.C2(jh5Var);
                return;
            case 1:
                gl.C2(jh5Var);
                return;
            case 2:
                gl.C2(jh5Var);
                return;
            case 3:
                float[] fArr = FragmentContextView.W0;
                gl.C2(jh5Var);
                return;
            case 4:
            case 7:
                jh5Var.f(true);
                return;
            case 5:
                jh5Var.z();
                return;
            case 6:
                Drawable[] drawableArr = PhotoViewer.d9;
                gl.C2(jh5Var);
                return;
            case 8:
                gl.C2(jh5Var);
                return;
            case 9:
                gl.C2(jh5Var);
                return;
            default:
                gl.C2(jh5Var);
                return;
        }
    }
}
