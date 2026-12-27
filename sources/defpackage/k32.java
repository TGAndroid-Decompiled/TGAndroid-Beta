package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class k32 extends st8 {
    public final t17 a;
    public final t42 b;

    public k32(t42 t42Var, t17 t17Var) {
        this.b = t42Var;
        this.a = t17Var;
    }

    @Override
    public final void L(int i, sje sjeVar, final boolean z, final int i2, int i3, final boolean z2) {
        t42 t42Var = this.b;
        t42Var.x4 = true;
        if (t42Var.g3 == null) {
            return;
        }
        final t17 t17Var = this.a;
        t17Var.s = sjeVar;
        dl.X(t42Var.Q2, 0L, t42Var.f0() + 1, new qhe() {
            @Override
            public final void a(Object obj) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.W1;
                arrayList.clear();
                HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                hashMap.clear();
                arrayList.add(0);
                hashMap.put(0, t17Var);
                k32.this.b.g3.J0(7, true, z, i2, 0, 0L, false, z2, ((Long) obj).longValue());
            }
        });
    }
}
