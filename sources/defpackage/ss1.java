package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.Components.FragmentContextView;
public final class ss1 extends FragmentContextView {
    public final byte X0;
    public final kw1 Y0;

    public ss1(kw1 kw1Var, Context context, kw1 kw1Var2, iwb iwbVar, byte b) {
        super(context, kw1Var2, null, true, iwbVar);
        this.X0 = b;
        switch (b) {
            case 1:
                this.Y0 = kw1Var;
                super(context, kw1Var2, null, false, iwbVar);
                return;
            default:
                this.Y0 = kw1Var;
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.X0;
        boolean z = false;
        kw1 kw1Var = this.Y0;
        switch (b) {
            case 0:
                g12 g12Var = kw1Var.b1;
                FrameLayout frameLayout = kw1Var.p2;
                if (i == 0) {
                    z = true;
                }
                g12Var.j(frameLayout, z, true);
                return;
            default:
                g12 g12Var2 = kw1Var.b1;
                FrameLayout frameLayout2 = kw1Var.n2;
                if (i == 0) {
                    z = true;
                }
                g12Var2.j(frameLayout2, z, true);
                return;
        }
    }
}
