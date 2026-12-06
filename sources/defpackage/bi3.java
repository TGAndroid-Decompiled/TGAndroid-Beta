package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class bi3 implements rl3, nw2 {
    public final fi3 a;

    public bi3(fi3 fi3Var) {
        this.a = fi3Var;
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
    public final boolean s(xl3 xl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, l7c l7cVar) {
        if (!arrayList.isEmpty()) {
            long j = ((fk7) arrayList.get(0)).a;
            if (ai3.D(j)) {
                fi3 fi3Var = this.a;
                fi3Var.q0(fi3Var.getMessagesController().X1(Long.valueOf(j)));
                return true;
            }
            return true;
        }
        return true;
    }

    @Override
    public final boolean u(xl3 xl3Var) {
        return false;
    }
}
