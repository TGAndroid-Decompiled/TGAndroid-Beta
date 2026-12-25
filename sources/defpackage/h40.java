package defpackage;

import android.view.ContextThemeWrapper;
import org.telegram.ui.PhotoViewer;
public final class h40 extends ng1 {
    public final byte b;
    public final r28 c;

    public h40(r28 r28Var, ContextThemeWrapper contextThemeWrapper, byte b) {
        super(contextThemeWrapper);
        this.b = b;
        this.c = r28Var;
    }

    @Override
    public final void c(boolean z) {
        boolean z2;
        int i;
        byte b = this.b;
        r28 r28Var = this.c;
        switch (b) {
            case 0:
                a50 a50Var = (a50) r28Var;
                a50Var.updateColors();
                sl2 sl2Var = a50Var.G1;
                if (sl2Var != null) {
                    sl2Var.a(hq.w());
                    return;
                }
                return;
            default:
                PhotoViewer photoViewer = (PhotoViewer) r28Var;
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
                a1d a1dVar = photoViewer.J2;
                if (a1dVar != null) {
                    if (!hq.w() && !photoViewer.r) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    a1dVar.s0(z2);
                }
                sl2 sl2Var2 = photoViewer.A0;
                if (sl2Var2 != null) {
                    sl2Var2.a(hq.w());
                    return;
                }
                return;
        }
    }
}
