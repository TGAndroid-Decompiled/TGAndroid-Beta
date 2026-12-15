package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class a42 implements wf9, f42 {
    public final o42 a;

    public a42(o42 o42Var) {
        this.a = o42Var;
    }

    @Override
    public final void b(TLRPC.TL_userContact_old2 tL_userContact_old2, boolean z, int i, long j) {
        o42 o42Var = this.a;
        o42Var.d.W(true);
        o42Var.V.b(tL_userContact_old2, z, i, j);
    }

    @Override
    public final boolean c(int i, View view) {
        Object O;
        o42 o42Var = this.a;
        lg9 adapter = o42Var.L.getAdapter();
        k42 k42Var = o42Var.R;
        if (adapter == k42Var) {
            O = k42Var.E(i);
        } else {
            i42 i42Var = o42Var.Q;
            O = i42Var.O(i42Var.S(i), i42Var.Q(i));
        }
        if (O != null) {
            o42Var.e0((n42) view, O);
            return true;
        }
        return false;
    }

    @Override
    public final void a(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
    }
}
