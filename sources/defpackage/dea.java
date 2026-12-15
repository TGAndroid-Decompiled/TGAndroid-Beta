package defpackage;

import org.telegram.tgnet.TLRPC;
public final class dea implements Runnable {
    public final byte a;
    public final rga b;
    public final TLRPC.Updates c;
    public final TLRPC.Message d;
    public final boolean e;

    public dea(rga rgaVar, TLRPC.Updates updates, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = rgaVar;
        this.c = updates;
        this.d = message;
        this.e = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.e;
        TLRPC.Message message = this.d;
        TLRPC.Updates updates = this.c;
        rga rgaVar = this.b;
        switch (b) {
            case 0:
                rgaVar.getMessagesController().Z3(updates, false);
                bm.f3(new rea(rgaVar, message, z, (byte) 1));
                return;
            default:
                rgaVar.getMessagesController().Z3(updates, false);
                bm.f3(new rea(rgaVar, message, z, (byte) 0));
                return;
        }
    }
}
