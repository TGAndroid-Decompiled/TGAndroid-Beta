package defpackage;

import org.telegram.tgnet.TLRPC;
public final class v7a implements Runnable {
    public final byte a;
    public final eaa b;
    public final TLRPC.Updates c;

    public v7a(eaa eaaVar, TLRPC.Updates updates, byte b) {
        this.a = b;
        this.b = eaaVar;
        this.c = updates;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Updates updates = this.c;
        eaa eaaVar = this.b;
        switch (b) {
            case 0:
                eaaVar.getMessagesController().Y3(updates, false);
                return;
            default:
                eaaVar.getMessagesController().Y3(updates, false);
                return;
        }
    }
}
