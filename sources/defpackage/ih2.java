package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ih2 implements og5 {
    public final ug5 a;
    public final rh2 b;

    public ih2(rh2 rh2Var, ug5 ug5Var) {
        this.b = rh2Var;
        this.a = ug5Var;
    }

    @Override
    public final void e(TLRPC.User user) {
        this.b.x0(user.id, null, null, null, "", true, 0, false);
    }

    @Override
    public final void f(int i, ArrayList arrayList) {
        if (this.a.getParentActivity() == null) {
            return;
        }
        rh2 rh2Var = this.b;
        rh2Var.getMessagesController().l(rh2Var.n, rh2Var, arrayList, i, new tw(this, (byte) 6), new d62((byte) 1), null);
    }
}
