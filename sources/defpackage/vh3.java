package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class vh3 implements ll3, iw2 {
    public final zh3 a;

    public vh3(zh3 zh3Var) {
        this.a = zh3Var;
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final void b(TLRPC.User user) {
        this.a.q0(user);
    }

    @Override
    public final boolean r(rl3 rl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, r5c r5cVar) {
        if (!arrayList.isEmpty()) {
            long j = ((oj7) arrayList.get(0)).a;
            if (uh3.D(j)) {
                zh3 zh3Var = this.a;
                zh3Var.q0(zh3Var.getMessagesController().X1(Long.valueOf(j)));
                return true;
            }
            return true;
        }
        return true;
    }

    @Override
    public final boolean t(rl3 rl3Var) {
        return false;
    }
}
