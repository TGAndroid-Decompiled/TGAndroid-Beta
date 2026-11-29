package defpackage;

import android.view.ContextThemeWrapper;
import org.telegram.ui.PhotoViewer;
public final class o20 extends le1 {
    public final byte b;
    public final kp7 c;

    public o20(kp7 kp7Var, ContextThemeWrapper contextThemeWrapper, byte b) {
        super(contextThemeWrapper);
        this.b = b;
        this.c = kp7Var;
    }

    @Override
    public final void c(boolean z) {
        boolean z2;
        int i;
        byte b = this.b;
        kp7 kp7Var = this.c;
        switch (b) {
            case 0:
                i30 i30Var = (i30) kp7Var;
                i30Var.updateColors();
                li2 li2Var = i30Var.H1;
                if (li2Var != null) {
                    li2Var.a(gp.w());
                    return;
                }
                return;
            default:
                PhotoViewer photoViewer = (PhotoViewer) kp7Var;
                a8 a8Var = photoViewer.G0;
                if (a8Var != null) {
                    a8Var.f(z);
                    a8 a8Var2 = photoViewer.G0;
                    if (z) {
                        i = 259241196;
                    } else {
                        i = 268435455;
                    }
                    a8Var2.setSelectorColor(i);
                }
                mic micVar = photoViewer.G2;
                if (micVar != null) {
                    if (!gp.w() && !photoViewer.r) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    micVar.s0(z2);
                }
                li2 li2Var2 = photoViewer.x0;
                if (li2Var2 != null) {
                    li2Var2.a(gp.w());
                    return;
                }
                return;
        }
    }
}
