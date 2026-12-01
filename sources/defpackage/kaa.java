package defpackage;

import org.telegram.tgnet.TLRPC;
public final class kaa implements Runnable {
    public final byte a;
    public final kca b;
    public final TLRPC.Message c;
    public final boolean d;

    public kaa(kca kcaVar, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = kcaVar;
        this.c = message;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Message message = this.c;
        kca kcaVar = this.b;
        switch (b) {
            case 0:
                kcaVar.c0(message.id);
                kcaVar.h0(message.id, z);
                return;
            case 1:
                kcaVar.c0(message.id);
                kcaVar.h0(message.id, z);
                return;
            default:
                kcaVar.f0(message, z);
                return;
        }
    }
}
