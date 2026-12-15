package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ai2 implements ti5 {
    public final zi5 a;
    public final ji2 b;

    public ai2(ji2 ji2Var, zi5 zi5Var) {
        this.b = ji2Var;
        this.a = zi5Var;
    }

    @Override
    public final void e(TLRPC.User user) {
        this.b.y0(user.id, null, null, null, "", true, 0, false);
    }

    @Override
    public final void f(int i, ArrayList arrayList) {
        if (this.a.getParentActivity() == null) {
            return;
        }
        ji2 ji2Var = this.b;
        ji2Var.getMessagesController().l(ji2Var.n, ji2Var, arrayList, i, new dx(this, (byte) 6), new j62((byte) 1), null);
    }
}
