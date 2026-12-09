package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class ic2 extends d26 {
    public final TLRPC.Chat x;
    public final jc2 y;

    public ic2(jc2 jc2Var, Context context, TLRPC.Chat chat, TLRPC.Chat chat2) {
        super(context, chat);
        this.y = jc2Var;
        this.x = chat2;
    }

    @Override
    public final boolean a(boolean z, b26 b26Var) {
        mc2 mc2Var = this.y.d;
        if (mc2Var.Q) {
            return false;
        }
        mc2Var.Q = true;
        e(new dc2(this, b26Var, (byte) 3), new fh(this, this.x, z, (Runnable) b26Var, (byte) 11));
        return true;
    }

    @Override
    public final boolean b(boolean z, c26 c26Var) {
        mc2 mc2Var = this.y.d;
        if (mc2Var.P) {
            return false;
        }
        mc2Var.P = true;
        e(new dc2(this, c26Var, (byte) 3), new fh(this, this.x, z, (Runnable) c26Var, (byte) 10));
        return true;
    }

    public final void e(dc2 dc2Var, Runnable runnable) {
        mc2 mc2Var = this.y.d;
        if (!we2.T(mc2Var.f)) {
            mc2Var.getMessagesController().R(mc2Var.getParentActivity(), this.x.id, mc2Var, new n92(this, runnable, (byte) 4), dc2Var);
        } else {
            runnable.run();
        }
    }
}
