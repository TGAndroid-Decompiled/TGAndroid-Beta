package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class n12 extends ij8 {
    public final ws6 a;
    public final w22 b;

    public n12(w22 w22Var, ws6 ws6Var) {
        this.b = w22Var;
        this.a = ws6Var;
    }

    @Override
    public final void L(int i, emc emcVar, final boolean z, final int i2, int i3, final boolean z2) {
        w22 w22Var = this.b;
        w22Var.u4 = true;
        if (w22Var.d3 == null) {
            return;
        }
        final ws6 ws6Var = this.a;
        ws6Var.s = emcVar;
        rj.X(w22Var.N2, 0L, w22Var.f0() + 1, new fkc() {
            @Override
            public final void a(Object obj) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.M1;
                arrayList.clear();
                HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                hashMap.clear();
                arrayList.add(0);
                hashMap.put(0, ws6Var);
                n12.this.b.d3.u0(7, true, z, i2, 0, 0L, false, z2, ((Long) obj).longValue());
            }
        });
    }
}
