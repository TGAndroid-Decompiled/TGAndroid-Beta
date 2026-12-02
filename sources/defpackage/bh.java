package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.PhotoViewer;
public final class bh implements Runnable {
    public final byte a;
    public final fk5 b;

    public bh(fk5 fk5Var, byte b) {
        this.a = b;
        this.b = fk5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fk5 fk5Var = this.b;
        switch (b) {
            case 0:
                ol.C2(fk5Var);
                return;
            case 1:
                ol.C2(fk5Var);
                return;
            case 2:
                ol.C2(fk5Var);
                return;
            case 3:
                float[] fArr = FragmentContextView.W0;
                ol.C2(fk5Var);
                return;
            case 4:
            case 7:
                fk5Var.f(true);
                return;
            case 5:
                fk5Var.z();
                return;
            case 6:
                Drawable[] drawableArr = PhotoViewer.e9;
                ol.C2(fk5Var);
                return;
            case 8:
                ol.C2(fk5Var);
                return;
            case 9:
                ol.C2(fk5Var);
                return;
            default:
                ol.C2(fk5Var);
                return;
        }
    }
}
