package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.PhotoViewer;
public final class ih implements Runnable {
    public final byte a;
    public final uk5 b;

    public ih(uk5 uk5Var, byte b) {
        this.a = b;
        this.b = uk5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uk5 uk5Var = this.b;
        switch (b) {
            case 0:
                ul.D2(uk5Var);
                return;
            case 1:
                ul.D2(uk5Var);
                return;
            case 2:
                ul.D2(uk5Var);
                return;
            case 3:
                float[] fArr = FragmentContextView.W0;
                ul.D2(uk5Var);
                return;
            case 4:
            case 7:
                uk5Var.f(true);
                return;
            case 5:
                uk5Var.z();
                return;
            case 6:
                Drawable[] drawableArr = PhotoViewer.e9;
                ul.D2(uk5Var);
                return;
            case 8:
                ul.D2(uk5Var);
                return;
            case 9:
                ul.D2(uk5Var);
                return;
            default:
                ul.D2(uk5Var);
                return;
        }
    }
}
