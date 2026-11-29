package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.Components.FragmentContextView;
public final class hs1 extends FragmentContextView {
    public final byte X0;
    public final zv1 Y0;

    public hs1(zv1 zv1Var, Context context, zv1 zv1Var2, wqb wqbVar, byte b) {
        super(context, zv1Var2, null, true, wqbVar);
        this.X0 = b;
        switch (b) {
            case 1:
                this.Y0 = zv1Var;
                super(context, zv1Var2, null, false, wqbVar);
                return;
            default:
                this.Y0 = zv1Var;
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.X0;
        boolean z = false;
        zv1 zv1Var = this.Y0;
        switch (b) {
            case 0:
                v02 v02Var = zv1Var.b1;
                FrameLayout frameLayout = zv1Var.p2;
                if (i == 0) {
                    z = true;
                }
                v02Var.j(frameLayout, z, true);
                return;
            default:
                v02 v02Var2 = zv1Var.b1;
                FrameLayout frameLayout2 = zv1Var.n2;
                if (i == 0) {
                    z = true;
                }
                v02Var2.j(frameLayout2, z, true);
                return;
        }
    }
}
