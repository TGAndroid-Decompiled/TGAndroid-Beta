package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class s12 extends nk8 {
    public final vt6 a;
    public final b32 b;

    public s12(b32 b32Var, vt6 vt6Var) {
        this.b = b32Var;
        this.a = vt6Var;
    }

    @Override
    public final void L(int i, wmc wmcVar, final boolean z, final int i2, int i3, final boolean z2) {
        b32 b32Var = this.b;
        b32Var.u4 = true;
        if (b32Var.d3 == null) {
            return;
        }
        final vt6 vt6Var = this.a;
        vt6Var.s = wmcVar;
        ck.X(b32Var.N2, 0L, b32Var.f0() + 1, new xkc() {
            @Override
            public final void a(Object obj) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.M1;
                arrayList.clear();
                HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                hashMap.clear();
                arrayList.add(0);
                hashMap.put(0, vt6Var);
                s12.this.b.d3.D0(7, true, z, i2, 0, 0L, false, z2, ((Long) obj).longValue());
            }
        });
    }
}
