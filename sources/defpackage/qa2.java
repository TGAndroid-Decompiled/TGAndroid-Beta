package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class qa2 extends ox5 {
    public final TLRPC.Chat x;
    public final ra2 y;

    public qa2(ra2 ra2Var, Context context, TLRPC.Chat chat, TLRPC.Chat chat2) {
        super(context, chat);
        this.y = ra2Var;
        this.x = chat2;
    }

    @Override
    public final boolean a(boolean z, mx5 mx5Var) {
        ua2 ua2Var = this.y.d;
        if (ua2Var.Q) {
            return false;
        }
        ua2Var.Q = true;
        e(new la2(this, mx5Var, (byte) 3), new kg(this, this.x, z, (Runnable) mx5Var, (byte) 11));
        return true;
    }

    @Override
    public final boolean b(boolean z, nx5 nx5Var) {
        ua2 ua2Var = this.y.d;
        if (ua2Var.P) {
            return false;
        }
        ua2Var.P = true;
        e(new la2(this, nx5Var, (byte) 3), new kg(this, this.x, z, (Runnable) nx5Var, (byte) 10));
        return true;
    }

    public final void e(la2 la2Var, Runnable runnable) {
        ua2 ua2Var = this.y.d;
        if (!fd2.T(ua2Var.f)) {
            ua2Var.getMessagesController().R(ua2Var.getParentActivity(), this.x.id, ua2Var, new w72(this, runnable, (byte) 4), la2Var);
        } else {
            runnable.run();
        }
    }
}
