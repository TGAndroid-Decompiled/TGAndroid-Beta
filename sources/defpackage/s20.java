package defpackage;

import android.view.ContextThemeWrapper;
import org.telegram.ui.PhotoViewer;
public final class s20 extends qe1 {
    public final byte b;
    public final ut7 c;

    public s20(ut7 ut7Var, ContextThemeWrapper contextThemeWrapper, byte b) {
        super(contextThemeWrapper);
        this.b = b;
        this.c = ut7Var;
    }

    @Override
    public final void c(boolean z) {
        boolean z2;
        int i;
        byte b = this.b;
        ut7 ut7Var = this.c;
        switch (b) {
            case 0:
                l30 l30Var = (l30) ut7Var;
                l30Var.updateColors();
                yi2 yi2Var = l30Var.D1;
                if (yi2Var != null) {
                    yi2Var.a(yo.w());
                    return;
                }
                return;
            default:
                PhotoViewer photoViewer = (PhotoViewer) ut7Var;
                c8 c8Var = photoViewer.G0;
                if (c8Var != null) {
                    c8Var.g(z);
                    c8 c8Var2 = photoViewer.G0;
                    if (z) {
                        i = 259241196;
                    } else {
                        i = 268435455;
                    }
                    c8Var2.setSelectorColor(i);
                }
                inc incVar = photoViewer.G2;
                if (incVar != null) {
                    if (!yo.w() && !photoViewer.r) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    incVar.s0(z2);
                }
                yi2 yi2Var2 = photoViewer.x0;
                if (yi2Var2 != null) {
                    yi2Var2.a(yo.w());
                    return;
                }
                return;
        }
    }
}
