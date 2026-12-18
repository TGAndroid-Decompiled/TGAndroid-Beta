package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class dj2 implements rn5 {
    public final xn5 a;
    public final mj2 b;

    public dj2(mj2 mj2Var, xn5 xn5Var) {
        this.b = mj2Var;
        this.a = xn5Var;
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
        mj2 mj2Var = this.b;
        mj2Var.getMessagesController().l(mj2Var.n, mj2Var, arrayList, i, new fx(this, (byte) 6), new l72((byte) 1), null);
    }
}
