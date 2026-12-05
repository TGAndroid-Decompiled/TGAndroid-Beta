package defpackage;

import android.view.ContextThemeWrapper;
import org.telegram.ui.PhotoViewer;
public final class n20 extends le1 {
    public final byte b;
    public final nt7 c;

    public n20(nt7 nt7Var, ContextThemeWrapper contextThemeWrapper, byte b) {
        super(contextThemeWrapper);
        this.b = b;
        this.c = nt7Var;
    }

    @Override
    public final void c(boolean z) {
        boolean z2;
        int i;
        byte b = this.b;
        nt7 nt7Var = this.c;
        switch (b) {
            case 0:
                g30 g30Var = (g30) nt7Var;
                g30Var.updateColors();
                ti2 ti2Var = g30Var.D1;
                if (ti2Var != null) {
                    ti2Var.a(to.w());
                    return;
                }
                return;
            default:
                PhotoViewer photoViewer = (PhotoViewer) nt7Var;
                b8 b8Var = photoViewer.G0;
                if (b8Var != null) {
                    b8Var.f(z);
                    b8 b8Var2 = photoViewer.G0;
                    if (z) {
                        i = 259241196;
                    } else {
                        i = 268435455;
                    }
                    b8Var2.setSelectorColor(i);
                }
                bnc bncVar = photoViewer.G2;
                if (bncVar != null) {
                    if (!to.w() && !photoViewer.r) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    bncVar.s0(z2);
                }
                ti2 ti2Var2 = photoViewer.x0;
                if (ti2Var2 != null) {
                    ti2Var2.a(to.w());
                    return;
                }
                return;
        }
    }
}
