package defpackage;

import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class s47 extends d57 {
    public final byte E = 1;
    public final Object F;

    public s47(pv0 pv0Var, pv0 pv0Var2, FrameLayout frameLayout, long j) {
        super(pv0Var2, frameLayout, j, true);
        this.F = pv0Var;
    }

    @Override
    public final void f(String str, boolean z, boolean z2) {
        byte b = this.E;
        Object obj = this.F;
        switch (b) {
            case 0:
                if (z2) {
                    pv0.Z((pv0) obj).setSearchFieldText("");
                    return;
                } else {
                    super.f(str, z, z2);
                    return;
                }
            default:
                p02 p02Var = (p02) obj;
                t8b t8bVar = p02Var.M1;
                if (this.e.isEmpty()) {
                    if (t8bVar.getVisibility() != 4) {
                        t8bVar.setVisibility(4);
                        return;
                    }
                    return;
                } else if (z2) {
                    p02Var.r1.L.setText("");
                    return;
                } else {
                    super.f(str, z, z2);
                    return;
                }
        }
    }

    public s47(p02 p02Var, e eVar, cy0 cy0Var, long j) {
        super(eVar, cy0Var, j, false);
        this.F = p02Var;
    }
}
