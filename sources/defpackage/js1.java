package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.Components.FragmentContextView;
public final class js1 extends FragmentContextView {
    public final byte X0;
    public final zv1 Y0;

    public js1(zv1 zv1Var, Context context, zv1 zv1Var2, k0c k0cVar, byte b) {
        super(context, zv1Var2, null, true, k0cVar);
        this.X0 = b;
        switch (b) {
            case 1:
                this.Y0 = zv1Var;
                super(context, zv1Var2, null, false, k0cVar);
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
                w02 w02Var = zv1Var.c1;
                FrameLayout frameLayout = zv1Var.q2;
                if (i == 0) {
                    z = true;
                }
                w02Var.j(frameLayout, z, true);
                return;
            default:
                w02 w02Var2 = zv1Var.c1;
                FrameLayout frameLayout2 = zv1Var.o2;
                if (i == 0) {
                    z = true;
                }
                w02Var2.j(frameLayout2, z, true);
                return;
        }
    }
}
