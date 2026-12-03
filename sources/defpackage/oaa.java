package defpackage;

import org.telegram.tgnet.TLRPC;
public final class oaa implements Runnable {
    public final byte a;
    public final cda b;
    public final TLRPC.Updates c;
    public final TLRPC.Message d;
    public final boolean e;

    public oaa(cda cdaVar, TLRPC.Updates updates, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = cdaVar;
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
        cda cdaVar = this.b;
        switch (b) {
            case 0:
                cdaVar.getMessagesController().X3(updates, false);
                ol.d3(new cba(cdaVar, message, z, (byte) 1));
                return;
            default:
                cdaVar.getMessagesController().X3(updates, false);
                ol.d3(new cba(cdaVar, message, z, (byte) 0));
                return;
        }
    }
}
