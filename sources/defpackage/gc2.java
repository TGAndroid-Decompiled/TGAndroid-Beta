package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class gc2 extends b26 {
    public final TLRPC.Chat x;
    public final hc2 y;

    public gc2(hc2 hc2Var, Context context, TLRPC.Chat chat, TLRPC.Chat chat2) {
        super(context, chat);
        this.y = hc2Var;
        this.x = chat2;
    }

    @Override
    public final boolean a(boolean z, z16 z16Var) {
        kc2 kc2Var = this.y.d;
        if (kc2Var.Q) {
            return false;
        }
        kc2Var.Q = true;
        e(new bc2(this, z16Var, (byte) 3), new eh(this, this.x, z, (Runnable) z16Var, (byte) 11));
        return true;
    }

    @Override
    public final boolean b(boolean z, a26 a26Var) {
        kc2 kc2Var = this.y.d;
        if (kc2Var.P) {
            return false;
        }
        kc2Var.P = true;
        e(new bc2(this, a26Var, (byte) 3), new eh(this, this.x, z, (Runnable) a26Var, (byte) 10));
        return true;
    }

    public final void e(bc2 bc2Var, Runnable runnable) {
        kc2 kc2Var = this.y.d;
        if (!ve2.T(kc2Var.f)) {
            kc2Var.getMessagesController().R(kc2Var.getParentActivity(), this.x.id, kc2Var, new l92(this, runnable, (byte) 4), bc2Var);
        } else {
            runnable.run();
        }
    }
}
