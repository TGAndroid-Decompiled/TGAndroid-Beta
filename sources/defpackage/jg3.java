package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class jg3 implements ak3, wu2 {
    public final ng3 a;

    public jg3(ng3 ng3Var) {
        this.a = ng3Var;
    }

    @Override
    public final boolean E() {
        return false;
    }

    @Override
    public final void b(TLRPC.User user) {
        this.a.p0(user);
    }

    @Override
    public final boolean q(gk3 gk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, r3c r3cVar) {
        if (!arrayList.isEmpty()) {
            long j = ((th7) arrayList.get(0)).a;
            if (ig3.D(j)) {
                ng3 ng3Var = this.a;
                ng3Var.p0(ng3Var.getMessagesController().X1(Long.valueOf(j)));
                return true;
            }
            return true;
        }
        return true;
    }

    @Override
    public final boolean s(gk3 gk3Var) {
        return false;
    }
}
