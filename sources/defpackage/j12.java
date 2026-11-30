package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class j12 extends gg8 {
    public final uq6 a;
    public final s12 b;

    public j12(s12 s12Var, uq6 uq6Var) {
        this.b = s12Var;
        this.a = uq6Var;
    }

    @Override
    public final void L(int i, nic nicVar, final boolean z, final int i2, int i3, final boolean z2) {
        s12 s12Var = this.b;
        s12Var.s4 = true;
        if (s12Var.W3 == null) {
            return;
        }
        final uq6 uq6Var = this.a;
        uq6Var.s = nicVar;
        jj.X(s12Var.G3, 0L, s12Var.S0() + 1, new ngc() {
            @Override
            public final void a(Object obj) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.A1;
                arrayList.clear();
                HashMap hashMap = ChatAttachAlertPhotoLayout.z1;
                hashMap.clear();
                arrayList.add(0);
                hashMap.put(0, uq6Var);
                j12.this.b.W3.H0(7, true, z, i2, 0, 0L, false, z2, ((Long) obj).longValue());
            }
        });
    }
}
