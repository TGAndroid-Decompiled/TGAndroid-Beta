package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ama implements Runnable {
    public final byte a;
    public final noa b;
    public final TLRPC.Updates c;
    public final TLRPC.Message d;
    public final boolean e;

    public ama(noa noaVar, TLRPC.Updates updates, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = noaVar;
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
        noa noaVar = this.b;
        switch (b) {
            case 0:
                noaVar.getMessagesController().Z3(updates, false);
                cm.f3(new oma(noaVar, message, z, (byte) 1));
                return;
            default:
                noaVar.getMessagesController().Z3(updates, false);
                cm.f3(new oma(noaVar, message, z, (byte) 0));
                return;
        }
    }
}
