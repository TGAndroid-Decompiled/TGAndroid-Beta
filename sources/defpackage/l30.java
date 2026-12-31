package defpackage;

import android.view.ContextThemeWrapper;
import org.telegram.ui.PhotoViewer;
public final class l30 extends me1 {
    public final byte b;
    public final ss7 c;

    public l30(ss7 ss7Var, ContextThemeWrapper contextThemeWrapper, byte b) {
        super(contextThemeWrapper);
        this.b = b;
        this.c = ss7Var;
    }

    @Override
    public final void c(boolean z) {
        boolean z2;
        int i;
        byte b = this.b;
        ss7 ss7Var = this.c;
        switch (b) {
            case 0:
                e40 e40Var = (e40) ss7Var;
                e40Var.updateColors();
                mh2 mh2Var = e40Var.G1;
                if (mh2Var != null) {
                    mh2Var.a(up.x());
                    return;
                }
                return;
            default:
                PhotoViewer photoViewer = (PhotoViewer) ss7Var;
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
                bof bofVar = photoViewer.J2;
                if (bofVar != null) {
                    if (!up.x() && !photoViewer.r) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    bofVar.s0(z2);
                }
                mh2 mh2Var2 = photoViewer.A0;
                if (mh2Var2 != null) {
                    mh2Var2.a(up.x());
                    return;
                }
                return;
        }
    }
}
