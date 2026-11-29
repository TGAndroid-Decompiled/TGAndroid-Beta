package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class o32 implements k99, t32 {
    public final c42 a;

    public o32(c42 c42Var) {
        this.a = c42Var;
    }

    @Override
    public final void b(TLRPC.TL_userContact_old2 tL_userContact_old2, boolean z, int i, long j) {
        c42 c42Var = this.a;
        c42Var.b.a(true);
        c42Var.K.b(tL_userContact_old2, z, i, j);
    }

    @Override
    public final boolean d(int i, View view) {
        Object O;
        c42 c42Var = this.a;
        aa9 adapter = c42Var.s.getAdapter();
        y32 y32Var = c42Var.G;
        if (adapter == y32Var) {
            O = y32Var.E(i);
        } else {
            w32 w32Var = c42Var.F;
            O = w32Var.O(w32Var.S(i), w32Var.Q(i));
        }
        if (O != null) {
            c42Var.P((b42) view, O);
            return true;
        }
        return false;
    }

    @Override
    public final void a(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
    }
}
