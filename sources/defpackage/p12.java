package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class p12 extends hl8 {
    public final uu6 a;
    public final v22 b;

    public p12(v22 v22Var, uu6 uu6Var) {
        this.b = v22Var;
        this.a = uu6Var;
    }

    @Override
    public final void L(int i, daf dafVar, final boolean z, final int i2, int i3, final boolean z2) {
        v22 v22Var = this.b;
        v22Var.x4 = true;
        if (v22Var.g3 == null) {
            return;
        }
        final uu6 uu6Var = this.a;
        uu6Var.s = dafVar;
        qk.X(v22Var.Q2, 0L, v22Var.f0() + 1, new d8f() {
            @Override
            public final void a(Object obj) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.W1;
                arrayList.clear();
                HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                hashMap.clear();
                arrayList.add(0);
                hashMap.put(0, uu6Var);
                p12.this.b.g3.r1(7, true, z, i2, 0, 0L, false, z2, ((Long) obj).longValue());
            }
        });
    }
}
