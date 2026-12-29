package defpackage;

import android.view.ContextThemeWrapper;
import org.telegram.ui.PhotoViewer;
public final class q30 extends bf1 {
    public final byte b;
    public final ax7 c;

    public q30(ax7 ax7Var, ContextThemeWrapper contextThemeWrapper, byte b) {
        super(contextThemeWrapper);
        this.b = b;
        this.c = ax7Var;
    }

    @Override
    public final void c(boolean z) {
        boolean z2;
        int i;
        byte b = this.b;
        ax7 ax7Var = this.c;
        switch (b) {
            case 0:
                j40 j40Var = (j40) ax7Var;
                j40Var.updateColors();
                zi2 zi2Var = j40Var.G1;
                if (zi2Var != null) {
                    zi2Var.a(sp.w());
                    return;
                }
                return;
            default:
                PhotoViewer photoViewer = (PhotoViewer) ax7Var;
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
                yff yffVar = photoViewer.J2;
                if (yffVar != null) {
                    if (!sp.w() && !photoViewer.r) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    yffVar.s0(z2);
                }
                zi2 zi2Var2 = photoViewer.A0;
                if (zi2Var2 != null) {
                    zi2Var2.a(sp.w());
                    return;
                }
                return;
        }
    }
}
