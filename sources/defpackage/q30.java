package defpackage;

import android.view.ContextThemeWrapper;
import org.telegram.ui.PhotoViewer;
public final class q30 extends af1 {
    public final byte b;
    public final uv7 c;

    public q30(uv7 uv7Var, ContextThemeWrapper contextThemeWrapper, byte b) {
        super(contextThemeWrapper);
        this.b = b;
        this.c = uv7Var;
    }

    @Override
    public final void c(boolean z) {
        boolean z2;
        int i;
        byte b = this.b;
        uv7 uv7Var = this.c;
        switch (b) {
            case 0:
                j40 j40Var = (j40) uv7Var;
                j40Var.updateColors();
                yi2 yi2Var = j40Var.G1;
                if (yi2Var != null) {
                    yi2Var.a(sp.w());
                    return;
                }
                return;
            default:
                PhotoViewer photoViewer = (PhotoViewer) uv7Var;
                a8 a8Var = photoViewer.J0;
                if (a8Var != null) {
                    a8Var.g(z);
                    a8 a8Var2 = photoViewer.J0;
                    if (z) {
                        i = 259241196;
                    } else {
                        i = 268435455;
                    }
                    a8Var2.setSelectorColor(i);
                }
                ccf ccfVar = photoViewer.J2;
                if (ccfVar != null) {
                    if (!sp.w() && !photoViewer.r) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    ccfVar.s0(z2);
                }
                yi2 yi2Var2 = photoViewer.A0;
                if (yi2Var2 != null) {
                    yi2Var2.a(sp.w());
                    return;
                }
                return;
        }
    }
}
