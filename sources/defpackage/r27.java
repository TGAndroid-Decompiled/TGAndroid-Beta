package defpackage;

import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class r27 extends c37 {
    public final byte E = 1;
    public final Object F;

    public r27(qv0 qv0Var, qv0 qv0Var2, FrameLayout frameLayout, long j) {
        super(qv0Var2, frameLayout, j, true);
        this.F = qv0Var;
    }

    @Override
    public final void f(String str, boolean z, boolean z2) {
        byte b = this.E;
        Object obj = this.F;
        switch (b) {
            case 0:
                if (z2) {
                    qv0.Z((qv0) obj).setSearchFieldText("");
                    return;
                } else {
                    super.f(str, z, z2);
                    return;
                }
            default:
                m02 m02Var = (m02) obj;
                v5b v5bVar = m02Var.Q1;
                if (this.e.isEmpty()) {
                    if (v5bVar.getVisibility() != 4) {
                        v5bVar.setVisibility(4);
                        return;
                    }
                    return;
                } else if (z2) {
                    m02Var.v1.L.setText("");
                    return;
                } else {
                    super.f(str, z, z2);
                    return;
                }
        }
    }

    public r27(m02 m02Var, e eVar, dy0 dy0Var, long j) {
        super(eVar, dy0Var, j, false);
        this.F = m02Var;
    }
}
