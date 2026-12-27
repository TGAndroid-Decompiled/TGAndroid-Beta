package defpackage;

import org.telegram.tgnet.TLRPC;
public final class rna implements Runnable {
    public final byte a;
    public final wpa b;
    public final TLRPC.Updates c;

    public rna(wpa wpaVar, TLRPC.Updates updates, byte b) {
        this.a = b;
        this.b = wpaVar;
        this.c = updates;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Updates updates = this.c;
        wpa wpaVar = this.b;
        switch (b) {
            case 0:
                wpaVar.getMessagesController().f4(updates, false);
                return;
            default:
                wpaVar.getMessagesController().f4(updates, false);
                return;
        }
    }
}
