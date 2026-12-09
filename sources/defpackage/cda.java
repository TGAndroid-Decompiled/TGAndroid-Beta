package defpackage;

import org.telegram.tgnet.TLRPC;
public final class cda implements Runnable {
    public final byte a;
    public final qfa b;
    public final TLRPC.Updates c;
    public final TLRPC.Message d;
    public final boolean e;

    public cda(qfa qfaVar, TLRPC.Updates updates, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = qfaVar;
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
        qfa qfaVar = this.b;
        switch (b) {
            case 0:
                qfaVar.getMessagesController().Z3(updates, false);
                bm.f3(new qda(qfaVar, message, z, (byte) 1));
                return;
            default:
                qfaVar.getMessagesController().Z3(updates, false);
                bm.f3(new qda(qfaVar, message, z, (byte) 0));
                return;
        }
    }
}
