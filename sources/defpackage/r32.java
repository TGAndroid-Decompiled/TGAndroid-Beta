package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class r32 extends wt8 {
    public final a27 a;
    public final a52 b;

    public r32(a52 a52Var, a27 a27Var) {
        this.b = a52Var;
        this.a = a27Var;
    }

    @Override
    public final void L(int i, n0d n0dVar, final boolean z, final int i2, int i3, final boolean z2) {
        a52 a52Var = this.b;
        a52Var.x4 = true;
        if (a52Var.g3 == null) {
            return;
        }
        final a27 a27Var = this.a;
        a27Var.s = n0dVar;
        el.X(a52Var.Q2, 0L, a52Var.e0() + 1, new kyc() {
            @Override
            public final void a(Object obj) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.W1;
                arrayList.clear();
                HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                hashMap.clear();
                arrayList.add(0);
                hashMap.put(0, a27Var);
                r32.this.b.g3.J0(7, true, z, i2, 0, 0L, false, z2, ((Long) obj).longValue());
            }
        });
    }
}
