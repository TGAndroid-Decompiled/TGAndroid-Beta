package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class em3 implements tp3, cz2 {
    public final im3 a;

    public em3(im3 im3Var) {
        this.a = im3Var;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final void b(TLRPC.User user) {
        this.a.y0(user);
    }

    @Override
    public final boolean s(zp3 zp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, u3e u3eVar) {
        if (!arrayList.isEmpty()) {
            long j = ((zs7) arrayList.get(0)).a;
            if (dm3.D(j)) {
                im3 im3Var = this.a;
                im3Var.y0(im3Var.getMessagesController().b2(Long.valueOf(j)));
                return true;
            }
            return true;
        }
        return true;
    }

    @Override
    public final boolean w(zp3 zp3Var) {
        return false;
    }
}
