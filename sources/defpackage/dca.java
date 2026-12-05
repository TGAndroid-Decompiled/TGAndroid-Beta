package defpackage;

import org.telegram.tgnet.TLRPC;
public final class dca implements Runnable {
    public final byte a;
    public final kea b;
    public final TLRPC.Updates c;

    public dca(kea keaVar, TLRPC.Updates updates, byte b) {
        this.a = b;
        this.b = keaVar;
        this.c = updates;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Updates updates = this.c;
        kea keaVar = this.b;
        switch (b) {
            case 0:
                keaVar.getMessagesController().Z3(updates, false);
                return;
            default:
                keaVar.getMessagesController().Z3(updates, false);
                return;
        }
    }
}
