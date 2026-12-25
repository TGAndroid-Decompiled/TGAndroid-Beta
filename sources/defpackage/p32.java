package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class p32 extends ws8 {
    public final l17 a;
    public final y42 b;

    public p32(y42 y42Var, l17 l17Var) {
        this.b = y42Var;
        this.a = l17Var;
    }

    @Override
    public final void L(int i, bzc bzcVar, final boolean z, final int i2, int i3, final boolean z2) {
        y42 y42Var = this.b;
        y42Var.x4 = true;
        if (y42Var.g3 == null) {
            return;
        }
        final l17 l17Var = this.a;
        l17Var.s = bzcVar;
        el.X(y42Var.Q2, 0L, y42Var.e0() + 1, new cxc() {
            @Override
            public final void a(Object obj) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.W1;
                arrayList.clear();
                HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                hashMap.clear();
                arrayList.add(0);
                hashMap.put(0, l17Var);
                p32.this.b.g3.I0(7, true, z, i2, 0, 0L, false, z2, ((Long) obj).longValue());
            }
        });
    }
}
