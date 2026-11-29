package defpackage;

import org.telegram.tgnet.TLRPC;
public final class c8a implements Runnable {
    public final byte a;
    public final jaa b;
    public final TLRPC.Updates c;

    public c8a(jaa jaaVar, TLRPC.Updates updates, byte b) {
        this.a = b;
        this.b = jaaVar;
        this.c = updates;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Updates updates = this.c;
        jaa jaaVar = this.b;
        switch (b) {
            case 0:
                jaaVar.getMessagesController().Z3(updates, false);
                return;
            default:
                jaaVar.getMessagesController().Z3(updates, false);
                return;
        }
    }
}
