package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.Components.FragmentContextView;
public final class ls1 extends FragmentContextView {
    public final byte a1;
    public final yv1 b1;

    public ls1(yv1 yv1Var, Context context, yv1 yv1Var2, wie wieVar, byte b) {
        super(context, yv1Var2, null, true, wieVar);
        this.a1 = b;
        switch (b) {
            case 1:
                this.b1 = yv1Var;
                super(context, yv1Var2, null, false, wieVar);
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
                a12 a12Var = yv1Var.f1;
                FrameLayout frameLayout = yv1Var.t2;
                if (i == 0) {
                    z = true;
                }
                a12Var.j(frameLayout, z, true);
                return;
            default:
                a12 a12Var2 = yv1Var.f1;
                FrameLayout frameLayout2 = yv1Var.r2;
                if (i == 0) {
                    z = true;
                }
                a12Var2.j(frameLayout2, z, true);
                return;
        }
    }
}
