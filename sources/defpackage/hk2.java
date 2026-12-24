package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class hk2 implements yo5 {
    public final ep5 a;
    public final qk2 b;

    public hk2(qk2 qk2Var, ep5 ep5Var) {
        this.b = qk2Var;
        this.a = ep5Var;
    }

    @Override
    public final void f(TLRPC.User user) {
        this.b.F0(user.id, null, null, null, "", true, 0, false);
    }

    @Override
    public final void h(int i, ArrayList arrayList) {
        if (this.a.getParentActivity() == null) {
            return;
        }
        qk2 qk2Var = this.b;
        qk2Var.getMessagesController().l(qk2Var.n, qk2Var, arrayList, i, new gy(this, (byte) 6), new i82((byte) 1), null);
    }
}
