package defpackage;

import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.PhotoViewer;
public final class oh implements Runnable {
    public final byte a;
    public final vm5 b;

    public oh(vm5 vm5Var, byte b) {
        this.a = b;
        this.b = vm5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vm5 vm5Var = this.b;
        switch (b) {
            case 0:
                bm.E2(vm5Var);
                return;
            case 1:
                bm.E2(vm5Var);
                return;
            case 2:
                bm.E2(vm5Var);
                return;
            case 3:
                float[] fArr = FragmentContextView.W0;
                bm.E2(vm5Var);
                return;
            case 4:
            case 7:
                vm5Var.f(true);
                return;
            case 5:
                vm5Var.z();
                return;
            case 6:
                Drawable[] drawableArr = PhotoViewer.f9;
                bm.E2(vm5Var);
                return;
            case 8:
                bm.E2(vm5Var);
                return;
            case 9:
                bm.E2(vm5Var);
                return;
            default:
                bm.E2(vm5Var);
                return;
        }
    }
}
