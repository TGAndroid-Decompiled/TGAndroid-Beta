package defpackage;

import org.telegram.tgnet.TLRPC;
public final class faa implements Runnable {
    public final byte a;
    public final nca b;
    public final TLRPC.Updates c;

    public faa(nca ncaVar, TLRPC.Updates updates, byte b) {
        this.a = b;
        this.b = ncaVar;
        this.c = updates;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Updates updates = this.c;
        nca ncaVar = this.b;
        switch (b) {
            case 0:
                ncaVar.getMessagesController().Y3(updates, false);
                return;
            default:
                ncaVar.getMessagesController().Y3(updates, false);
                return;
        }
    }
}
