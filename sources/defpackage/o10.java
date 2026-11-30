package defpackage;

import android.view.ContextThemeWrapper;
import org.telegram.ui.PhotoViewer;
public final class o10 extends md1 {
    public final byte b;
    public final hq7 c;

    public o10(hq7 hq7Var, ContextThemeWrapper contextThemeWrapper, byte b) {
        super(contextThemeWrapper);
        this.b = b;
        this.c = hq7Var;
    }

    @Override
    public final void c(boolean z) {
        boolean z2;
        int i;
        byte b = this.b;
        hq7 hq7Var = this.c;
        switch (b) {
            case 0:
                i20 i20Var = (i20) hq7Var;
                i20Var.updateColors();
                nh2 nh2Var = i20Var.H1;
                if (nh2Var != null) {
                    nh2Var.a(go.w());
                    return;
                }
                return;
            default:
                PhotoViewer photoViewer = (PhotoViewer) hq7Var;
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
                jjc jjcVar = photoViewer.G2;
                if (jjcVar != null) {
                    if (!go.w() && !photoViewer.r) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    jjcVar.s0(z2);
                }
                nh2 nh2Var2 = photoViewer.x0;
                if (nh2Var2 != null) {
                    nh2Var2.a(go.w());
                    return;
                }
                return;
        }
    }
}
