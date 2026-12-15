package defpackage;

import org.telegram.tgnet.TLRPC;
public final class iea implements Runnable {
    public final byte a;
    public final qga b;
    public final TLRPC.Updates c;

    public iea(qga qgaVar, TLRPC.Updates updates, byte b) {
        this.a = b;
        this.b = qgaVar;
        this.c = updates;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Updates updates = this.c;
        qga qgaVar = this.b;
        switch (b) {
            case 0:
                qgaVar.getMessagesController().Z3(updates, false);
                return;
            default:
                qgaVar.getMessagesController().Z3(updates, false);
                return;
        }
    }
}
