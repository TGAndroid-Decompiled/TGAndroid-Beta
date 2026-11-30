package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class ra2 extends ry5 {
    public final TLRPC.Chat x;
    public final sa2 y;

    public ra2(sa2 sa2Var, Context context, TLRPC.Chat chat, TLRPC.Chat chat2) {
        super(context, chat);
        this.y = sa2Var;
        this.x = chat2;
    }

    @Override
    public final boolean a(boolean z, py5 py5Var) {
        va2 va2Var = this.y.d;
        if (va2Var.Q) {
            return false;
        }
        va2Var.Q = true;
        e(new ma2(this, py5Var, (byte) 3), new lg(this, this.x, z, (Runnable) py5Var, (byte) 11));
        return true;
    }

    @Override
    public final boolean b(boolean z, qy5 qy5Var) {
        va2 va2Var = this.y.d;
        if (va2Var.P) {
            return false;
        }
        va2Var.P = true;
        e(new ma2(this, qy5Var, (byte) 3), new lg(this, this.x, z, (Runnable) qy5Var, (byte) 10));
        return true;
    }

    public final void e(ma2 ma2Var, Runnable runnable) {
        va2 va2Var = this.y.d;
        if (!gd2.T(va2Var.f)) {
            va2Var.getMessagesController().R(va2Var.getParentActivity(), this.x.id, va2Var, new x72(this, runnable, (byte) 4), ma2Var);
        } else {
            runnable.run();
        }
    }
}
