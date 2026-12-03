package defpackage;

import org.telegram.tgnet.TLRPC;
public final class uaa implements Runnable {
    public final byte a;
    public final cda b;
    public final TLRPC.Updates c;

    public uaa(cda cdaVar, TLRPC.Updates updates, byte b) {
        this.a = b;
        this.b = cdaVar;
        this.c = updates;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Updates updates = this.c;
        cda cdaVar = this.b;
        switch (b) {
            case 0:
                cdaVar.getMessagesController().X3(updates, false);
                return;
            default:
                cdaVar.getMessagesController().X3(updates, false);
                return;
        }
    }
}
