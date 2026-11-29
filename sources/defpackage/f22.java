package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class f22 extends if8 {
    public final lq6 a;
    public final o22 b;

    public f22(o22 o22Var, lq6 lq6Var) {
        this.b = o22Var;
        this.a = lq6Var;
    }

    @Override
    public final void L(int i, qhc qhcVar, final boolean z, final int i2, int i3, final boolean z2) {
        o22 o22Var = this.b;
        o22Var.s4 = true;
        if (o22Var.W3 == null) {
            return;
        }
        final lq6 lq6Var = this.a;
        lq6Var.s = qhcVar;
        jk.X(o22Var.G3, 0L, o22Var.S0() + 1, new rfc() {
            @Override
            public final void a(Object obj) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.A1;
                arrayList.clear();
                HashMap hashMap = ChatAttachAlertPhotoLayout.z1;
                hashMap.clear();
                arrayList.add(0);
                hashMap.put(0, lq6Var);
                f22.this.b.W3.H0(7, true, z, i2, 0, 0L, false, z2, ((Long) obj).longValue());
            }
        });
    }
}
