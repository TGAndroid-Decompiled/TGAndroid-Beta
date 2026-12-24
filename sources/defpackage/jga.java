package defpackage;

import org.telegram.tgnet.TLRPC;
public final class jga implements Runnable {
    public final byte a;
    public final pia b;
    public final TLRPC.Updates c;

    public jga(pia piaVar, TLRPC.Updates updates, byte b) {
        this.a = b;
        this.b = piaVar;
        this.c = updates;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Updates updates = this.c;
        pia piaVar = this.b;
        switch (b) {
            case 0:
                piaVar.getMessagesController().b4(updates, false);
                return;
            default:
                piaVar.getMessagesController().b4(updates, false);
                return;
        }
    }
}
