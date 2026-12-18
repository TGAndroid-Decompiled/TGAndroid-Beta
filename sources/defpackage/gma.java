package defpackage;

import org.telegram.tgnet.TLRPC;
public final class gma implements Runnable {
    public final byte a;
    public final noa b;
    public final TLRPC.Updates c;

    public gma(noa noaVar, TLRPC.Updates updates, byte b) {
        this.a = b;
        this.b = noaVar;
        this.c = updates;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Updates updates = this.c;
        noa noaVar = this.b;
        switch (b) {
            case 0:
                noaVar.getMessagesController().Z3(updates, false);
                return;
            default:
                noaVar.getMessagesController().Z3(updates, false);
                return;
        }
    }
}
