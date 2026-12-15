package defpackage;

import org.telegram.tgnet.TLRPC;
public final class fea implements Runnable {
    public final byte a;
    public final nga b;
    public final TLRPC.Updates c;

    public fea(nga ngaVar, TLRPC.Updates updates, byte b) {
        this.a = b;
        this.b = ngaVar;
        this.c = updates;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Updates updates = this.c;
        nga ngaVar = this.b;
        switch (b) {
            case 0:
                ngaVar.getMessagesController().Z3(updates, false);
                return;
            default:
                ngaVar.getMessagesController().Z3(updates, false);
                return;
        }
    }
}
