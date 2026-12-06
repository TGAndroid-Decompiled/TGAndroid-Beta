package defpackage;

import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class i57 extends t57 {
    public final byte E = 1;
    public final Object F;

    public i57(uv0 uv0Var, uv0 uv0Var2, FrameLayout frameLayout, long j) {
        super(uv0Var2, frameLayout, j, true);
        this.F = uv0Var;
    }

    @Override
    public final void f(String str, boolean z, boolean z2) {
        byte b = this.E;
        Object obj = this.F;
        switch (b) {
            case 0:
                if (z2) {
                    uv0.Z((uv0) obj).setSearchFieldText("");
                    return;
                } else {
                    super.f(str, z, z2);
                    return;
                }
            default:
                t02 t02Var = (t02) obj;
                pab pabVar = t02Var.M1;
                if (this.e.isEmpty()) {
                    if (pabVar.getVisibility() != 4) {
                        pabVar.setVisibility(4);
                        return;
                    }
                    return;
                } else if (z2) {
                    t02Var.r1.L.setText("");
                    return;
                } else {
                    super.f(str, z, z2);
                    return;
                }
        }
    }

    public i57(t02 t02Var, e eVar, hy0 hy0Var, long j) {
        super(eVar, hy0Var, j, false);
        this.F = t02Var;
    }
}
