package defpackage;

import android.view.ContextThemeWrapper;
import org.telegram.ui.PhotoViewer;
public final class g30 extends pf1 {
    public final byte b;
    public final r18 c;

    public g30(r18 r18Var, ContextThemeWrapper contextThemeWrapper, byte b) {
        super(contextThemeWrapper);
        this.b = b;
        this.c = r18Var;
    }

    @Override
    public final void c(boolean z) {
        boolean z2;
        int i;
        byte b = this.b;
        r18 r18Var = this.c;
        switch (b) {
            case 0:
                z30 z30Var = (z30) r18Var;
                z30Var.updateColors();
                rk2 rk2Var = z30Var.G1;
                if (rk2Var != null) {
                    rk2Var.a(hp.w());
                    return;
                }
                return;
            default:
                PhotoViewer photoViewer = (PhotoViewer) r18Var;
                c8 c8Var = photoViewer.J0;
                if (c8Var != null) {
                    c8Var.g(z);
                    c8 c8Var2 = photoViewer.J0;
                    if (z) {
                        i = 259241196;
                    } else {
                        i = 268435455;
                    }
                    c8Var2.setSelectorColor(i);
                }
                b0d b0dVar = photoViewer.J2;
                if (b0dVar != null) {
                    if (!hp.w() && !photoViewer.r) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    b0dVar.s0(z2);
                }
                rk2 rk2Var2 = photoViewer.A0;
                if (rk2Var2 != null) {
                    rk2Var2.a(hp.w());
                    return;
                }
                return;
        }
    }
}
