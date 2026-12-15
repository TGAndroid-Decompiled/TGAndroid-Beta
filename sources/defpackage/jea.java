package defpackage;

import org.telegram.tgnet.TLRPC;
public final class jea implements Runnable {
    public final byte a;
    public final rga b;
    public final TLRPC.Updates c;

    public jea(rga rgaVar, TLRPC.Updates updates, byte b) {
        this.a = b;
        this.b = rgaVar;
        this.c = updates;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Updates updates = this.c;
        rga rgaVar = this.b;
        switch (b) {
            case 0:
                rgaVar.getMessagesController().Z3(updates, false);
                return;
            default:
                rgaVar.getMessagesController().Z3(updates, false);
                return;
        }
    }
}
