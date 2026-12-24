package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class u32 implements rh9, z32 {
    public final i42 a;

    public u32(i42 i42Var) {
        this.a = i42Var;
    }

    @Override
    public final void b(TLRPC.TL_userContact_old2 tL_userContact_old2, boolean z, int i, long j) {
        i42 i42Var = this.a;
        i42Var.d.V(true);
        i42Var.V.b(tL_userContact_old2, z, i, j);
    }

    @Override
    public final boolean e(int i, View view) {
        Object O;
        i42 i42Var = this.a;
        gi9 adapter = i42Var.L.getAdapter();
        e42 e42Var = i42Var.R;
        if (adapter == e42Var) {
            O = e42Var.E(i);
        } else {
            c42 c42Var = i42Var.Q;
            O = c42Var.O(c42Var.S(i), c42Var.Q(i));
        }
        if (O != null) {
            i42Var.d0((h42) view, O);
            return true;
        }
        return false;
    }

    @Override
    public final void a(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
    }
}
