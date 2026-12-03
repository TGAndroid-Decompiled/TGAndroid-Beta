package defpackage;

import android.view.ContextThemeWrapper;
import org.telegram.ui.PhotoViewer;
public final class n20 extends le1 {
    public final byte b;
    public final as7 c;

    public n20(as7 as7Var, ContextThemeWrapper contextThemeWrapper, byte b) {
        super(contextThemeWrapper);
        this.b = b;
        this.c = as7Var;
    }

    @Override
    public final void c(boolean z) {
        boolean z2;
        int i;
        byte b = this.b;
        as7 as7Var = this.c;
        switch (b) {
            case 0:
                g30 g30Var = (g30) as7Var;
                g30Var.updateColors();
                ui2 ui2Var = g30Var.D1;
                if (ui2Var != null) {
                    ui2Var.a(to.w());
                    return;
                }
                return;
            default:
                PhotoViewer photoViewer = (PhotoViewer) as7Var;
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
                mlc mlcVar = photoViewer.G2;
                if (mlcVar != null) {
                    if (!to.w() && !photoViewer.r) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    mlcVar.s0(z2);
                }
                ui2 ui2Var2 = photoViewer.x0;
                if (ui2Var2 != null) {
                    ui2Var2.a(to.w());
                    return;
                }
                return;
        }
    }
}
