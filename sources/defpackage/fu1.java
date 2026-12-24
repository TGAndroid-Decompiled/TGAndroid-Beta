package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.Components.FragmentContextView;
public final class fu1 extends FragmentContextView {
    public final byte a1;
    public final yx1 b1;

    public fu1(yx1 yx1Var, Context context, yx1 yx1Var2, h8c h8cVar, byte b) {
        super(context, yx1Var2, null, true, h8cVar);
        this.a1 = b;
        switch (b) {
            case 1:
                this.b1 = yx1Var;
                super(context, yx1Var2, null, false, h8cVar);
                return;
            default:
                this.b1 = yx1Var;
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.a1;
        boolean z = false;
        yx1 yx1Var = this.b1;
        switch (b) {
            case 0:
                c32 c32Var = yx1Var.f1;
                FrameLayout frameLayout = yx1Var.t2;
                if (i == 0) {
                    z = true;
                }
                c32Var.j(frameLayout, z, true);
                return;
            default:
                c32 c32Var2 = yx1Var.f1;
                FrameLayout frameLayout2 = yx1Var.r2;
                if (i == 0) {
                    z = true;
                }
                c32Var2.j(frameLayout2, z, true);
                return;
        }
    }
}
