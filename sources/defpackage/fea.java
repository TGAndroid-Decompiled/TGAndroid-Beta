package defpackage;

import org.telegram.tgnet.TLRPC;
public final class fea implements Runnable {
    public final byte a;
    public final tga b;
    public final TLRPC.Updates c;
    public final TLRPC.Message d;
    public final boolean e;

    public fea(tga tgaVar, TLRPC.Updates updates, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = tgaVar;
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
        tga tgaVar = this.b;
        switch (b) {
            case 0:
                tgaVar.getMessagesController().Z3(updates, false);
                bm.f3(new tea(tgaVar, message, z, (byte) 1));
                return;
            default:
                tgaVar.getMessagesController().Z3(updates, false);
                bm.f3(new tea(tgaVar, message, z, (byte) 0));
                return;
        }
    }
}
