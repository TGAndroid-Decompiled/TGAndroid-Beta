package defpackage;

import org.telegram.tgnet.TLRPC;
public final class gaa implements Runnable {
    public final byte a;
    public final oca b;
    public final TLRPC.Updates c;

    public gaa(oca ocaVar, TLRPC.Updates updates, byte b) {
        this.a = b;
        this.b = ocaVar;
        this.c = updates;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Updates updates = this.c;
        oca ocaVar = this.b;
        switch (b) {
            case 0:
                ocaVar.getMessagesController().Y3(updates, false);
                return;
            default:
                ocaVar.getMessagesController().Y3(updates, false);
                return;
        }
    }
}
