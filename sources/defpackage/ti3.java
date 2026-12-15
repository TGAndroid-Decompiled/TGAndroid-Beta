package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ti3 implements im3, dx2 {
    public final xi3 a;

    public ti3(xi3 xi3Var) {
        this.a = xi3Var;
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
    public final boolean r(om3 om3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, z9c z9cVar) {
        if (!arrayList.isEmpty()) {
            long j = ((yl7) arrayList.get(0)).a;
            if (si3.D(j)) {
                xi3 xi3Var = this.a;
                xi3Var.r0(xi3Var.getMessagesController().X1(Long.valueOf(j)));
                return true;
            }
            return true;
        }
        return true;
    }

    @Override
    public final boolean v(om3 om3Var) {
        return false;
    }
}
