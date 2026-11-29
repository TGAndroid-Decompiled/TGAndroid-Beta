package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class nb2 extends jy5 {
    public final TLRPC.Chat x;
    public final ob2 y;

    public nb2(ob2 ob2Var, Context context, TLRPC.Chat chat, TLRPC.Chat chat2) {
        super(context, chat);
        this.y = ob2Var;
        this.x = chat2;
    }

    @Override
    public final boolean a(boolean z, hy5 hy5Var) {
        rb2 rb2Var = this.y.d;
        if (rb2Var.Q) {
            return false;
        }
        rb2Var.Q = true;
        e(new hb2(this, hy5Var, (byte) 4), new lh(this, this.x, z, (Runnable) hy5Var, (byte) 11));
        return true;
    }

    @Override
    public final boolean b(boolean z, iy5 iy5Var) {
        rb2 rb2Var = this.y.d;
        if (rb2Var.P) {
            return false;
        }
        rb2Var.P = true;
        e(new hb2(this, iy5Var, (byte) 4), new lh(this, this.x, z, (Runnable) iy5Var, (byte) 10));
        return true;
    }

    public final void e(hb2 hb2Var, Runnable runnable) {
        rb2 rb2Var = this.y.d;
        if (!de2.T(rb2Var.f)) {
            rb2Var.getMessagesController().R(rb2Var.getParentActivity(), this.x.id, rb2Var, new t82(this, runnable, (byte) 4), hb2Var);
        } else {
            runnable.run();
        }
    }
}
