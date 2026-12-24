package defpackage;

import android.view.ContextThemeWrapper;
import org.telegram.ui.PhotoViewer;
public final class h40 extends pg1 {
    public final byte b;
    public final f38 c;

    public h40(f38 f38Var, ContextThemeWrapper contextThemeWrapper, byte b) {
        super(contextThemeWrapper);
        this.b = b;
        this.c = f38Var;
    }

    @Override
    public final void c(boolean z) {
        boolean z2;
        int i;
        byte b = this.b;
        f38 f38Var = this.c;
        switch (b) {
            case 0:
                a50 a50Var = (a50) f38Var;
                a50Var.updateColors();
                ul2 ul2Var = a50Var.G1;
                if (ul2Var != null) {
                    ul2Var.a(hq.w());
                    return;
                }
                return;
            default:
                PhotoViewer photoViewer = (PhotoViewer) f38Var;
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
                m2d m2dVar = photoViewer.J2;
                if (m2dVar != null) {
                    if (!hq.w() && !photoViewer.r) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    m2dVar.s0(z2);
                }
                ul2 ul2Var2 = photoViewer.A0;
                if (ul2Var2 != null) {
                    ul2Var2.a(hq.w());
                    return;
                }
                return;
        }
    }
}
