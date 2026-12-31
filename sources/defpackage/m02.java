package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class m02 extends ei8 {
    public final ds6 a;
    public final s12 b;

    public m02(s12 s12Var, ds6 ds6Var) {
        this.b = s12Var;
        this.a = ds6Var;
    }

    @Override
    public final void L(int i, bmf bmfVar, final boolean z, final int i2, int i3, final boolean z2) {
        s12 s12Var = this.b;
        s12Var.x4 = true;
        if (s12Var.g3 == null) {
            return;
        }
        final ds6 ds6Var = this.a;
        ds6Var.s = bmfVar;
        sk.X(s12Var.Q2, 0L, s12Var.e0() + 1, new yjf() {
            @Override
            public final void a(Object obj) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.W1;
                arrayList.clear();
                HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                hashMap.clear();
                arrayList.add(0);
                hashMap.put(0, ds6Var);
                m02.this.b.g3.l1(7, true, z, i2, 0, 0L, false, z2, ((Long) obj).longValue());
            }
        });
    }
}
