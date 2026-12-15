package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class si3 implements hm3, dx2 {
    public final wi3 a;

    public si3(wi3 wi3Var) {
        this.a = wi3Var;
    }

    @Override
    public final boolean G() {
        return false;
    }

    @Override
    public final void b(TLRPC.User user) {
        this.a.r0(user);
    }

    @Override
    public final boolean r(nm3 nm3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, s9c s9cVar) {
        if (!arrayList.isEmpty()) {
            long j = ((vl7) arrayList.get(0)).a;
            if (ri3.D(j)) {
                wi3 wi3Var = this.a;
                wi3Var.r0(wi3Var.getMessagesController().X1(Long.valueOf(j)));
                return true;
            }
            return true;
        }
        return true;
    }

    @Override
    public final boolean u(nm3 nm3Var) {
        return false;
    }
}
