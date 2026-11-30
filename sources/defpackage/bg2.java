package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class bg2 implements jd5 {
    public final pd5 a;
    public final kg2 b;

    public bg2(kg2 kg2Var, pd5 pd5Var) {
        this.b = kg2Var;
        this.a = pd5Var;
    }

    @Override
    public final void d(TLRPC.User user) {
        this.b.w0(user.id, null, null, null, "", true, 0, false);
    }

    @Override
    public final void f(int i, ArrayList arrayList) {
        if (this.a.getParentActivity() == null) {
            return;
        }
        kg2 kg2Var = this.b;
        kg2Var.getMessagesController().l(kg2Var.n, kg2Var, arrayList, i, new gw(this, (byte) 6), new y42((byte) 1), null);
    }
}
