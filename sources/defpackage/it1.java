package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.Components.FragmentContextView;
public final class it1 extends FragmentContextView {
    public final byte a1;
    public final zw1 b1;

    public it1(zw1 zw1Var, Context context, zw1 zw1Var2, f6c f6cVar, byte b) {
        super(context, zw1Var2, null, true, f6cVar);
        this.a1 = b;
        switch (b) {
            case 1:
                this.b1 = zw1Var;
                super(context, zw1Var2, null, false, f6cVar);
                return;
            default:
                this.b1 = zw1Var;
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        byte b = this.a1;
        boolean z = false;
        zw1 zw1Var = this.b1;
        switch (b) {
            case 0:
                f22 f22Var = zw1Var.e1;
                FrameLayout frameLayout = zw1Var.s2;
                if (i == 0) {
                    z = true;
                }
                f22Var.j(frameLayout, z, true);
                return;
            default:
                f22 f22Var2 = zw1Var.e1;
                FrameLayout frameLayout2 = zw1Var.q2;
                if (i == 0) {
                    z = true;
                }
                f22Var2.j(frameLayout2, z, true);
                return;
        }
    }
}
