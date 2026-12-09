package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class rh2 implements yh5 {
    public final ei5 a;
    public final ai2 b;

    public rh2(ai2 ai2Var, ei5 ei5Var) {
        this.b = ai2Var;
        this.a = ei5Var;
    }

    @Override
    public final void f(TLRPC.User user) {
        this.b.x0(user.id, null, null, null, "", true, 0, false);
    }

    @Override
    public final void h(int i, ArrayList arrayList) {
        if (this.a.getParentActivity() == null) {
            return;
        }
        ai2 ai2Var = this.b;
        ai2Var.getMessagesController().l(ai2Var.n, ai2Var, arrayList, i, new dx(this, (byte) 6), new m62((byte) 1), null);
    }
}
