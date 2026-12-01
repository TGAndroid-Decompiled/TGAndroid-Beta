package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ch3 implements sk3, pv2 {
    public final gh3 a;

    public ch3(gh3 gh3Var) {
        this.a = gh3Var;
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final void b(TLRPC.User user) {
        this.a.p0(user);
    }

    @Override
    public final boolean q(yk3 yk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, w4c w4cVar) {
        if (!arrayList.isEmpty()) {
            long j = ((ui7) arrayList.get(0)).a;
            if (bh3.D(j)) {
                gh3 gh3Var = this.a;
                gh3Var.p0(gh3Var.getMessagesController().X1(Long.valueOf(j)));
                return true;
            }
            return true;
        }
        return true;
    }

    @Override
    public final boolean s(yk3 yk3Var) {
        return false;
    }
}
