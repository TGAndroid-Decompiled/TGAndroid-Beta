package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.Components.FragmentContextView;
public final class il3 extends FragmentContextView {
    public final byte a1;
    public final an3 b1;

    public il3(an3 an3Var, Context context, an3 an3Var2, byte b) {
        super(context, an3Var2, true);
        this.a1 = b;
        switch (b) {
            case 1:
                this.b1 = an3Var;
                super(context, an3Var2, false);
                return;
            default:
                this.b1 = an3Var;
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.a1;
        boolean z = false;
        an3 an3Var = this.b1;
        switch (b) {
            case 0:
                dn3 dn3Var = an3Var.O1;
                FrameLayout frameLayout = an3Var.L1;
                if (i == 0) {
                    z = true;
                }
                dn3Var.j(frameLayout, z, true);
                return;
            default:
                dn3 dn3Var2 = an3Var.O1;
                FrameLayout frameLayout2 = an3Var.N1;
                if (i == 0) {
                    z = true;
                }
                dn3Var2.j(frameLayout2, z, true);
                return;
        }
    }
}
