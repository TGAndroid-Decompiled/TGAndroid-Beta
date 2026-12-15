package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class lc2 extends x26 {
    public final TLRPC.Chat x;
    public final mc2 y;

    public lc2(mc2 mc2Var, Context context, TLRPC.Chat chat, TLRPC.Chat chat2) {
        super(context, chat);
        this.y = mc2Var;
        this.x = chat2;
    }

    @Override
    public final boolean a(boolean z, v26 v26Var) {
        pc2 pc2Var = this.y.d;
        if (pc2Var.Q) {
            return false;
        }
        pc2Var.Q = true;
        e(new kc2(this, v26Var, (byte) 1), new fh(this, this.x, z, (Runnable) v26Var, (byte) 11));
        return true;
    }

    @Override
    public final boolean b(boolean z, w26 w26Var) {
        pc2 pc2Var = this.y.d;
        if (pc2Var.P) {
            return false;
        }
        pc2Var.P = true;
        e(new kc2(this, w26Var, (byte) 1), new fh(this, this.x, z, (Runnable) w26Var, (byte) 10));
        return true;
    }

    public final void e(kc2 kc2Var, Runnable runnable) {
        pc2 pc2Var = this.y.d;
        if (!bf2.T(pc2Var.f)) {
            pc2Var.getMessagesController().R(pc2Var.getParentActivity(), this.x.id, pc2Var, new l92(this, runnable, (byte) 4), kc2Var);
        } else {
            runnable.run();
        }
    }
}
