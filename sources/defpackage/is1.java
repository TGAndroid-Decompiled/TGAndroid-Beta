package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.Components.FragmentContextView;
public final class is1 extends FragmentContextView {
    public final byte X0;
    public final cw1 Y0;

    public is1(cw1 cw1Var, Context context, cw1 cw1Var2, stb stbVar, byte b) {
        super(context, cw1Var2, null, true, stbVar);
        this.X0 = b;
        switch (b) {
            case 1:
                this.Y0 = cw1Var;
                super(context, cw1Var2, null, false, stbVar);
                return;
            default:
                this.Y0 = cw1Var;
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.X0;
        boolean z = false;
        cw1 cw1Var = this.Y0;
        switch (b) {
            case 0:
                y02 y02Var = cw1Var.b1;
                FrameLayout frameLayout = cw1Var.p2;
                if (i == 0) {
                    z = true;
                }
                y02Var.j(frameLayout, z, true);
                return;
            default:
                y02 y02Var2 = cw1Var.b1;
                FrameLayout frameLayout2 = cw1Var.n2;
                if (i == 0) {
                    z = true;
                }
                y02Var2.j(frameLayout2, z, true);
                return;
        }
    }
}
