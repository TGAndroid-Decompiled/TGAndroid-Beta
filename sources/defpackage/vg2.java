package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class vg2 implements mf5 {
    public final sf5 a;
    public final eh2 b;

    public vg2(eh2 eh2Var, sf5 sf5Var) {
        this.b = eh2Var;
        this.a = sf5Var;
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
        eh2 eh2Var = this.b;
        eh2Var.getMessagesController().l(eh2Var.n, eh2Var, arrayList, i, new fw(this, (byte) 6), new q52((byte) 1), null);
    }
}
