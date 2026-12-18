package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class c52 implements rm9, h52 {
    public final q52 a;

    public c52(q52 q52Var) {
        this.a = q52Var;
    }

    @Override
    public final void b(TLRPC.TL_userContact_old2 tL_userContact_old2, boolean z, int i, long j) {
        q52 q52Var = this.a;
        q52Var.d.V(true);
        q52Var.b0.b(tL_userContact_old2, z, i, j);
    }

    @Override
    public final boolean d(int i, View view) {
        Object O;
        q52 q52Var = this.a;
        gn9 adapter = q52Var.O.getAdapter();
        m52 m52Var = q52Var.U;
        if (adapter == m52Var) {
            O = m52Var.E(i);
        } else {
            k52 k52Var = q52Var.T;
            O = k52Var.O(k52Var.S(i), k52Var.Q(i));
        }
        if (O != null) {
            q52Var.d0((p52) view, O);
            return true;
        }
        return false;
    }

    @Override
    public final void a(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
    }
}
