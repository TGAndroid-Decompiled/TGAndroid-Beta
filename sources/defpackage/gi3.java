package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class gi3 implements ul3, qw2 {
    public final ki3 a;

    public gi3(ki3 ki3Var) {
        this.a = ki3Var;
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final void b(TLRPC.User user) {
        this.a.r0(user);
    }

    @Override
    public final boolean t(am3 am3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, z7c z7cVar) {
        if (!arrayList.isEmpty()) {
            long j = ((yk7) arrayList.get(0)).a;
            if (fi3.D(j)) {
                ki3 ki3Var = this.a;
                ki3Var.r0(ki3Var.getMessagesController().X1(Long.valueOf(j)));
                return true;
            }
            return true;
        }
        return true;
    }

    @Override
    public final boolean u(am3 am3Var) {
        return false;
    }
}
