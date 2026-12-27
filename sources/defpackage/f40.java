package defpackage;

import android.view.ContextThemeWrapper;
import org.telegram.ui.PhotoViewer;
public final class f40 extends jg1 {
    public final byte b;
    public final a38 c;

    public f40(a38 a38Var, ContextThemeWrapper contextThemeWrapper, byte b) {
        super(contextThemeWrapper);
        this.b = b;
        this.c = a38Var;
    }

    @Override
    public final void c(boolean z) {
        boolean z2;
        int i;
        byte b = this.b;
        a38 a38Var = this.c;
        switch (b) {
            case 0:
                y40 y40Var = (y40) a38Var;
                y40Var.updateColors();
                ll2 ll2Var = y40Var.G1;
                if (ll2Var != null) {
                    ll2Var.a(fq.w());
                    return;
                }
                return;
            default:
                PhotoViewer photoViewer = (PhotoViewer) a38Var;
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
                rle rleVar = photoViewer.J2;
                if (rleVar != null) {
                    if (!fq.w() && !photoViewer.r) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    rleVar.s0(z2);
                }
                ll2 ll2Var2 = photoViewer.A0;
                if (ll2Var2 != null) {
                    ll2Var2.a(fq.w());
                    return;
                }
                return;
        }
    }
}
