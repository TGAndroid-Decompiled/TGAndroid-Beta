package defpackage;

import org.telegram.tgnet.TLRPC;
public final class p7a implements Runnable {
    public final byte a;
    public final eaa b;
    public final TLRPC.Updates c;
    public final TLRPC.Message d;
    public final boolean e;

    public p7a(eaa eaaVar, TLRPC.Updates updates, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = eaaVar;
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
        eaa eaaVar = this.b;
        switch (b) {
            case 0:
                eaaVar.getMessagesController().Y3(updates, false);
                gl.d3(new d8a(eaaVar, message, z, (byte) 1));
                return;
            default:
                eaaVar.getMessagesController().Y3(updates, false);
                gl.d3(new d8a(eaaVar, message, z, (byte) 0));
                return;
        }
    }
}
