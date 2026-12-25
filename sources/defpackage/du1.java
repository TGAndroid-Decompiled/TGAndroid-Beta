package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.Components.FragmentContextView;
public final class du1 extends FragmentContextView {
    public final byte a1;
    public final wx1 b1;

    public du1(wx1 wx1Var, Context context, wx1 wx1Var2, z6c z6cVar, byte b) {
        super(context, wx1Var2, null, true, z6cVar);
        this.a1 = b;
        switch (b) {
            case 1:
                this.b1 = wx1Var;
                super(context, wx1Var2, null, false, z6cVar);
                return;
            default:
                this.b1 = wx1Var;
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.a1;
        boolean z = false;
        wx1 wx1Var = this.b1;
        switch (b) {
            case 0:
                a32 a32Var = wx1Var.f1;
                FrameLayout frameLayout = wx1Var.t2;
                if (i == 0) {
                    z = true;
                }
                a32Var.j(frameLayout, z, true);
                return;
            default:
                a32 a32Var2 = wx1Var.f1;
                FrameLayout frameLayout2 = wx1Var.r2;
                if (i == 0) {
                    z = true;
                }
                a32Var2.j(frameLayout2, z, true);
                return;
        }
    }
}
