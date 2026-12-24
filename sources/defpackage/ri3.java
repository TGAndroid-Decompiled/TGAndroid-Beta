package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ri3 implements im3, ax2 {
    public final vi3 a;

    public ri3(vi3 vi3Var) {
        this.a = vi3Var;
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final void b(TLRPC.User user) {
        this.a.r0(user);
    }

    @Override
    public final boolean r(om3 om3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, scc sccVar) {
        if (!arrayList.isEmpty()) {
            long j = ((dn7) arrayList.get(0)).a;
            if (qi3.D(j)) {
                vi3 vi3Var = this.a;
                vi3Var.r0(vi3Var.getMessagesController().Z1(Long.valueOf(j)));
                return true;
            }
            return true;
        }
        return true;
    }

    @Override
    public final boolean t(om3 om3Var) {
        return false;
    }
}
