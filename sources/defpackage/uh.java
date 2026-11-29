package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.PhotoViewer;
public final class uh implements Runnable {
    public final byte a;
    public final ei5 b;

    public uh(ei5 ei5Var, byte b) {
        this.a = b;
        this.b = ei5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ei5 ei5Var = this.b;
        switch (b) {
            case 0:
                hm.B2(ei5Var);
                return;
            case 1:
                hm.B2(ei5Var);
                return;
            case 2:
                hm.B2(ei5Var);
                return;
            case 3:
                float[] fArr = FragmentContextView.W0;
                hm.B2(ei5Var);
                return;
            case 4:
            case 7:
                ei5Var.f(true);
                return;
            case 5:
                ei5Var.z();
                return;
            case 6:
                Drawable[] drawableArr = PhotoViewer.e9;
                hm.B2(ei5Var);
                return;
            case 8:
                hm.B2(ei5Var);
                return;
            case 9:
                hm.B2(ei5Var);
                return;
            default:
                hm.B2(ei5Var);
                return;
        }
    }
}
