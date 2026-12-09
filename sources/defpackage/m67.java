package defpackage;

import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class m67 extends x67 {
    public final byte E = 1;
    public final Object F;

    public m67(zv0 zv0Var, zv0 zv0Var2, FrameLayout frameLayout, long j) {
        super(zv0Var2, frameLayout, j, true);
        this.F = zv0Var;
    }

    @Override
    public final void f(String str, boolean z, boolean z2) {
        byte b = this.E;
        Object obj = this.F;
        switch (b) {
            case 0:
                if (z2) {
                    zv0.Z((zv0) obj).setSearchFieldText("");
                    return;
                } else {
                    super.f(str, z, z2);
                    return;
                }
            default:
                x02 x02Var = (x02) obj;
                kbb kbbVar = x02Var.M1;
                if (this.e.isEmpty()) {
                    if (kbbVar.getVisibility() != 4) {
                        kbbVar.setVisibility(4);
                        return;
                    }
                    return;
                } else if (z2) {
                    x02Var.r1.L.setText("");
                    return;
                } else {
                    super.f(str, z, z2);
                    return;
                }
        }
    }

    public m67(x02 x02Var, e eVar, my0 my0Var, long j) {
        super(eVar, my0Var, j, false);
        this.F = x02Var;
    }
}
