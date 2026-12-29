package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class v32 implements sg9, a42 {
    public final j42 a;

    public v32(j42 j42Var) {
        this.a = j42Var;
    }

    @Override
    public final void R0(TLRPC.TL_userContact_old2 tL_userContact_old2, boolean z, int i, long j) {
        j42 j42Var = this.a;
        j42Var.d.W(true);
        j42Var.b0.R0(tL_userContact_old2, z, i, j);
    }

    @Override
    public final boolean f(int i, View view) {
        Object O;
        j42 j42Var = this.a;
        gh9 adapter = j42Var.O.getAdapter();
        f42 f42Var = j42Var.U;
        if (adapter == f42Var) {
            O = f42Var.E(i);
        } else {
            d42 d42Var = j42Var.T;
            O = d42Var.O(d42Var.S(i), d42Var.Q(i));
        }
        if (O != null) {
            j42Var.e0((i42) view, O);
            return true;
        }
        return false;
    }

    @Override
    public final void p0(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
    }
}
