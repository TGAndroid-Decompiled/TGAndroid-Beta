package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ida implements Runnable {
    public final byte a;
    public final qfa b;
    public final TLRPC.Updates c;

    public ida(qfa qfaVar, TLRPC.Updates updates, byte b) {
        this.a = b;
        this.b = qfaVar;
        this.c = updates;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Updates updates = this.c;
        qfa qfaVar = this.b;
        switch (b) {
            case 0:
                qfaVar.getMessagesController().Z3(updates, false);
                return;
            default:
                qfaVar.getMessagesController().Z3(updates, false);
                return;
        }
    }
}
