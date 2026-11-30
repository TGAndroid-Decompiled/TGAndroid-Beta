package defpackage;

import android.view.ContextThemeWrapper;
import org.telegram.ui.PhotoViewer;
public final class o10 extends md1 {
    public final byte b;
    public final ap7 c;

    public o10(ap7 ap7Var, ContextThemeWrapper contextThemeWrapper, byte b) {
        super(contextThemeWrapper);
        this.b = b;
        this.c = ap7Var;
    }

    @Override
    public final void c(boolean z) {
        boolean z2;
        int i;
        byte b = this.b;
        ap7 ap7Var = this.c;
        switch (b) {
            case 0:
                i20 i20Var = (i20) ap7Var;
                i20Var.updateColors();
                mh2 mh2Var = i20Var.H1;
                if (mh2Var != null) {
                    mh2Var.a(fo.w());
                    return;
                }
                return;
            default:
                PhotoViewer photoViewer = (PhotoViewer) ap7Var;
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
                bic bicVar = photoViewer.G2;
                if (bicVar != null) {
                    if (!fo.w() && !photoViewer.r) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    bicVar.s0(z2);
                }
                mh2 mh2Var2 = photoViewer.x0;
                if (mh2Var2 != null) {
                    mh2Var2.a(fo.w());
                    return;
                }
                return;
        }
    }
}
