package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class kc2 extends n36 {
    public final TLRPC.Chat x;
    public final lc2 y;

    public kc2(lc2 lc2Var, Context context, TLRPC.Chat chat, TLRPC.Chat chat2) {
        super(context, chat);
        this.y = lc2Var;
        this.x = chat2;
    }

    @Override
    public final boolean a(boolean z, l36 l36Var) {
        oc2 oc2Var = this.y.d;
        if (oc2Var.Q) {
            return false;
        }
        oc2Var.Q = true;
        e(new jc2(this, l36Var, (byte) 1), new fh(this, this.x, z, (Runnable) l36Var, (byte) 11));
        return true;
    }

    @Override
    public final boolean b(boolean z, m36 m36Var) {
        oc2 oc2Var = this.y.d;
        if (oc2Var.P) {
            return false;
        }
        oc2Var.P = true;
        e(new jc2(this, m36Var, (byte) 1), new fh(this, this.x, z, (Runnable) m36Var, (byte) 10));
        return true;
    }

    public final void e(jc2 jc2Var, Runnable runnable) {
        oc2 oc2Var = this.y.d;
        if (!bf2.T(oc2Var.f)) {
            oc2Var.getMessagesController().R(oc2Var.getParentActivity(), this.x.id, oc2Var, new g92(this, runnable, (byte) 4), jc2Var);
        } else {
            runnable.run();
        }
    }
}
