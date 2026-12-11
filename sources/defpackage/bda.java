package defpackage;

import org.telegram.tgnet.TLRPC;
public final class bda implements Runnable {
    public final byte a;
    public final ifa b;
    public final TLRPC.Updates c;

    public bda(ifa ifaVar, TLRPC.Updates updates, byte b) {
        this.a = b;
        this.b = ifaVar;
        this.c = updates;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Updates updates = this.c;
        ifa ifaVar = this.b;
        switch (b) {
            case 0:
                ifaVar.getMessagesController().Z3(updates, false);
                return;
            default:
                ifaVar.getMessagesController().Z3(updates, false);
                return;
        }
    }
}
