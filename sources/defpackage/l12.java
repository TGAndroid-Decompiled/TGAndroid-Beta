package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class l12 extends kn8 {
    public final xv6 a;
    public final u22 b;

    public l12(u22 u22Var, xv6 xv6Var) {
        this.b = u22Var;
        this.a = xv6Var;
    }

    @Override
    public final void L(int i, fsc fscVar, final boolean z, final int i2, int i3, final boolean z2) {
        u22 u22Var = this.b;
        u22Var.u4 = true;
        if (u22Var.d3 == null) {
            return;
        }
        final xv6 xv6Var = this.a;
        xv6Var.s = fscVar;
        dk.X(u22Var.N2, 0L, u22Var.e0() + 1, new cqc() {
            @Override
            public final void a(Object obj) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.T1;
                arrayList.clear();
                HashMap hashMap = ChatAttachAlertPhotoLayout.S1;
                hashMap.clear();
                arrayList.add(0);
                hashMap.put(0, xv6Var);
                l12.this.b.d3.E0(7, true, z, i2, 0, 0L, false, z2, ((Long) obj).longValue());
            }
        });
    }
}
