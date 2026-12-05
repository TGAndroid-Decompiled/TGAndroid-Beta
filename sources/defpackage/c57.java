package defpackage;

import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class c57 extends n57 {
    public final byte E = 1;
    public final Object F;

    public c57(pv0 pv0Var, pv0 pv0Var2, FrameLayout frameLayout, long j) {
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
                o02 o02Var = (o02) obj;
                gab gabVar = o02Var.M1;
                if (this.e.isEmpty()) {
                    if (gabVar.getVisibility() != 4) {
                        gabVar.setVisibility(4);
                        return;
                    }
                    return;
                } else if (z2) {
                    o02Var.r1.L.setText("");
                    return;
                } else {
                    super.f(str, z, z2);
                    return;
                }
        }
    }

    public c57(o02 o02Var, e eVar, cy0 cy0Var, long j) {
        super(eVar, cy0Var, j, false);
        this.F = o02Var;
    }
}
