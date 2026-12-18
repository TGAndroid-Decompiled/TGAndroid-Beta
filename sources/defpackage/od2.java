package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class od2 extends h86 {
    public final TLRPC.Chat x;
    public final pd2 y;

    public od2(pd2 pd2Var, Context context, TLRPC.Chat chat, TLRPC.Chat chat2) {
        super(context, chat);
        this.y = pd2Var;
        this.x = chat2;
    }

    @Override
    public final boolean a(boolean z, f86 f86Var) {
        sd2 sd2Var = this.y.d;
        if (sd2Var.T) {
            return false;
        }
        sd2Var.T = true;
        e(new nd2(this, f86Var, (byte) 2), new gh(this, this.x, z, (Runnable) f86Var, (byte) 11));
        return true;
    }

    @Override
    public final boolean b(boolean z, g86 g86Var) {
        sd2 sd2Var = this.y.d;
        if (sd2Var.S) {
            return false;
        }
        sd2Var.S = true;
        e(new nd2(this, g86Var, (byte) 2), new gh(this, this.x, z, (Runnable) g86Var, (byte) 10));
        return true;
    }

    public final void e(nd2 nd2Var, Runnable runnable) {
        sd2 sd2Var = this.y.d;
        if (!dg2.T(sd2Var.f)) {
            sd2Var.getMessagesController().R(sd2Var.getParentActivity(), this.x.id, sd2Var, new oa2(this, runnable, (byte) 4), nd2Var);
        } else {
            runnable.run();
        }
    }
}
