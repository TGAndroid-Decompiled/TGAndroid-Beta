package defpackage;

import org.telegram.tgnet.TLRPC;
public final class fpa implements Runnable {
    public final byte a;
    public final wpa b;
    public final TLRPC.Updates c;
    public final TLRPC.Message d;
    public final boolean e;

    public fpa(wpa wpaVar, TLRPC.Updates updates, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = wpaVar;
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
        wpa wpaVar = this.b;
        switch (b) {
            case 0:
                wpaVar.getMessagesController().f4(updates, false);
                an.h3(new aoa(wpaVar, message, z, (byte) 1));
                return;
            default:
                wpaVar.getMessagesController().f4(updates, false);
                an.h3(new aoa(wpaVar, message, z, (byte) 0));
                return;
        }
    }
}
