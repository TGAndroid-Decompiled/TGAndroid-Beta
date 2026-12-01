package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class a12 extends lh8 {
    public final rr6 a;
    public final j22 b;

    public a12(j22 j22Var, rr6 rr6Var) {
        this.b = j22Var;
        this.a = rr6Var;
    }

    @Override
    public final void L(int i, vjc vjcVar, final boolean z, final int i2, int i3, final boolean z2) {
        j22 j22Var = this.b;
        j22Var.u4 = true;
        if (j22Var.d3 == null) {
            return;
        }
        final rr6 rr6Var = this.a;
        rr6Var.s = vjcVar;
        ij.X(j22Var.N2, 0L, j22Var.f0() + 1, new vhc() {
            @Override
            public final void a(Object obj) {
                ArrayList arrayList = ChatAttachAlertPhotoLayout.M1;
                arrayList.clear();
                HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                hashMap.clear();
                arrayList.add(0);
                hashMap.put(0, rr6Var);
                a12.this.b.d3.z0(7, true, z, i2, 0, 0L, false, z2, ((Long) obj).longValue());
            }
        });
    }
}
