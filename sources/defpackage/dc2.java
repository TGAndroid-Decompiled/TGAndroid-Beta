package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class dc2 extends z06 {
    public final TLRPC.Chat x;
    public final ec2 y;

    public dc2(ec2 ec2Var, Context context, TLRPC.Chat chat, TLRPC.Chat chat2) {
        super(context, chat);
        this.y = ec2Var;
        this.x = chat2;
    }

    @Override
    public final boolean a(boolean z, x06 x06Var) {
        hc2 hc2Var = this.y.d;
        if (hc2Var.Q) {
            return false;
        }
        hc2Var.Q = true;
        e(new cc2(this, x06Var, (byte) 2), new zg(this, this.x, z, (Runnable) x06Var, (byte) 11));
        return true;
    }

    @Override
    public final boolean b(boolean z, y06 y06Var) {
        hc2 hc2Var = this.y.d;
        if (hc2Var.P) {
            return false;
        }
        hc2Var.P = true;
        e(new cc2(this, y06Var, (byte) 2), new zg(this, this.x, z, (Runnable) y06Var, (byte) 10));
        return true;
    }

    public final void e(cc2 cc2Var, Runnable runnable) {
        hc2 hc2Var = this.y.d;
        if (!se2.T(hc2Var.f)) {
            hc2Var.getMessagesController().R(hc2Var.getParentActivity(), this.x.id, hc2Var, new j92(this, runnable, (byte) 4), cc2Var);
        } else {
            runnable.run();
        }
    }
}
