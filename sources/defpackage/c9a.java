package defpackage;

import org.telegram.tgnet.TLRPC;
public final class c9a implements Runnable {
    public final byte a;
    public final kba b;
    public final TLRPC.Updates c;

    public c9a(kba kbaVar, TLRPC.Updates updates, byte b) {
        this.a = b;
        this.b = kbaVar;
        this.c = updates;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Updates updates = this.c;
        kba kbaVar = this.b;
        switch (b) {
            case 0:
                kbaVar.getMessagesController().Y3(updates, false);
                return;
            default:
                kbaVar.getMessagesController().Y3(updates, false);
                return;
        }
    }
}
