package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class pe2 extends p96 {
    public final TLRPC.Chat x;
    public final qe2 y;

    public pe2(qe2 qe2Var, Context context, TLRPC.Chat chat, TLRPC.Chat chat2) {
        super(context, chat);
        this.y = qe2Var;
        this.x = chat2;
    }

    @Override
    public final boolean a(boolean z, n96 n96Var) {
        te2 te2Var = this.y.d;
        if (te2Var.T) {
            return false;
        }
        te2Var.T = true;
        e(new ke2(this, n96Var, (byte) 3), new gi(this, this.x, z, (Runnable) n96Var, (byte) 11));
        return true;
    }

    @Override
    public final boolean b(boolean z, o96 o96Var) {
        te2 te2Var = this.y.d;
        if (te2Var.S) {
            return false;
        }
        te2Var.S = true;
        e(new ke2(this, o96Var, (byte) 3), new gi(this, this.x, z, (Runnable) o96Var, (byte) 10));
        return true;
    }

    public final void e(ke2 ke2Var, Runnable runnable) {
        te2 te2Var = this.y.d;
        if (!hh2.T(te2Var.f)) {
            te2Var.getMessagesController().R(te2Var.getParentActivity(), this.x.id, te2Var, new lb2(this, runnable, (byte) 4), ke2Var);
        } else {
            runnable.run();
        }
    }
}
