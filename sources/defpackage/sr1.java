package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.Components.FragmentContextView;
public final class sr1 extends FragmentContextView {
    public final byte a1;
    public final wu1 b1;

    public sr1(wu1 wu1Var, Context context, wu1 wu1Var2, wue wueVar, byte b) {
        super(context, wu1Var2, null, true, wueVar);
        this.a1 = b;
        switch (b) {
            case 1:
                this.b1 = wu1Var;
                super(context, wu1Var2, null, false, wueVar);
                return;
            default:
                this.b1 = wu1Var;
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.a1;
        boolean z = false;
        wu1 wu1Var = this.b1;
        switch (b) {
            case 0:
                xz1 xz1Var = wu1Var.f1;
                FrameLayout frameLayout = wu1Var.t2;
                if (i == 0) {
                    z = true;
                }
                xz1Var.j(frameLayout, z, true);
                return;
            default:
                xz1 xz1Var2 = wu1Var.f1;
                FrameLayout frameLayout2 = wu1Var.r2;
                if (i == 0) {
                    z = true;
                }
                xz1Var2.j(frameLayout2, z, true);
                return;
        }
    }
}
