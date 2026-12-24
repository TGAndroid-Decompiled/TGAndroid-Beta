package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ai2 implements jj5 {
    public final pj5 a;
    public final ji2 b;

    public ai2(ji2 ji2Var, pj5 pj5Var) {
        this.b = ji2Var;
        this.a = pj5Var;
    }

    @Override
    public final void g(TLRPC.User user) {
        this.b.y0(user.id, null, null, null, "", true, 0, false);
    }

    @Override
    public final void h(int i, ArrayList arrayList) {
        if (this.a.getParentActivity() == null) {
            return;
        }
        ji2 ji2Var = this.b;
        ji2Var.getMessagesController().l(ji2Var.n, ji2Var, arrayList, i, new dx(this, (byte) 6), new d62((byte) 1), null);
    }
}
