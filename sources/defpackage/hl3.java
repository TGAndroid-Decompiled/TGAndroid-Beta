package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class hl3 implements vo3, hy2 {
    public final ll3 a;

    public hl3(ll3 ll3Var) {
        this.a = ll3Var;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final void b(TLRPC.User user) {
        this.a.x0(user);
    }

    @Override
    public final boolean t(bp3 bp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, lic licVar) {
        if (!arrayList.isEmpty()) {
            long j = ((rr7) arrayList.get(0)).a;
            if (gl3.D(j)) {
                ll3 ll3Var = this.a;
                ll3Var.x0(ll3Var.getMessagesController().X1(Long.valueOf(j)));
                return true;
            }
            return true;
        }
        return true;
    }

    @Override
    public final boolean v(bp3 bp3Var) {
        return false;
    }
}
