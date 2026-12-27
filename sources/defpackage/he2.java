package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class he2 extends h96 {
    public final TLRPC.Chat x;
    public final ie2 y;

    public he2(ie2 ie2Var, Context context, TLRPC.Chat chat, TLRPC.Chat chat2) {
        super(context, chat);
        this.y = ie2Var;
        this.x = chat2;
    }

    @Override
    public final boolean a(boolean z, f96 f96Var) {
        le2 le2Var = this.y.d;
        if (le2Var.T) {
            return false;
        }
        le2Var.T = true;
        e(new ce2(this, f96Var, (byte) 3), new fi(this, this.x, z, (Runnable) f96Var, (byte) 11));
        return true;
    }

    @Override
    public final boolean b(boolean z, g96 g96Var) {
        le2 le2Var = this.y.d;
        if (le2Var.S) {
            return false;
        }
        le2Var.S = true;
        e(new ce2(this, g96Var, (byte) 3), new fi(this, this.x, z, (Runnable) g96Var, (byte) 10));
        return true;
    }

    public final void e(ce2 ce2Var, Runnable runnable) {
        le2 le2Var = this.y.d;
        if (!yg2.T(le2Var.f)) {
            le2Var.getMessagesController().R(le2Var.getParentActivity(), this.x.id, le2Var, new eb2(this, runnable, (byte) 4), ce2Var);
        } else {
            runnable.run();
        }
    }
}
