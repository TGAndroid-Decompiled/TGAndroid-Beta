package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class hi3 implements vl3, sw2 {
    public final li3 a;

    public hi3(li3 li3Var) {
        this.a = li3Var;
    }

    @Override
    public final boolean G() {
        return false;
    }

    @Override
    public final void b(TLRPC.User user) {
        this.a.q0(user);
    }

    @Override
    public final boolean r(bm3 bm3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, f8c f8cVar) {
        if (!arrayList.isEmpty()) {
            long j = ((ll7) arrayList.get(0)).a;
            if (gi3.D(j)) {
                li3 li3Var = this.a;
                li3Var.q0(li3Var.getMessagesController().X1(Long.valueOf(j)));
                return true;
            }
            return true;
        }
        return true;
    }

    @Override
    public final boolean u(bm3 bm3Var) {
        return false;
    }
}
