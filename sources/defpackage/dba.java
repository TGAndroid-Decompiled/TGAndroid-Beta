package defpackage;

import org.telegram.tgnet.TLRPC;
public final class dba implements Runnable {
    public final byte a;
    public final dda b;
    public final TLRPC.Message c;
    public final boolean d;

    public dba(dda ddaVar, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = ddaVar;
        this.c = message;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Message message = this.c;
        dda ddaVar = this.b;
        switch (b) {
            case 0:
                ddaVar.c0(message.id);
                ddaVar.h0(message.id, z);
                return;
            case 1:
                ddaVar.c0(message.id);
                ddaVar.h0(message.id, z);
                return;
            default:
                ddaVar.f0(message, z);
                return;
        }
    }
}
