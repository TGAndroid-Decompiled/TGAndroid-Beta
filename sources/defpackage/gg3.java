package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class gg3 implements xj3, uu2 {
    public final kg3 a;

    public gg3(kg3 kg3Var) {
        this.a = kg3Var;
    }

    @Override
    public final boolean E() {
        return false;
    }

    @Override
    public final void b(TLRPC.User user) {
        this.a.o0(user);
    }

    @Override
    public final boolean q(dk3 dk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, k2c k2cVar) {
        if (!arrayList.isEmpty()) {
            long j = ((qg7) arrayList.get(0)).a;
            if (fg3.D(j)) {
                kg3 kg3Var = this.a;
                kg3Var.o0(kg3Var.getMessagesController().X1(Long.valueOf(j)));
                return true;
            }
            return true;
        }
        return true;
    }

    @Override
    public final boolean s(dk3 dk3Var) {
        return false;
    }
}
