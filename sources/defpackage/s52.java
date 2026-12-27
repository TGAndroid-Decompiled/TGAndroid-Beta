package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class s52 implements eo9, x52 {
    public final g62 a;

    public s52(g62 g62Var) {
        this.a = g62Var;
    }

    @Override
    public final void b(TLRPC.TL_userContact_old2 tL_userContact_old2, boolean z, int i, long j) {
        g62 g62Var = this.a;
        g62Var.d.V(true);
        g62Var.b0.b(tL_userContact_old2, z, i, j);
    }

    @Override
    public final boolean e(int i, View view) {
        Object O;
        g62 g62Var = this.a;
        to9 adapter = g62Var.O.getAdapter();
        c62 c62Var = g62Var.U;
        if (adapter == c62Var) {
            O = c62Var.E(i);
        } else {
            a62 a62Var = g62Var.T;
            O = a62Var.O(a62Var.S(i), a62Var.Q(i));
        }
        if (O != null) {
            g62Var.d0((f62) view, O);
            return true;
        }
        return false;
    }

    @Override
    public final void a(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
    }
}
