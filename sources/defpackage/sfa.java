package defpackage;

import org.telegram.tgnet.TLRPC;
public final class sfa implements Runnable {
    public final byte a;
    public final oha b;
    public final TLRPC.Message c;
    public final boolean d;

    public sfa(oha ohaVar, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = ohaVar;
        this.c = message;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Message message = this.c;
        oha ohaVar = this.b;
        switch (b) {
            case 0:
                ohaVar.c0(message.id);
                ohaVar.h0(message.id, z);
                return;
            case 1:
                ohaVar.c0(message.id);
                ohaVar.h0(message.id, z);
                return;
            default:
                ohaVar.f0(message, z);
                return;
        }
    }
}
