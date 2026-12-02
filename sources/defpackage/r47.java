package defpackage;

import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class r47 extends c57 {
    public final byte E = 1;
    public final Object F;

    public r47(ov0 ov0Var, ov0 ov0Var2, FrameLayout frameLayout, long j) {
        super(ov0Var2, frameLayout, j, true);
        this.F = ov0Var;
    }

    @Override
    public final void f(String str, boolean z, boolean z2) {
        byte b = this.E;
        Object obj = this.F;
        switch (b) {
            case 0:
                if (z2) {
                    ov0.Z((ov0) obj).setSearchFieldText("");
                    return;
                } else {
                    super.f(str, z, z2);
                    return;
                }
            default:
                o02 o02Var = (o02) obj;
                t8b t8bVar = o02Var.M1;
                if (this.e.isEmpty()) {
                    if (t8bVar.getVisibility() != 4) {
                        t8bVar.setVisibility(4);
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

    public r47(o02 o02Var, e eVar, by0 by0Var, long j) {
        super(eVar, by0Var, j, false);
        this.F = o02Var;
    }
}
