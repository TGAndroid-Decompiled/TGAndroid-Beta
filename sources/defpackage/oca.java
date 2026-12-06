package defpackage;

import org.telegram.tgnet.TLRPC;
public final class oca implements Runnable {
    public final byte a;
    public final vea b;
    public final TLRPC.Updates c;

    public oca(vea veaVar, TLRPC.Updates updates, byte b) {
        this.a = b;
        this.b = veaVar;
        this.c = updates;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Updates updates = this.c;
        vea veaVar = this.b;
        switch (b) {
            case 0:
                veaVar.getMessagesController().Z3(updates, false);
                return;
            default:
                veaVar.getMessagesController().Z3(updates, false);
                return;
        }
    }
}
