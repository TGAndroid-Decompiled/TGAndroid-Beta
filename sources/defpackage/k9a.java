package defpackage;

import org.telegram.tgnet.TLRPC;
public final class k9a implements Runnable {
    public final byte a;
    public final kba b;
    public final TLRPC.Message c;
    public final boolean d;

    public k9a(kba kbaVar, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = kbaVar;
        this.c = message;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Message message = this.c;
        kba kbaVar = this.b;
        switch (b) {
            case 0:
                kbaVar.c0(message.id);
                kbaVar.h0(message.id, z);
                return;
            case 1:
                kbaVar.c0(message.id);
                kbaVar.h0(message.id, z);
                return;
            default:
                kbaVar.f0(message, z);
                return;
        }
    }
}
