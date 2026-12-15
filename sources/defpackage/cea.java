package defpackage;

import org.telegram.tgnet.TLRPC;
public final class cea implements Runnable {
    public final byte a;
    public final qga b;
    public final TLRPC.Updates c;
    public final TLRPC.Message d;
    public final boolean e;

    public cea(qga qgaVar, TLRPC.Updates updates, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = qgaVar;
        this.c = updates;
        this.d = message;
        this.e = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.e;
        TLRPC.Message message = this.d;
        TLRPC.Updates updates = this.c;
        qga qgaVar = this.b;
        switch (b) {
            case 0:
                qgaVar.getMessagesController().Z3(updates, false);
                bm.f3(new qea(qgaVar, message, z, (byte) 1));
                return;
            default:
                qgaVar.getMessagesController().Z3(updates, false);
                bm.f3(new qea(qgaVar, message, z, (byte) 0));
                return;
        }
    }
}
