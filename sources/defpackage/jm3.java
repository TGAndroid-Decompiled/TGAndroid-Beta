package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class jm3 implements yp3, iz2 {
    public final nm3 a;

    public jm3(nm3 nm3Var) {
        this.a = nm3Var;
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
    public final boolean t(eq3 eq3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, gjc gjcVar) {
        if (!arrayList.isEmpty()) {
            long j = ((ps7) arrayList.get(0)).a;
            if (im3.D(j)) {
                nm3 nm3Var = this.a;
                nm3Var.y0(nm3Var.getMessagesController().b2(Long.valueOf(j)));
                return true;
            }
            return true;
        }
        return true;
    }

    @Override
    public final boolean v(eq3 eq3Var) {
        return false;
    }
}
