package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.PhotoViewer;
public final class bh implements Runnable {
    public final byte a;
    public final ek5 b;

    public bh(ek5 ek5Var, byte b) {
        this.a = b;
        this.b = ek5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ek5 ek5Var = this.b;
        switch (b) {
            case 0:
                ol.C2(ek5Var);
                return;
            case 1:
                ol.C2(ek5Var);
                return;
            case 2:
                ol.C2(ek5Var);
                return;
            case 3:
                float[] fArr = FragmentContextView.W0;
                ol.C2(ek5Var);
                return;
            case 4:
            case 7:
                ek5Var.f(true);
                return;
            case 5:
                ek5Var.z();
                return;
            case 6:
                Drawable[] drawableArr = PhotoViewer.e9;
                ol.C2(ek5Var);
                return;
            case 8:
                ol.C2(ek5Var);
                return;
            case 9:
                ol.C2(ek5Var);
                return;
            default:
                ol.C2(ek5Var);
                return;
        }
    }
}
