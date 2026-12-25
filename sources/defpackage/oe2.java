package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class oe2 extends m96 {
    public final TLRPC.Chat x;
    public final pe2 y;

    public oe2(pe2 pe2Var, Context context, TLRPC.Chat chat, TLRPC.Chat chat2) {
        super(context, chat);
        this.y = pe2Var;
        this.x = chat2;
    }

    @Override
    public final boolean a(boolean z, k96 k96Var) {
        se2 se2Var = this.y.d;
        if (se2Var.T) {
            return false;
        }
        se2Var.T = true;
        e(new je2(this, k96Var, (byte) 3), new gi(this, this.x, z, (Runnable) k96Var, (byte) 11));
        return true;
    }

    @Override
    public final boolean b(boolean z, l96 l96Var) {
        se2 se2Var = this.y.d;
        if (se2Var.S) {
            return false;
        }
        se2Var.S = true;
        e(new je2(this, l96Var, (byte) 3), new gi(this, this.x, z, (Runnable) l96Var, (byte) 10));
        return true;
    }

    public final void e(je2 je2Var, Runnable runnable) {
        se2 se2Var = this.y.d;
        if (!fh2.T(se2Var.f)) {
            se2Var.getMessagesController().R(se2Var.getParentActivity(), this.x.id, se2Var, new jb2(this, runnable, (byte) 4), je2Var);
        } else {
            runnable.run();
        }
    }
}
