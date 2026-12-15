package defpackage;

import org.telegram.tgnet.TLRPC;
public final class rea implements Runnable {
    public final byte a;
    public final rga b;
    public final TLRPC.Message c;
    public final boolean d;

    public rea(rga rgaVar, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = rgaVar;
        this.c = message;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Message message = this.c;
        rga rgaVar = this.b;
        switch (b) {
            case 0:
                rgaVar.c0(message.id);
                rgaVar.h0(message.id, z);
                return;
            case 1:
                rgaVar.c0(message.id);
                rgaVar.h0(message.id, z);
                return;
            default:
                rgaVar.f0(message, z);
                return;
        }
    }
}
