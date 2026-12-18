package defpackage;

import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class rc7 extends cd7 {
    public final byte E = 0;
    public final Object F;

    public rc7(nw0 nw0Var, nw0 nw0Var2, FrameLayout frameLayout, long j) {
        super(nw0Var2, frameLayout, j, true);
        this.F = nw0Var;
    }

    @Override
    public final void f(String str, boolean z, boolean z2) {
        byte b = this.E;
        Object obj = this.F;
        switch (b) {
            case 0:
                if (z2) {
                    nw0.g0((nw0) obj).setSearchFieldText("");
                    return;
                } else {
                    super.f(str, z, z2);
                    return;
                }
            default:
                w12 w12Var = (w12) obj;
                rkb rkbVar = w12Var.P1;
                if (this.e.isEmpty()) {
                    if (rkbVar.getVisibility() != 4) {
                        rkbVar.setVisibility(4);
                        return;
                    }
                    return;
                } else if (z2) {
                    w12Var.u1.O.setText("");
                    return;
                } else {
                    super.f(str, z, z2);
                    return;
                }
        }
    }

    public rc7(w12 w12Var, e eVar, az0 az0Var, long j) {
        super(eVar, az0Var, j, false);
        this.F = w12Var;
    }
}
