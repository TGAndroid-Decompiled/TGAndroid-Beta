package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class cg2 implements ne5 {
    public final te5 a;
    public final lg2 b;

    public cg2(lg2 lg2Var, te5 te5Var) {
        this.b = lg2Var;
        this.a = te5Var;
    }

    @Override
    public final void f(TLRPC.User user) {
        this.b.w0(user.id, null, null, null, "", true, 0, false);
    }

    @Override
    public final void g(int i, ArrayList arrayList) {
        if (this.a.getParentActivity() == null) {
            return;
        }
        lg2 lg2Var = this.b;
        lg2Var.getMessagesController().l(lg2Var.n, lg2Var, arrayList, i, new gw(this, (byte) 6), new y42((byte) 1), null);
    }
}
