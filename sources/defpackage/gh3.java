package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class gh3 implements vk3, rv2 {
    public final kh3 a;

    public gh3(kh3 kh3Var) {
        this.a = kh3Var;
    }

    @Override
    public final boolean E() {
        return false;
    }

    @Override
    public final void b(TLRPC.User user) {
        this.a.q0(user);
    }

    @Override
    public final boolean q(bl3 bl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, u2c u2cVar) {
        if (!arrayList.isEmpty()) {
            long j = ((mh7) arrayList.get(0)).a;
            if (fh3.D(j)) {
                kh3 kh3Var = this.a;
                kh3Var.q0(kh3Var.getMessagesController().Y1(Long.valueOf(j)));
                return true;
            }
            return true;
        }
        return true;
    }

    @Override
    public final boolean s(bl3 bl3Var) {
        return false;
    }
}
