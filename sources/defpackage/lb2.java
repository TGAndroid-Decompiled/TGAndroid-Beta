package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class lb2 extends pz5 {
    public final TLRPC.Chat x;
    public final mb2 y;

    public lb2(mb2 mb2Var, Context context, TLRPC.Chat chat, TLRPC.Chat chat2) {
        super(context, chat);
        this.y = mb2Var;
        this.x = chat2;
    }

    @Override
    public final boolean a(boolean z, nz5 nz5Var) {
        pb2 pb2Var = this.y.d;
        if (pb2Var.Q) {
            return false;
        }
        pb2Var.Q = true;
        e(new kb2(this, nz5Var, (byte) 2), new kg(this, this.x, z, (Runnable) nz5Var, (byte) 11));
        return true;
    }

    @Override
    public final boolean b(boolean z, oz5 oz5Var) {
        pb2 pb2Var = this.y.d;
        if (pb2Var.P) {
            return false;
        }
        pb2Var.P = true;
        e(new kb2(this, oz5Var, (byte) 2), new kg(this, this.x, z, (Runnable) oz5Var, (byte) 10));
        return true;
    }

    public final void e(kb2 kb2Var, Runnable runnable) {
        pb2 pb2Var = this.y.d;
        if (!ae2.T(pb2Var.f)) {
            pb2Var.getMessagesController().R(pb2Var.getParentActivity(), this.x.id, pb2Var, new r82(this, runnable, (byte) 4), kb2Var);
        } else {
            runnable.run();
        }
    }
}
