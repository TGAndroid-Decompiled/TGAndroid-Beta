package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.Components.FragmentContextView;
public final class ns1 extends FragmentContextView {
    public final byte a1;
    public final yv1 b1;

    public ns1(yv1 yv1Var, Context context, yv1 yv1Var2, ule uleVar, byte b) {
        super(context, yv1Var2, null, true, uleVar);
        this.a1 = b;
        switch (b) {
            case 1:
                this.b1 = yv1Var;
                super(context, yv1Var2, null, false, uleVar);
                return;
            default:
                this.b1 = yv1Var;
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.a1;
        boolean z = false;
        yv1 yv1Var = this.b1;
        switch (b) {
            case 0:
                b12 b12Var = yv1Var.f1;
                FrameLayout frameLayout = yv1Var.t2;
                if (i == 0) {
                    z = true;
                }
                b12Var.j(frameLayout, z, true);
                return;
            default:
                b12 b12Var2 = yv1Var.f1;
                FrameLayout frameLayout2 = yv1Var.r2;
                if (i == 0) {
                    z = true;
                }
                b12Var2.j(frameLayout2, z, true);
                return;
        }
    }
}
