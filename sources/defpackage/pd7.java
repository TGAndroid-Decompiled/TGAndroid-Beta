package defpackage;

import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class pd7 extends be7 {
    public final byte E = 0;
    public final Object F;

    public pd7(lx0 lx0Var, lx0 lx0Var2, FrameLayout frameLayout, long j) {
        super(lx0Var2, frameLayout, j, true);
        this.F = lx0Var;
    }

    @Override
    public final void f(String str, boolean z, boolean z2) {
        byte b = this.E;
        Object obj = this.F;
        switch (b) {
            case 0:
                if (z2) {
                    lx0.g0((lx0) obj).setSearchFieldText("");
                    return;
                } else {
                    super.f(str, z, z2);
                    return;
                }
            default:
                r22 r22Var = (r22) obj;
                plb plbVar = r22Var.P1;
                if (this.e.isEmpty()) {
                    if (plbVar.getVisibility() != 4) {
                        plbVar.setVisibility(4);
                        return;
                    }
                    return;
                } else if (z2) {
                    r22Var.u1.O.setText("");
                    return;
                } else {
                    super.f(str, z, z2);
                    return;
                }
        }
    }

    public pd7(r22 r22Var, e eVar, yz0 yz0Var, long j) {
        super(eVar, yz0Var, j, false);
        this.F = r22Var;
    }
}
