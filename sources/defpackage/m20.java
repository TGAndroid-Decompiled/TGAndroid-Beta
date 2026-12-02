package defpackage;

import android.view.ContextThemeWrapper;
import org.telegram.ui.PhotoViewer;
public final class m20 extends ke1 {
    public final byte b;
    public final as7 c;

    public m20(as7 as7Var, ContextThemeWrapper contextThemeWrapper, byte b) {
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
                f30 f30Var = (f30) as7Var;
                f30Var.updateColors();
                ti2 ti2Var = f30Var.D1;
                if (ti2Var != null) {
                    ti2Var.a(so.w());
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
                    if (!so.w() && !photoViewer.r) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    mlcVar.s0(z2);
                }
                ti2 ti2Var2 = photoViewer.x0;
                if (ti2Var2 != null) {
                    ti2Var2.a(so.w());
                    return;
                }
                return;
        }
    }
}
