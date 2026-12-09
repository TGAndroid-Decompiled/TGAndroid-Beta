package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class e42 implements xe9, j42 {
    public final s42 a;

    public e42(s42 s42Var) {
        this.a = s42Var;
    }

    @Override
    public final void b(TLRPC.TL_userContact_old2 tL_userContact_old2, boolean z, int i, long j) {
        s42 s42Var = this.a;
        s42Var.d.W(true);
        s42Var.V.b(tL_userContact_old2, z, i, j);
    }

    @Override
    public final boolean d(int i, View view) {
        Object O;
        s42 s42Var = this.a;
        mf9 adapter = s42Var.L.getAdapter();
        o42 o42Var = s42Var.R;
        if (adapter == o42Var) {
            O = o42Var.E(i);
        } else {
            m42 m42Var = s42Var.Q;
            O = m42Var.O(m42Var.S(i), m42Var.Q(i));
        }
        if (O != null) {
            s42Var.d0((r42) view, O);
            return true;
        }
        return false;
    }

    @Override
    public final void a(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
    }
}
