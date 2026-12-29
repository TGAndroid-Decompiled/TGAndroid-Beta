package defpackage;

import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class g87 extends q87 {
    public final byte E = 0;
    public final Object F;

    public g87(hw0 hw0Var, hw0 hw0Var2, FrameLayout frameLayout, long j) {
        super(hw0Var2, frameLayout, j, true);
        this.F = hw0Var;
    }

    @Override
    public final void f(String str, boolean z, boolean z2) {
        byte b = this.E;
        Object obj = this.F;
        switch (b) {
            case 0:
                if (z2) {
                    hw0.h0((hw0) obj).setSearchFieldText("");
                    return;
                } else {
                    super.f(str, z, z2);
                    return;
                }
            default:
                s02 s02Var = (s02) obj;
                scb scbVar = s02Var.P1;
                if (this.e.isEmpty()) {
                    if (scbVar.getVisibility() != 4) {
                        scbVar.setVisibility(4);
                        return;
                    }
                    return;
                } else if (z2) {
                    s02Var.u1.O.setText("");
                    return;
                } else {
                    super.f(str, z, z2);
                    return;
                }
        }
    }

    public g87(s02 s02Var, e eVar, uy0 uy0Var, long j) {
        super(eVar, uy0Var, j, false);
        this.F = s02Var;
    }
}
