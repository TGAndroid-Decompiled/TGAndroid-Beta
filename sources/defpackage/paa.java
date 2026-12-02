package defpackage;

import org.telegram.tgnet.TLRPC;
public final class paa implements Runnable {
    public final byte a;
    public final dda b;
    public final TLRPC.Updates c;
    public final TLRPC.Message d;
    public final boolean e;

    public paa(dda ddaVar, TLRPC.Updates updates, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = ddaVar;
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
        dda ddaVar = this.b;
        switch (b) {
            case 0:
                ddaVar.getMessagesController().X3(updates, false);
                ol.d3(new dba(ddaVar, message, z, (byte) 1));
                return;
            default:
                ddaVar.getMessagesController().X3(updates, false);
                ol.d3(new dba(ddaVar, message, z, (byte) 0));
                return;
        }
    }
}
