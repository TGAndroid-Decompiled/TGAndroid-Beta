package defpackage;

import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class ee7 extends qe7 {
    public final byte E = 0;
    public final Object F;

    public ee7(mx0 mx0Var, mx0 mx0Var2, FrameLayout frameLayout, long j) {
        super(mx0Var2, frameLayout, j, true);
        this.F = mx0Var;
    }

    @Override
    public final void f(String str, boolean z, boolean z2) {
        byte b = this.E;
        Object obj = this.F;
        switch (b) {
            case 0:
                if (z2) {
                    mx0.g0((mx0) obj).setSearchFieldText("");
                    return;
                } else {
                    super.f(str, z, z2);
                    return;
                }
            default:
                t22 t22Var = (t22) obj;
                omb ombVar = t22Var.P1;
                if (this.e.isEmpty()) {
                    if (ombVar.getVisibility() != 4) {
                        ombVar.setVisibility(4);
                        return;
                    }
                    return;
                } else if (z2) {
                    t22Var.u1.O.setText("");
                    return;
                } else {
                    super.f(str, z, z2);
                    return;
                }
        }
    }

    public ee7(t22 t22Var, e eVar, zz0 zz0Var, long j) {
        super(eVar, zz0Var, j, false);
        this.F = t22Var;
    }
}
