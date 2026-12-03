package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class jh2 implements hg5 {
    public final ng5 a;
    public final sh2 b;

    public jh2(sh2 sh2Var, ng5 ng5Var) {
        this.b = sh2Var;
        this.a = ng5Var;
    }

    @Override
    public final void f(TLRPC.User user) {
        this.b.x0(user.id, null, null, null, "", true, 0, false);
    }

    @Override
    public final void g(int i, ArrayList arrayList) {
        if (this.a.getParentActivity() == null) {
            return;
        }
        sh2 sh2Var = this.b;
        sh2Var.getMessagesController().l(sh2Var.n, sh2Var, arrayList, i, new tw(this, (byte) 6), new e62((byte) 1), null);
    }
}
