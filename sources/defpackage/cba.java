package defpackage;

import org.telegram.tgnet.TLRPC;
public final class cba implements Runnable {
    public final byte a;
    public final cda b;
    public final TLRPC.Message c;
    public final boolean d;

    public cba(cda cdaVar, TLRPC.Message message, boolean z, byte b) {
        this.a = b;
        this.b = cdaVar;
        this.c = message;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        TLRPC.Message message = this.c;
        cda cdaVar = this.b;
        switch (b) {
            case 0:
                cdaVar.c0(message.id);
                cdaVar.h0(message.id, z);
                return;
            case 1:
                cdaVar.c0(message.id);
                cdaVar.h0(message.id, z);
                return;
            default:
                cdaVar.f0(message, z);
                return;
        }
    }
}
