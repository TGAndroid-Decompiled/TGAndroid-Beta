package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class lm3 implements aq3, kz2 {
    public final pm3 a;

    public lm3(pm3 pm3Var) {
        this.a = pm3Var;
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final void b(TLRPC.User user) {
        this.a.y0(user);
    }

    @Override
    public final boolean t(gq3 gq3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, qkc qkcVar) {
        if (!arrayList.isEmpty()) {
            long j = ((dt7) arrayList.get(0)).a;
            if (km3.D(j)) {
                pm3 pm3Var = this.a;
                pm3Var.y0(pm3Var.getMessagesController().a2(Long.valueOf(j)));
                return true;
            }
            return true;
        }
        return true;
    }

    @Override
    public final boolean v(gq3 gq3Var) {
        return false;
    }
}
