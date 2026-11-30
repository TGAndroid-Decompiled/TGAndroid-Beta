package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class s22 implements ha9, x22 {
    public final g32 a;

    public s22(g32 g32Var) {
        this.a = g32Var;
    }

    @Override
    public final void b(TLRPC.TL_userContact_old2 tL_userContact_old2, boolean z, int i, long j) {
        g32 g32Var = this.a;
        g32Var.b.a(true);
        g32Var.K.b(tL_userContact_old2, z, i, j);
    }

    @Override
    public final boolean d(int i, View view) {
        Object O;
        g32 g32Var = this.a;
        xa9 adapter = g32Var.s.getAdapter();
        c32 c32Var = g32Var.G;
        if (adapter == c32Var) {
            O = c32Var.E(i);
        } else {
            a32 a32Var = g32Var.F;
            O = a32Var.O(a32Var.S(i), a32Var.Q(i));
        }
        if (O != null) {
            g32Var.P((f32) view, O);
            return true;
        }
        return false;
    }

    @Override
    public final void a(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
    }
}
