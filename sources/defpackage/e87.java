package defpackage;

import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class e87 extends p87 {
    public final byte E = 1;
    public final Object F;

    public e87(vv0 vv0Var, vv0 vv0Var2, FrameLayout frameLayout, long j) {
        super(vv0Var2, frameLayout, j, true);
        this.F = vv0Var;
    }

    @Override
    public final void f(String str, boolean z, boolean z2) {
        byte b = this.E;
        Object obj = this.F;
        switch (b) {
            case 0:
                if (z2) {
                    vv0.Z((vv0) obj).setSearchFieldText("");
                    return;
                } else {
                    super.f(str, z, z2);
                    return;
                }
            default:
                n02 n02Var = (n02) obj;
                teb tebVar = n02Var.M1;
                if (this.e.isEmpty()) {
                    if (tebVar.getVisibility() != 4) {
                        tebVar.setVisibility(4);
                        return;
                    }
                    return;
                } else if (z2) {
                    n02Var.r1.L.setText("");
                    return;
                } else {
                    super.f(str, z, z2);
                    return;
                }
        }
    }

    public e87(n02 n02Var, e eVar, iy0 iy0Var, long j) {
        super(eVar, iy0Var, j, false);
        this.F = n02Var;
    }
}
