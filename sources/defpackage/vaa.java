package defpackage;

import org.telegram.tgnet.TLRPC;
public final class vaa implements Runnable {
    public final byte a;
    public final dda b;
    public final TLRPC.Updates c;

    public vaa(dda ddaVar, TLRPC.Updates updates, byte b) {
        this.a = b;
        this.b = ddaVar;
        this.c = updates;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Updates updates = this.c;
        dda ddaVar = this.b;
        switch (b) {
            case 0:
                ddaVar.getMessagesController().X3(updates, false);
                return;
            default:
                ddaVar.getMessagesController().X3(updates, false);
                return;
        }
    }
}
