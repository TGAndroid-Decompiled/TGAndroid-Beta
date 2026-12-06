package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class nh2 implements ug5 {
    public final ah5 a;
    public final wh2 b;

    public nh2(wh2 wh2Var, ah5 ah5Var) {
        this.b = wh2Var;
        this.a = ah5Var;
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
        wh2 wh2Var = this.b;
        wh2Var.getMessagesController().l(wh2Var.n, wh2Var, arrayList, i, new yw(this, (byte) 6), new i62((byte) 1), null);
    }
}
